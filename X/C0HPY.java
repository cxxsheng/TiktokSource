package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileInputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HPY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            IOUtils.deletePath(filePath);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.mob3.FileUtils", "del", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static String LIZIZ(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = C0HPX.LIZIZ(new FileInputStream(str), "UTF-8");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.mob3.FileUtils", "gstrffi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }
}
