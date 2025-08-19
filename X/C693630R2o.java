package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C693630R2o<T> {
    public final T LIZ;
    public boolean LIZIZ;

    public final T peekContent() {
        return this.LIZ;
    }

    public final T consumeContent() {
        if (this.LIZIZ) {
            return null;
        }
        this.LIZIZ = true;
        return peekContent();
    }

    public C693630R2o(T t2) {
        this.LIZ = t2;
    }

    public void checkHandled(Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        block.invoke(peekContent());
    }
}
