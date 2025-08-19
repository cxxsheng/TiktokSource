package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ezq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387110Ezq extends AbstractC387060Ezl implements C0F09 {
    public final Function1<C0F47, Unit> LIZJ;
    public long LIZLLL;

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return C0F0A.LIZ(this, interfaceC387190Ezy);
    }

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ boolean LJIJI(Function1 function1) {
        return C387070Ezm.LIZ(this, function1);
    }

    public final int hashCode() {
        return this.LIZJ.hashCode();
    }

    @Override // X.C0F09
    public final void LIZLLL(long j) {
        if (!C0F47.LIZ(this.LIZLLL, j)) {
            this.LIZJ.invoke(new C0F47(j));
            this.LIZLLL = j;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C387110Ezq)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZJ, ((C387110Ezq) obj).LIZJ);
    }

    @Override // X.InterfaceC387190Ezy
    public final Object LJFF(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C387110Ezq(Function1<? super C0F47, Unit> function1, Function1<? super C387140Ezt, Unit> function12) {
        super(function12);
        this.LIZJ = function1;
        this.LIZLLL = C386400Eyh.LIZ(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
