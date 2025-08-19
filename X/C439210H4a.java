package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0H4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439210H4a {
    public final String LIZ;
    public final String LIZIZ;

    public C439210H4a(String romType, String systemProperty) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(romType, "romType");
        Intrinsics.checkNotNullParameter(systemProperty, "systemProperty");
        this.LIZ = romType;
        this.LIZIZ = "0.0.0";
        try {
            if (!Intrinsics.areEqual(romType, "color_os")) {
                objCreateFailure = "0.0.0";
            } else {
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(systemProperty, "[", "", false, 4, (Object) null), "V", "", false, 4, (Object) null), "]", "", false, 4, (Object) null);
                C0H6Y.LIZ.getClass();
                objCreateFailure = C0H6Y.LIZ(strReplace$default);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ut.sho7.rom3", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = (String) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        this.LIZIZ = str != null ? str : "0.0.0";
    }
}
