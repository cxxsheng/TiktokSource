package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_applog_try_did_init_opt")
/* renamed from: X.01D5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01D5 {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01D4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("enable_applog_try_did_init_opt", "com/ss/android/ugc/aweme/experiment/AppLogTryWaitDidInitOptExperimentConfig", "default", true));
            }
        });
        LIZ = lazy;
        LIZIZ = ((Boolean) lazy.getValue()).booleanValue();
    }
}
