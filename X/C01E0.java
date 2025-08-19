package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bdtracker_report_drop_retry_times")
/* renamed from: X.01E0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01E0 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Ce
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(10, "bdtracker_report_drop_retry_times", "com/ss/android/ugc/aweme/experiment/BdtrackerReportDropRetryTimes", "default"));
        }
    });
}
