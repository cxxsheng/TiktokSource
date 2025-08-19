package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18U5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18U5 {
    public static final <T> C18UT<T> LIZ(Function0<? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new C18UT<>(action);
    }
}
