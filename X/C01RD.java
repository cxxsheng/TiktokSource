package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hunter_logger_enable")
/* renamed from: X.01RD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RD {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01RC
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean z = true;
            if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(1, "hunter_logger_enable", "com/ss/android/ugc/aweme/feed/logger/internal/HunterLoggerEnable", "ExpGroup1") != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01RB
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(1, "hunter_logger_enable", "com/ss/android/ugc/aweme/feed/logger/internal/HunterLoggerEnable", "ExpGroup1"));
        }
    });
}
