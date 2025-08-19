package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C689302fo {
    public static final /* synthetic */ int LIZ = 0;

    public static File LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "sweep_anr");
        try {
            if (!file.exists()) {
                file.mkdir();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return file;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.anr1.SweepAnrFileUtil", "getAnrRootDir", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return file;
        }
    }

    public static File LIZ(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File fileLIZIZ = LIZIZ(context);
            if (!fileLIZIZ.exists()) {
                fileLIZIZ.mkdir();
            }
            File file = new File(fileLIZIZ, String.valueOf(j));
            file.mkdir();
            return file;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.anr1.SweepAnrFileUtil", "getAnrCrashDataDir", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (File) objCreateFailure;
        }
    }
}
