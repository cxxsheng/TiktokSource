package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("app_log_misc_log_pack_limit")
/* renamed from: X.01Ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C340501Ds {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CY
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "app_log_misc_log_pack_limit", "com/ss/android/ugc/aweme/experiment/AppLogMiscLogLimit", "default"));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Dt
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean z;
            if (((Number) C340501Ds.LIZ.getValue()).intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
