package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("app_log_pull_settings_interval")
/* renamed from: X.01Eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C342001Eh {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Ea
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZLLL(86400000L, "app_log_pull_settings_interval", "com/ss/android/ugc/aweme/experiment/PullSamplingSettingsInterval", "default"));
        }
    });
}
