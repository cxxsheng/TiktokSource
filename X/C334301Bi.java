package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@NoCache
@ABKey("refactor_applog_enable")
/* renamed from: X.01Bi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C334301Bi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Bh
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(new C385001Uv("ab_repo_cold_boot", true).LIZ("refactor_applog_enable", "com/ss/android/ugc/aweme/experiment/RefactorAppLogEnableExperiment", "default", false));
        }
    });
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
