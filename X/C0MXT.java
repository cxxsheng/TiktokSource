package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MXT {
    public static final void LIZ(int i, Function1<? super Integer, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (i != -1) {
            block.invoke(Integer.valueOf(i));
        }
    }

    public static final <T> void LIZIZ(T t2, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (t2 != null) {
            block.invoke(t2);
        }
    }
}
