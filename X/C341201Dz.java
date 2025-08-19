package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("app_log_settings_thread_priority")
/* renamed from: X.01Dz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C341201Dz {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Cd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "app_log_settings_thread_priority", "com/ss/android/ugc/aweme/experiment/AppLogSettingsThreadPriority", "default"));
        }
    });
}
