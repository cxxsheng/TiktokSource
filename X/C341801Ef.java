package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("app_log_pull_settings_delay_fix_time")
/* renamed from: X.01Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C341801Ef {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01EY
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZLLL(5000L, "app_log_pull_settings_delay_fix_time", "com/ss/android/ugc/aweme/experiment/PullSamplingSettingsDelayFixTime", "default"));
        }
    });
}
