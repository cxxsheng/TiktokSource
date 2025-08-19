package X;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547070LQw implements InterfaceC546900LQf<InterfaceC568000M9j>, InterfaceC546940LQj<InterfaceC568000M9j> {
    public final int a;
    public final int b;
    public final int c;
    public final Function0<Unit> d;
    public final Function0<Unit> e;
    public final Function0<Unit> f;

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

    @Override // X.InterfaceC546940LQj
    public final C0LR0 LIZ(List list, List list2, List list3) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (list2.size() >= this.b) {
            z = false;
        } else {
            z = true;
        }
        if (list3.size() >= this.a) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (list.size() >= this.c) {
            z = false;
        } else {
            z3 = z2;
        }
        return new C0LR0(!list.isEmpty(), z3, z);
    }

    public C547070LQw(int i, int i2, int i3, Function0<Unit> onVideoMaxCountReached, Function0<Unit> onImageMaxCountReached, Function0<Unit> onTotalMaxCountReached) {
        Intrinsics.checkNotNullParameter(onVideoMaxCountReached, "onVideoMaxCountReached");
        Intrinsics.checkNotNullParameter(onImageMaxCountReached, "onImageMaxCountReached");
        Intrinsics.checkNotNullParameter(onTotalMaxCountReached, "onTotalMaxCountReached");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = onVideoMaxCountReached;
        this.e = onImageMaxCountReached;
        this.f = onTotalMaxCountReached;
    }

    @Override // X.InterfaceC546900LQf
    public final Object LJ(InterfaceC568000M9j interfaceC568000M9j, List<? extends InterfaceC568000M9j> list, List<? extends InterfaceC568000M9j> list2, List<? extends InterfaceC568000M9j> list3, boolean z, Continuation continuation) {
        InterfaceC568000M9j interfaceC568000M9j2 = interfaceC568000M9j;
        if (list.size() >= this.c) {
            if (z) {
                this.f.invoke();
            }
            return Boxing.boxBoolean(false);
        }
        if (C0M9E.LIZLLL(interfaceC568000M9j2)) {
            if (list3.size() >= this.a) {
                if (z) {
                    this.d.invoke();
                }
                return Boxing.boxBoolean(false);
            }
        } else if (list2.size() >= this.b) {
            if (z) {
                this.e.invoke();
            }
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(true);
    }
}
