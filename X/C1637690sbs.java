package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637690sbs<T> extends AbstractC1637700sbt<T> {
    @Override // X.AbstractC1637700sbt
    public final void LIZ(Function1<? super T, Unit> next) {
        Intrinsics.checkNotNullParameter(next, "next");
    }

    @Override // X.AbstractC1637700sbt
    public final void LIZIZ(T t2, Function1<? super T, Unit> next) {
        Intrinsics.checkNotNullParameter(next, "next");
        next.invoke(t2);
    }
}
