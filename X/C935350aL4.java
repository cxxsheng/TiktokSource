package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aL4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935350aL4 {
    public static final void LIZ(String name, Runnable runnable, Function0 degradeCallback) {
        Intrinsics.checkNotNullParameter(C935280aKx.LIZ, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(degradeCallback, "degradeCallback");
        if (C935600aLT.LIZ.getValue().getEnable()) {
            C935280aKx.LIZ(runnable, name);
        } else {
            degradeCallback.invoke();
        }
    }
}
