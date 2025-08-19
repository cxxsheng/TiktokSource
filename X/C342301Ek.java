package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bdtracker_start_delay")
/* renamed from: X.01Ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C342301Ek {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Ec
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZLLL(0L, "bdtracker_start_delay", "com/ss/android/ugc/aweme/experiment/BdtrackerStartDelay", "default"));
        }
    });
}
