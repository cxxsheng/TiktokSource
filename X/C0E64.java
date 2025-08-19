package X;

import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0E64, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0E64 implements InterfaceC20318814Vr {
    public abstract C0E66 LIZJ(C0E62 c0e62);

    @Override // X.InterfaceC20318814Vr
    public C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC20318814Vr
    public final void LIZIZ(C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        C0E66 c0e66LIZJ = LIZJ(c0e62);
        c0e62.LJJIJIIJI(c0e66LIZJ);
        c0e62.LJJIIJ(c0e66LIZJ.LJFF);
        function1.invoke(c0e66LIZJ);
    }
}
