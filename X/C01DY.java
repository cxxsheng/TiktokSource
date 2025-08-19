package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_cache_limit")
/* renamed from: X.01DY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01DY {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "applog_cache_limit", "com/ss/android/ugc/aweme/experiment/AppLogCacheLimitOpt", "default"));
        }
    });
}
