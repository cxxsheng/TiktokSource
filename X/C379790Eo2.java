package X;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eo2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379790Eo2<E> implements InterfaceC379770Eo0<E> {
    @Override // X.InterfaceC379770Eo0
    public final boolean LIZJ(List<? extends E> items, C378650EmC param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        return false;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJFF(List<? extends E> items, C378650EmC param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        return false;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJIIIIZZ(Function1<? super List<? extends E>, Unit> function1) {
        return false;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJIIIZ(List<String> primaryKeys, C378650EmC param, Function1<? super List<? extends E>, Unit> function1) {
        Intrinsics.checkNotNullParameter(primaryKeys, "primaryKeys");
        Intrinsics.checkNotNullParameter(param, "param");
        return false;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LIZ(List<? extends E> list) {
        return C379760Enz.LIZJ(this, list);
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJI(List<String> list, Function1<? super List<? extends E>, Unit> function1) {
        return C379760Enz.LIZ(this, list, function1);
    }
}
