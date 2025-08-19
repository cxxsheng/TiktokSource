package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("app_log_report_interceptor")
/* renamed from: X.01CX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01CX {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "app_log_report_interceptor", "com/ss/android/ugc/aweme/experiment/AppLogReportInterceptor", "default"));
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
