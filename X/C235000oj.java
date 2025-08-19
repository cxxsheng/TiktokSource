package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("statistic_lib_pc_config")
/* renamed from: X.00oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C235000oj {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.00oi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "statistic_lib_pc_config", 31744, 0));
        }
    });
}
