package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_flush_background_threshold")
/* renamed from: X.016y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3229016y {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.016x
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Long.valueOf(ABManager.getInstance().getLongValue(true, "applog_flush_background_threshold", 31744, 30000L));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.AppLogFlushInBackgroundThresholdExperiment", "threshold_delegate$lambda$1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 30000L;
            }
            return Long.valueOf(((Number) objCreateFailure).longValue());
        }
    });
}
