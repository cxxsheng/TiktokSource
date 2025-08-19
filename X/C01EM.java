package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("app_log_pull_settings_delay_type")
/* renamed from: X.01EM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01EM extends AnonymousClass1037 {
    public static final C01EM LJFF = new C01EM();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Cf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "app_log_pull_settings_delay_type", "com/ss/android/ugc/aweme/experiment/PullSettingsDelayType", "default"));
        }
    });

    @Override // X.AnonymousClass1037
    public final int LIZ() {
        return ((Number) LJI.getValue()).intValue();
    }
}
