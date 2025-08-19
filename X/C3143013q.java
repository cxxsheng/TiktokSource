package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("kmp_performance_enable")
/* renamed from: X.013q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3143013q {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.013p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "kmp_performance_enable", 31744, false));
        }
    });
}
