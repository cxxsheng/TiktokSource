package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("disable_applog_report_stats")
/* renamed from: X.01E3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01E3 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01DF
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("disable_applog_report_stats", "com/ss/android/ugc/aweme/experiment/DisableApplogReportStats", "default", false));
        }
    });
}
