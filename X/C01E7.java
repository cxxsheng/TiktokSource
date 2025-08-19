package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_async_flush_opt")
/* renamed from: X.01E7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01E7 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Cg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "applog_async_flush_opt", "com/ss/android/ugc/aweme/experiment/AppLogAsyncFlushOptExperiment", "default"));
        }
    });
}
