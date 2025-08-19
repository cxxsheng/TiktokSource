package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("json_parse_adapter_opt")
/* renamed from: X.013x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3150013x {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.013w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "json_parse_adapter_opt", 31744, true));
        }
    });
}
