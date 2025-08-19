package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_custom_header_flitter")
/* renamed from: X.01E1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01E1 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01DD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("applog_custom_header_flitter", "com/ss/android/ugc/aweme/experiment/AppLogCustomHeaderFlitterOpt", "default", true));
        }
    });
}
