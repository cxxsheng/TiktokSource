package X;

import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FK6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FK6 {
    public C0FK7 LIZ;
    public int LIZIZ;
    public C392820FLp<InterfaceC387150Ezu> LIZJ;
    public C392820FLp<InterfaceC387150Ezu> LIZLLL;
    public boolean LJ;
    public final /* synthetic */ C0FK5 LJFF;

    public final void LIZJ() {
        C0FK7 c0fk7 = this.LIZ.f;
        Intrinsics.checkNotNull(c0fk7);
        this.LJFF.getClass();
        if ((c0fk7.c & 2) != 0) {
            NodeCoordinator nodeCoordinator = c0fk7.h;
            Intrinsics.checkNotNull(nodeCoordinator);
            NodeCoordinator nodeCoordinator2 = nodeCoordinator.k;
            NodeCoordinator nodeCoordinator3 = nodeCoordinator.j;
            Intrinsics.checkNotNull(nodeCoordinator3);
            if (nodeCoordinator2 != null) {
                nodeCoordinator2.j = nodeCoordinator3;
            }
            nodeCoordinator3.k = nodeCoordinator2;
            this.LJFF.LIZLLL(this.LIZ, nodeCoordinator3);
        }
        this.LJFF.getClass();
        this.LIZ = C0FK5.LIZIZ(c0fk7);
    }

    public final void LIZIZ(int i) {
        int i2 = this.LIZIZ + i;
        C0FK7 c0fk7 = this.LIZ;
        C0FK5 c0fk5 = this.LJFF;
        InterfaceC387150Ezu interfaceC387150Ezu = this.LIZLLL.a[i2];
        c0fk5.getClass();
        this.LIZ = C0FK5.LIZ(interfaceC387150Ezu, c0fk7);
        this.LJFF.getClass();
        if (this.LJ) {
            C0FK7 c0fk72 = this.LIZ.f;
            Intrinsics.checkNotNull(c0fk72);
            NodeCoordinator nodeCoordinator = c0fk72.h;
            Intrinsics.checkNotNull(nodeCoordinator);
            C0FI0 c0fi0LIZIZ = C0FK2.LIZIZ(this.LIZ);
            if (c0fi0LIZIZ != null) {
                C391870FHy c391870FHy = new C391870FHy(this.LJFF.LIZ, c0fi0LIZIZ);
                this.LIZ.LLF(c391870FHy);
                this.LJFF.LIZLLL(this.LIZ, c391870FHy);
                c391870FHy.k = nodeCoordinator.k;
                c391870FHy.j = nodeCoordinator;
                nodeCoordinator.k = c391870FHy;
            } else {
                this.LIZ.LLF(nodeCoordinator);
            }
            this.LIZ.LJLLLL();
            this.LIZ.LL();
            C0FK3.LIZ(this.LIZ);
            return;
        }
        this.LIZ.i = true;
    }

    public final boolean LIZ(int i, int i2) {
        C392820FLp<InterfaceC387150Ezu> c392820FLp = this.LIZJ;
        int i3 = this.LIZIZ;
        if (C0FKO.LIZ(c392820FLp.a[i + i3], this.LIZLLL.a[i3 + i2]) != 0) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(int i, int i2) {
        C0FK7 c0fk7 = this.LIZ.f;
        Intrinsics.checkNotNull(c0fk7);
        this.LIZ = c0fk7;
        C392820FLp<InterfaceC387150Ezu> c392820FLp = this.LIZJ;
        int i3 = this.LIZIZ;
        InterfaceC387150Ezu interfaceC387150Ezu = c392820FLp.a[i + i3];
        InterfaceC387150Ezu interfaceC387150Ezu2 = this.LIZLLL.a[i3 + i2];
        if (!Intrinsics.areEqual(interfaceC387150Ezu, interfaceC387150Ezu2)) {
            C0FK5 c0fk5 = this.LJFF;
            C0FK7 c0fk72 = this.LIZ;
            c0fk5.getClass();
            C0FK5.LJII(interfaceC387150Ezu, interfaceC387150Ezu2, c0fk72);
            this.LJFF.getClass();
            return;
        }
        this.LJFF.getClass();
    }

    public C0FK6(C0FK5 c0fk5, C0FK7 c0fk7, int i, C392820FLp<InterfaceC387150Ezu> c392820FLp, C392820FLp<InterfaceC387150Ezu> c392820FLp2, boolean z) {
        this.LJFF = c0fk5;
        this.LIZ = c0fk7;
        this.LIZIZ = i;
        this.LIZJ = c392820FLp;
        this.LIZLLL = c392820FLp2;
        this.LJ = z;
    }
}
