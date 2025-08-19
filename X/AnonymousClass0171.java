package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("teen_discover_net_preload_enable")
/* renamed from: X.0171, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0171 {
    public static final boolean LIZ;

    static {
        Object objCreateFailure;
        boolean zBooleanValue = false;
        try {
            objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "teen_discover_net_preload_enable", 31744, false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.dis.ab.TeenDiscoverNetPreloadExp", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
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
