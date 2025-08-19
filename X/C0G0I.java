package X;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0G0I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0I {
    public static final <T> Lazy<T> LIZ(Function0<? extends T> function0) {
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) function0);
    }
}
