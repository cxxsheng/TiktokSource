package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_offline_fold_type")
/* renamed from: X.01E2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01E2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01DE
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("applog_offline_fold_type", "com/ss/android/ugc/aweme/experiment/AppLogOffLineFoldTypeHeader", "default", true));
        }
    });
}
