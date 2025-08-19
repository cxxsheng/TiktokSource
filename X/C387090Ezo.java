package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0Ezo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387090Ezo extends AbstractC387060Ezl implements InterfaceC387150Ezu {
    public final Function3<InterfaceC387190Ezy, C0F5S, Integer, InterfaceC387190Ezy> LIZJ;

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return C0F0A.LIZ(this, interfaceC387190Ezy);
    }

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ boolean LJIJI(Function1 function1) {
        return C387070Ezm.LIZ(this, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C387090Ezo(Function1<? super C387140Ezt, Unit> function1, Function3<? super InterfaceC387190Ezy, ? super C0F5S, ? super Integer, ? extends InterfaceC387190Ezy> function3) {
        super(function1);
        this.LIZJ = function3;
    }

    @Override // X.InterfaceC387190Ezy
    public final Object LJFF(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }
}
