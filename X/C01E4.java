package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("lazy_load_lego_task_opt")
/* renamed from: X.01E4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01E4 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01DG
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("lazy_load_lego_task_opt", "com/ss/android/ugc/aweme/experiment/LazyLoadLegoTaskOpt", "default", false));
        }
    });
}
