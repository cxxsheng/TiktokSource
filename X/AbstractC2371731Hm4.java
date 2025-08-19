package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import com.ss.android.ugc.aweme.story.api.model.LifeStory;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2371731Hm4 extends C2371811HmC {
    public final Context LIZ;
    public InterfaceC2371801HmB LIZIZ;
    public LifeStory LIZJ;
    public AwemeProgressDialog LIZLLL;
    public String LJ;

    public abstract long LJII();

    public final InterfaceC2371801HmB LJ() {
        InterfaceC2371801HmB interfaceC2371801HmB = this.LIZIZ;
        if (interfaceC2371801HmB != null) {
            return interfaceC2371801HmB;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDownloadListener");
        return null;
    }

    public final AwemeProgressDialog LJFF() {
        AwemeProgressDialog awemeProgressDialog = this.LIZLLL;
        if (awemeProgressDialog != null) {
            return awemeProgressDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mProgressDialog");
        return null;
    }

    public final LifeStory LJI() {
        LifeStory lifeStory = this.LIZJ;
        if (lifeStory != null) {
            return lifeStory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mStory");
        return null;
    }

    public final void LJIIIIZZ() {
        Worker.postMain(new Runnable() { // from class: X.1Hm9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = this.a.LJ;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTempPath");
                    str = null;
                }
                FileHelper.LJIJJ(str);
                this.a.LJ().onFail();
                AbstractC2371731Hm4 abstractC2371731Hm4 = this.a;
                if (abstractC2371731Hm4.LIZ != null) {
                    abstractC2371731Hm4.LIZJ();
                    DmtToast.makeNegativeToast(this.a.LIZ, R.string.__res_0x7f118653).show();
                }
            }
        });
    }

    public final boolean LIZ() {
        if (!FileHelper.LJIILLIIL()) {
            DmtToast.makeNegativeToast(this.LIZ, R.string.__res_0x7f118678).show();
            return false;
        }
        if (FileHelper.LJIILJJIL() < LJII()) {
            MainThreadExecutor.INSTANCE.LIZ(1000L, new Runnable() { // from class: X.0mHy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StorageManagerService.LIZ().showStorageFullDialog();
                }
            });
            DmtToast.makeNegativeToast(this.LIZ, R.string.__res_0x7f118679).show();
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        try {
            AwemeProgressDialog awemeProgressDialogLJFF = LJFF();
            if (LJFF().isShowing() && awemeProgressDialogLJFF != null) {
                awemeProgressDialogLJFF.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.dow.bas73", "disdi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public AbstractC2371731Hm4(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mContext;
    }

    public static void LJIIIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(file));
        AppContextManager.INSTANCE.getApplicationContext().sendBroadcast(intent);
    }

    public void LIZLLL(LifeStory story, C085Q listener) {
        Intrinsics.checkNotNullParameter(story, "story");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = story;
        this.LIZIZ = listener;
    }

    public static void LIZIZ(Context context, String inPath, String str) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inPath, "inPath");
        Uri uri = Uri.parse(str);
        if (new File(inPath).exists() && Build.VERSION.SDK_INT >= 29) {
            try {
                OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "w");
                if (outputStreamOpenOutputStream == null) {
                    return;
                }
                FileUtils.copyStream(new FileInputStream(new File(inPath)), outputStreamOpenOutputStream);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.dow.bas73", "coppattdcim", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
