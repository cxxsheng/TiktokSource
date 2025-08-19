package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yW0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864690yW0 {
    public final Function0<Boolean> LIZ;
    public final Function1<InterfaceC1728110uxi, InterfaceC1721300umj> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1864690yW0(Function0<Boolean> predicate, Function1<? super InterfaceC1728110uxi, ? extends InterfaceC1721300umj> provide) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(provide, "provide");
        this.LIZ = predicate;
        this.LIZIZ = provide;
    }
}
