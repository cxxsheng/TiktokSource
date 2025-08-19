package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class AsyncTaskC524690KbA extends PthreadAsyncTask<Void, Void, File> {
    public final WeakReference<Activity> h;
    public final WeakReference<C524720KbD> i;

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        C524720KbD c524720KbD = this.i.get();
        if (c524720KbD != null) {
            c524720KbD.LIZJ.onFailed(0, "Take photo cancelled");
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Activity activity = this.h.get();
        if (activity != null) {
            try {
                return LIZ(activity);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.ut.fea2.xta7", "doinba", "java/io/IOException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final File LIZ(Context context) {
        String str = new SimpleDateFormat("yyyy-MMdd_HHmmss").format(new Date());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Dou_fsm_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, Environment.DIRECTORY_PICTURES);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        }
        if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists() && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, Environment.DIRECTORY_PICTURES);
        }
        if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists() && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        }
        return File.createTempFile(strRelease, ".jpg", fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Uri uriFromFile;
        File file = (File) obj;
        C524720KbD c524720KbD = this.i.get();
        Activity activity = this.h.get();
        if (c524720KbD != null && activity != null) {
            if (file == null) {
                c524720KbD.LIZJ.onFailed(0, "Take photo failed");
                return;
            }
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
            c524720KbD.LJFF = absolutePath;
            if (Build.VERSION.SDK_INT >= 24 && activity.getApplicationInfo().targetSdkVersion >= 24) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(activity.getPackageName());
                sb.append(".fileprovider");
                String strRelease = StringBuilderCache.release(sb);
                C1256270igg c1256270igg = C1256270igg.LIZJ;
                if (c1256270igg.LIZIZ().LJFF != null) {
                    c1256270igg.LIZIZ().LJFF.getClass();
                    strRelease = null;
                }
                uriFromFile = FileProvider.getUriForFile(activity, strRelease, file);
            } else {
                uriFromFile = Uri.fromFile(file);
            }
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", uriFromFile);
            intent.addFlags(3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 1);
        }
    }

    public AsyncTaskC524690KbA(Activity activity, C524720KbD c524720KbD) {
        this.h = new WeakReference<>(activity);
        this.i = new WeakReference<>(c524720KbD);
    }
}
