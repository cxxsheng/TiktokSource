package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Ezp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387100Ezp extends AbstractC387060Ezl implements InterfaceC387150Ezu {
    public final C387130Ezs LIZJ;

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return C0F0A.LIZ(this, interfaceC387190Ezy);
    }

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ boolean LJIJI(Function1 function1) {
        return C387070Ezm.LIZ(this, function1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ezs] */
    public C387100Ezp(Function1<? super C387140Ezt, Unit> function1) {
        super(function1);
        this.LIZJ = new InterfaceC387150Ezu() { // from class: X.0Ezs
            @Override // X.InterfaceC387190Ezy
            public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
                return C0F0A.LIZ(this, interfaceC387190Ezy);
            }

            @Override // X.InterfaceC387190Ezy
            public final /* synthetic */ boolean LJIJI(Function1 function12) {
                return C387070Ezm.LIZ(this, function12);
            }

            @Override // X.InterfaceC387190Ezy
            public final Object LJFF(Object obj, Function2 function2) {
                return function2.invoke(obj, this);
            }
        };
    }

    @Override // X.InterfaceC387190Ezy
    public final Object LJFF(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }
}
