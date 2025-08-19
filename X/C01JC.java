package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_fun_caller")
/* renamed from: X.01JC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JC {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01JB
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean zLIZ = false;
            if (C01JD.LIZIZ.localTestReportAppLogFunCaller()) {
                if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("applog_fun_caller", "com/ss/android/ugc/aweme/experiment/AppLogCallerExperiment", "default", false)) {
                    zLIZ = true;
                }
            } else {
                zLIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("applog_fun_caller", "com/ss/android/ugc/aweme/experiment/AppLogCallerExperiment", "default", false);
            }
            return Boolean.valueOf(zLIZ);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
