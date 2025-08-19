package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bdtracker_report_drop_opt")
/* renamed from: X.01E6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01E6 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01DI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("bdtracker_report_drop_opt", "com/ss/android/ugc/aweme/experiment/BdtrackerReportDropStrategy", "default", false));
        }
    });
}
