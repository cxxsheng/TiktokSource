package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hunter_logger_alog_single")
/* renamed from: X.01RA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RA {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01R9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean z = false;
            if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "hunter_logger_alog_single", "com/ss/android/ugc/aweme/feed/logger/internal/HunterLoggerALogSingle", "ExpGroup1") == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01R8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "hunter_logger_alog_single", "com/ss/android/ugc/aweme/feed/logger/internal/HunterLoggerALogSingle", "ExpGroup1"));
        }
    });
}
