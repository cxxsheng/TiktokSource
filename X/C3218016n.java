package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("teen_use_fake_quit")
/* renamed from: X.016n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3218016n {
    public static final boolean LIZ;

    static {
        Object objCreateFailure;
        boolean zBooleanValue = false;
        try {
            objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "teen_use_fake_quit", 31744, false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.hos.set1.TeenBackFakeQuitExp", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        LIZ = zBooleanValue;
    }
}
