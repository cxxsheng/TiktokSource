package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import bytedance.io.BdFile;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xbridge.utils.FileToken;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class AsyncTaskC522970KWe extends PthreadAsyncTask<Void, Void, Uri> {
    public final boolean h;
    public final WeakReference<Activity> i;
    public final WeakReference<C0KWO> j;

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        C0KWO c0kwo = this.j.get();
        if (c0kwo == null) {
            return;
        }
        c0kwo.LIZIZ.onFailed(-7, "Take photo cancelled");
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Activity activity = this.i.get();
        if (activity != null) {
            try {
                return LIZ(activity);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.ut.fea2.xta7", "doinba", "java/io/IOException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final Uri LIZ(Context context) throws IOException {
        String str = new SimpleDateFormat("yyyy-MMdd_HHmmss").format(new Date());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Dou_fsm_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (this.h) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(".jpg");
            return BdMediaFileSystem.createImageUri(context, StringBuilderCache.release(sb2));
        }
        File fileCreateTempFile = File.createTempFile(strRelease, ".jpg", new BdFile(FileToken.CACHE.getToken()));
        C0KWO c0kwo = this.j.get();
        if (c0kwo != null) {
            String absolutePath = fileCreateTempFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            c0kwo.LJFF = absolutePath;
        }
        return C0I88.LIZ(context, fileCreateTempFile);
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Uri uri = (Uri) obj;
        C0KWO c0kwo = this.j.get();
        Activity activity = this.i.get();
        if (c0kwo != null && activity != null) {
            if (uri == null) {
                c0kwo.LIZIZ.onFailed(0, "Take photo failed");
                return;
            }
            c0kwo.LJ = uri;
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            if (Intrinsics.areEqual(c0kwo.LJII, "front")) {
                C543090LBo.LIZ(intent);
            }
            intent.putExtra("output", uri);
            intent.addFlags(3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 1);
        }
    }

    public AsyncTaskC522970KWe(Activity activity, C0KWO feature, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.h = z;
        this.i = new WeakReference<>(activity);
        this.j = new WeakReference<>(feature);
    }
}
