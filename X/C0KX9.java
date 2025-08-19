package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.FileProvider;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.utils.SifAdExecutors;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KX9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KX9 implements C0KXI {
    public final C0KWE LIZ;
    public final WeakReference<Activity> LIZIZ;
    public Uri LIZJ;
    public String LIZLLL;
    public String LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

    public final Uri LIZ(Context context) {
        String str = new SimpleDateFormat("yyyy-MMdd_HHmmss").format(new Date());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sif_fsm_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LJII) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(".jpg");
            return BdMediaFileSystem.createImageUri(context, StringBuilderCache.release(sb2));
        }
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
        File fileCreateTempFile = File.createTempFile(strRelease, ".jpg", fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
        String absolutePath = fileCreateTempFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
        this.LIZLLL = absolutePath;
        if (Build.VERSION.SDK_INT >= 24 && context.getApplicationInfo().targetSdkVersion >= 24) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(context.getPackageName());
            sb3.append(".fileprovider");
            Uri uriForFile = FileProvider.getUriForFile(context, StringBuilderCache.release(sb3), fileCreateTempFile);
            Intrinsics.checkNotNullExpressionValue(uriForFile, "{\n            FileProvid…e\n            )\n        }");
            return uriForFile;
        }
        Uri uriFromFile = Uri.fromFile(fileCreateTempFile);
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "{\n            Uri.fromFile(file)\n        }");
        return uriFromFile;
    }

    public C0KX9(WeakReference activity, C0KXD onFileSelected) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        this.LIZ = onFileSelected;
        this.LIZIZ = activity;
        this.LJ = "";
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
    }

    @Override // X.C0KXI
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == 0) {
            this.LIZ.onFailed(-7, "Sif User cancel");
            return;
        }
        if (i2 == -1) {
            if (this.LJFF) {
                Executor executorLIZIZ = SifAdExecutors.LIZIZ();
                final WeakReference<Activity> weakReference = this.LIZIZ;
                final String strValueOf = String.valueOf(this.LIZJ);
                final C0KWE c0kwe = this.LIZ;
                final boolean z = this.LJI;
                final int i3 = this.LJIIIIZZ;
                final int i4 = this.LJIIIZ;
                executorLIZIZ.execute(new Runnable(weakReference, strValueOf, c0kwe, z, i3, i4) { // from class: X.0Jga
                    public CallbackRunnable _d_p;
                    public final WeakReference<Activity> a;
                    public final boolean b;
                    public final int c;
                    public final int d;
                    public final String e;
                    public final WeakReference<C0KWE> f;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i5;
                        String str = this.e;
                        if (str == null) {
                            return;
                        }
                        WeakReference<Activity> weakReference2 = this.a;
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        byte[] bArrLJ = null;
                        try {
                            int i6 = this.c;
                            if (i6 <= 0 || (i5 = this.d) <= 0) {
                                i6 = 216;
                                i5 = 384;
                            }
                            Activity activity = weakReference2.get();
                            if (activity != null) {
                                taskCompletionSource.trySetResult(C527090Kf2.LIZ.LIZ(i6, i5, str, C527090Kf2.LIZIZ(activity)));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sif.fea.xta3", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("compressUploadImageTask, ");
                            sb.append(e.getMessage());
                            SifLogger.e("Sif-", StringBuilderCache.release(sb), null);
                        }
                        Task task = taskCompletionSource.getTask();
                        Intrinsics.checkNotNullExpressionValue(task, "taskCompletionSource.task");
                        try {
                            task.waitForCompletion();
                        } catch (InterruptedException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.sif.fea.xta3", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("GenerateResponseTask, ");
                            sb2.append(e2.getMessage());
                            SifLogger.e("Sif-", StringBuilderCache.release(sb2), null);
                        }
                        String compressFilePath = (String) task.getResult();
                        long length = new File(compressFilePath).length();
                        if (this.b) {
                            bArrLJ = C527090Kf2.LJ(compressFilePath);
                        }
                        Intrinsics.checkNotNullExpressionValue(compressFilePath, "compressFilePath");
                        List<C0KSM> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0KSM(compressFilePath, length, "image", bArrLJ));
                        C0KWE c0kwe2 = this.f.get();
                        if (c0kwe2 != null) {
                            C502210Jg0 c502210Jg0 = new C502210Jg0();
                            c502210Jg0.LIZ = listListOf;
                            c0kwe2.LIZ(c502210Jg0);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(weakReference, "ctxRef");
                        Intrinsics.checkNotNullParameter(c0kwe, "callback");
                        this.a = weakReference;
                        this.b = z;
                        this.c = i3;
                        this.d = i4;
                        this.e = strValueOf;
                        this.f = new WeakReference<>(c0kwe);
                    }
                });
                return;
            }
            long length = BdMediaFileSystem.getLength(this.LIZIZ.get(), this.LIZJ);
            String strValueOf2 = this.LIZLLL;
            if (strValueOf2 == null) {
                strValueOf2 = String.valueOf(this.LIZJ);
            }
            List<C0KSM> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0KSM(strValueOf2, length, "image", null));
            C0KWE c0kwe2 = this.LIZ;
            C502210Jg0 c502210Jg0 = new C502210Jg0();
            c502210Jg0.LIZ = listListOf;
            c0kwe2.LIZ(c502210Jg0);
        }
    }
}
