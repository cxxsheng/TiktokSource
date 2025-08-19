package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_batch_insert_opt")
/* renamed from: X.01DV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01DV {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Ct
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("applog_batch_insert_opt", "com/ss/android/ugc/aweme/experiment/AppLogBatchInsertOpt", "default", false));
        }
    });
}
