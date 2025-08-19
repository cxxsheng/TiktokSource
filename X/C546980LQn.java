package X;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546980LQn implements InterfaceC546900LQf<InterfaceC568000M9j>, InterfaceC546940LQj<InterfaceC568000M9j> {
    public final int a;
    public final Function0<Unit> b;

    @Override // X.InterfaceC546900LQf
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC546900LQf
    public final void LIZJ() {
    }

    @Override // X.InterfaceC546900LQf
    public final boolean LIZLLL() {
        return true;
    }

    public C546980LQn(int i, Function0<Unit> onTotalMaxCountReached) {
        Intrinsics.checkNotNullParameter(onTotalMaxCountReached, "onTotalMaxCountReached");
        this.a = i;
        this.b = onTotalMaxCountReached;
    }

    @Override // X.InterfaceC546940LQj
    public final C0LR0 LIZ(List list, List list2, List list3) {
        boolean z;
        if (list.size() >= this.a) {
            z = false;
        } else {
            z = true;
        }
        return new C0LR0(!list.isEmpty(), z, z);
    }

    @Override // X.InterfaceC546900LQf
    public final Object LJ(InterfaceC568000M9j interfaceC568000M9j, List<? extends InterfaceC568000M9j> list, List<? extends InterfaceC568000M9j> list2, List<? extends InterfaceC568000M9j> list3, boolean z, Continuation continuation) {
        if (list.size() >= this.a) {
            if (z) {
                this.b.invoke();
            }
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(true);
    }
}
