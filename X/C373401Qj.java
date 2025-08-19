package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.experiment.AppLogEventLengthLimitConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("app_log_event_length_limit")
/* renamed from: X.01Qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C373401Qj {

    @Group(isDefault = true, value = "default")
    public static final AppLogEventLengthLimitConfig LIZ = new AppLogEventLengthLimitConfig(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Qi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            AppLogEventLengthLimitConfig appLogEventLengthLimitConfig = C373401Qj.LIZ;
            Object objLJII = c385001UvLJ.LJII("app_log_event_length_limit", "com/ss/android/ugc/aweme/experiment/AppLogEventLengthLimit", AppLogEventLengthLimitConfig.class, appLogEventLengthLimitConfig, "ExpGroup2");
            if (objLJII != null) {
                return objLJII;
            }
            return appLogEventLengthLimitConfig;
        }
    });
}
