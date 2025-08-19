package X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1Awx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200121Awx implements InterfaceC2200151Ax0 {
    public final ArrayList<InterfaceC2200151Ax0> a = new ArrayList<>();

    @Override // X.InterfaceC2200151Ax0
    public final void LIZ() {
        Iterator<InterfaceC2200151Ax0> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJIIIIZZ(boolean z) {
        Iterator<InterfaceC2200151Ax0> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ(z);
        }
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJIIIZ(float f) {
        Iterator<InterfaceC2200151Ax0> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(f);
        }
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJ(float f, float f2, long j) {
        Iterator<InterfaceC2200151Ax0> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJ(f, f2, j);
        }
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJII(float f, float f2, long j) {
        Iterator<InterfaceC2200151Ax0> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJII(f, f2, j);
        }
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LIZLLL(float f, long j, boolean z, C2200131Awy c2200131Awy) {
        Iterator<InterfaceC2200151Ax0> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(f, j, z, c2200131Awy);
        }
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJI(float f, float f2, long j, boolean z, C2200131Awy c2200131Awy) {
        Iterator<InterfaceC2200151Ax0> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJI(f, f2, j, z, c2200131Awy);
        }
    }
}
