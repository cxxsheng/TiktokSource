package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aB8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C929190aB8<T> {
    public final T LIZ;

    public C929190aB8(T t2) {
        this.LIZ = t2;
    }

    public final void LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.LIZ);
    }
}
