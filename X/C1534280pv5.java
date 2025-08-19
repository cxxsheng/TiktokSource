package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534280pv5 implements InterfaceC1494020os9 {
    public static final C1534280pv5 LIZ = new C1534280pv5();

    @Override // X.InterfaceC1494020os9
    public final boolean LIZIZ() {
        return C1489230okQ.LIZ();
    }

    @Override // X.InterfaceC1494020os9
    public final Object getValue(String key) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            objCreateFailure = (String) C02AN.LIZ(String.class, key);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.ex.lif10", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }

    @Override // X.InterfaceC1494020os9
    public final int LIZ(String key, int i) {
        Object objCreateFailure;
        int iIntValue;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Integer num = (Integer) C02AN.LIZ(Integer.TYPE, key);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = i;
            }
            objCreateFailure = Integer.valueOf(iIntValue);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.ex.lif10", "gint3va", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Integer.valueOf(i);
        }
        return ((Number) objCreateFailure).intValue();
    }

    @Override // X.InterfaceC1494020os9
    public final Object LIZJ(String key, Class targetClass, Object obj) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        try {
            objCreateFailure = C02AN.LIZ(targetClass, key);
            if (objCreateFailure == null) {
                objCreateFailure = obj;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.ex.lif10", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            return objCreateFailure;
        }
        return obj;
    }
}
