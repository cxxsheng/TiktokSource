package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582510MmE implements InterfaceC582520MmF {
    public final CopyOnWriteArrayList<InterfaceC582520MmF> a = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC582520MmF
    public final void LIZ() {
        Iterator<InterfaceC582520MmF> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC582520MmF
    public final void LIZIZ() {
        Iterator<InterfaceC582520MmF> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.InterfaceC582520MmF
    public final void LIZLLL() {
        Iterator<InterfaceC582520MmF> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // X.InterfaceC582520MmF
    public final void LJI() {
        Iterator<InterfaceC582520MmF> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJI();
        }
    }

    @Override // X.InterfaceC582520MmF
    public final void onNAStraightOutRenderEnd() {
        Iterator<InterfaceC582520MmF> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onNAStraightOutRenderEnd();
        }
    }

    public final void LIZJ(InterfaceC582520MmF lifeCycle) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.a.remove(lifeCycle);
    }

    @Override // X.InterfaceC582520MmF
    public final void LJ(boolean z) {
        Iterator<InterfaceC582520MmF> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJ(z);
        }
    }

    @Override // X.InterfaceC582520MmF
    public final void LJFF(boolean z) {
        Iterator<InterfaceC582520MmF> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJFF(z);
        }
    }
}
