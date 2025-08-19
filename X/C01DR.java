package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("common_log_sample_opt")
/* renamed from: X.01DR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01DR {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Cm
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean z = false;
            if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "common_log_sample_opt", "com/ss/android/ugc/aweme/base/utils/CommonLogSampleOpt", "default") == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
