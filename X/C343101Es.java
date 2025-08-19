package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("statistic_lib_copy_json_opt")
/* renamed from: X.01Es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C343101Es {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Er
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean("statistic_lib_copy_json_opt", false));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("statistic_lib_copy_json_opt", ABManager.getInstance().getBooleanValue(true, "statistic_lib_copy_json_opt", 31744, false));
    }
}
