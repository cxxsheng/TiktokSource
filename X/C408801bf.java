package X;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* renamed from: X.01bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C408801bf {
    public static final <T> Lazy<T> LIZ(Function0<? extends T> function0) {
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) function0);
    }
}
