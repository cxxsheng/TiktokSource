package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Debug;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.lang.Thread;

/* renamed from: X.0j24, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269530j24 implements Thread.UncaughtExceptionHandler {
    public static Thread.UncaughtExceptionHandler LIZIZ;
    public final Context LIZ;

    public C1269530j24(Context context) {
        this.LIZ = context;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Long lValueOf;
        boolean z;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutLong;
        SharedPreferences sharedPreferences2;
        Context context = this.LIZ;
        if (context != null && (sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context, "LeakDetectorSp", 0)) != null) {
            lValueOf = Long.valueOf(sharedPreferences2.getLong("ld_oom_dump_time", -1L));
        } else {
            lValueOf = null;
        }
        if (System.currentTimeMillis() - lValueOf.longValue() < 3600000) {
            z = true;
        } else {
            z = false;
        }
        if ((th instanceof OutOfMemoryError) && !z) {
            try {
                File fileLIZ = C1269510j22.LIZ(this.LIZ, MemoryConfig.getMemoryConfig().oversea);
                if (fileLIZ != null) {
                    Debug.dumpHprofData(fileLIZ.getAbsolutePath());
                    C0HL0.LIZ(fileLIZ.getParentFile(), thread.getStackTrace());
                    Context context2 = this.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (context2 != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context2, "LeakDetectorSp", 0)) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutLong = editorEdit.putLong("ld_oom_dump_time", jCurrentTimeMillis)) != null) {
                        editorPutLong.commit();
                    }
                    C1269560j27.LIZIZ(this.LIZ, fileLIZ.getAbsolutePath());
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.lik1.leakdetector.str.oo.hea26", "unc3exc", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = LIZIZ;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
