package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("disable_app_log_frequency_control_cache")
/* renamed from: X.01KJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KJ {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01KI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(-1, "disable_app_log_frequency_control_cache", "com/ss/android/ugc/aweme/experiment/DisableLogFrequencyControlCacheExperiment", "ExpGroup2"));
        }
    });
}
