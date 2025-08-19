package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("net_manager_available_opt")
/* renamed from: X.013v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3148013v {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.013u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "net_manager_available_opt", 31744, false));
        }
    });
}
