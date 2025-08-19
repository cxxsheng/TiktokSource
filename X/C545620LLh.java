package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545620LLh {
    public final Activity LIZ;
    public final Aweme LIZIZ;
    public final SharePackage LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final AtomicBoolean LJFF;
    public volatile DoubleBallLoadingDialog LJI;
    public final TransmitHandler LJII;
    public final RunnableC545630LLi LJIIIIZZ;

    public static void LIZ(DoubleBallLoadingDialog doubleBallLoadingDialog) {
        ContextWrapper contextWrapper;
        Context context = doubleBallLoadingDialog.getContext();
        Context baseContext = null;
        if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
            baseContext = contextWrapper.getBaseContext();
        }
        if (doubleBallLoadingDialog.isShowing()) {
            if (baseContext instanceof Activity) {
                if (!((Activity) baseContext).isFinishing()) {
                    doubleBallLoadingDialog.dismiss();
                    return;
                }
                return;
            }
            doubleBallLoadingDialog.dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0LLi] */
    public C545620LLh(Activity mContext, Aweme aweme, SharePackage mSharePackage, String mEnterFrom, String mEnterMethod) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mSharePackage, "mSharePackage");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        this.LIZ = mContext;
        this.LIZIZ = aweme;
        this.LIZJ = mSharePackage;
        this.LIZLLL = mEnterFrom;
        this.LJ = mEnterMethod;
        this.LJFF = new AtomicBoolean(false);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LPPDiaryShareAction_<init>_mainHandler");
        this.LJII = transmitHandler;
        this.LJIIIIZZ = new Runnable() { // from class: X.0LLi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DoubleBallLoadingDialog doubleBallLoadingDialog = this.a.LJI;
                if (doubleBallLoadingDialog != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
                }
            }
        };
    }
}
