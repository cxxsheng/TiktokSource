package X;

import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0FHH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHH implements InterfaceC372210Ebo {
    public final C0FHG a;

    @Override // X.InterfaceC372210Ebo
    public final long LIZ() {
        C0FHG c0fhg = this.a;
        return C386400Eyh.LIZ(c0fhg.a, c0fhg.b);
    }

    @Override // X.InterfaceC372210Ebo
    public final boolean isAttached() {
        return this.a.i.isAttached();
    }

    public final long LIZIZ() {
        C0FHG c0fhgLIZ = C0FHI.LIZ(this.a);
        C0FHH c0fhh = c0fhgLIZ.l;
        int i = C0EYM.LJ;
        long j = C0EYM.LIZIZ;
        return C0EYM.LJI(LJJIJLIJ(c0fhh, j), this.a.i.LJJIJLIJ(c0fhgLIZ.i, j));
    }

    @Override // X.InterfaceC372210Ebo
    public final InterfaceC372210Ebo LJIILLIIL() {
        C0FHG c0fhgLJLJJL;
        if (isAttached()) {
            NodeCoordinator nodeCoordinator = this.a.i.i.x.LIZJ.k;
            if (nodeCoordinator == null || (c0fhgLJLJJL = nodeCoordinator.LJLJJL()) == null) {
                return null;
            }
            return c0fhgLJLJJL.l;
        }
        "LayoutCoordinate operations are only valid when isAttached is true".toString();
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
    }

    public C0FHH(C0FHG c0fhg) {
        this.a = c0fhg;
    }

    @Override // X.InterfaceC372210Ebo
    public final long LJIJI(long j) {
        return this.a.i.LJIJI(C0EYM.LJII(j, LIZIZ()));
    }

    @Override // X.InterfaceC372210Ebo
    public final long LJJIZ(long j) {
        return this.a.i.LJJIZ(C0EYM.LJII(j, LIZIZ()));
    }

    @Override // X.InterfaceC372210Ebo
    public final C370530EXw LJJIIJ(InterfaceC372210Ebo interfaceC372210Ebo, boolean z) {
        return this.a.i.LJJIIJ(interfaceC372210Ebo, z);
    }

    @Override // X.InterfaceC372210Ebo
    public final long LJJIJLIJ(InterfaceC372210Ebo interfaceC372210Ebo, long j) {
        if (interfaceC372210Ebo instanceof C0FHH) {
            C0FHG c0fhg = ((C0FHH) interfaceC372210Ebo).a;
            c0fhg.i.LJZL();
            C0FHG c0fhgLJLJJL = this.a.i.LJLJI(c0fhg.i).LJLJJL();
            if (c0fhgLJLJJL != null) {
                long jLJLI = c0fhg.LJLI(c0fhgLJLJJL);
                long jLIZ = C371070EZy.LIZ(MathKt__MathJVMKt.roundToInt(C0EYM.LIZLLL(j)), MathKt__MathJVMKt.roundToInt(C0EYM.LJ(j)));
                long jLIZ2 = C371070EZy.LIZ(((int) (jLJLI >> 32)) + ((int) (jLIZ >> 32)), C387380F0r.LIZJ(jLJLI) + C387380F0r.LIZJ(jLIZ));
                long jLJLI2 = this.a.LJLI(c0fhgLJLJJL);
                long jLIZ3 = C371070EZy.LIZ(((int) (jLIZ2 >> 32)) - ((int) (jLJLI2 >> 32)), C387380F0r.LIZJ(jLIZ2) - C387380F0r.LIZJ(jLJLI2));
                return C0EX3.LIZ((int) (jLIZ3 >> 32), C387380F0r.LIZJ(jLIZ3));
            }
            C0FHG c0fhgLIZ = C0FHI.LIZ(c0fhg);
            long jLJLI3 = c0fhg.LJLI(c0fhgLIZ);
            long j2 = c0fhgLIZ.j;
            long jLIZ4 = C371070EZy.LIZ(((int) (jLJLI3 >> 32)) + ((int) (j2 >> 32)), C387380F0r.LIZJ(jLJLI3) + C387380F0r.LIZJ(j2));
            long jLIZ5 = C371070EZy.LIZ(MathKt__MathJVMKt.roundToInt(C0EYM.LIZLLL(j)), MathKt__MathJVMKt.roundToInt(C0EYM.LJ(j)));
            long jLIZ6 = C371070EZy.LIZ(((int) (jLIZ4 >> 32)) + ((int) (jLIZ5 >> 32)), C387380F0r.LIZJ(jLIZ4) + C387380F0r.LIZJ(jLIZ5));
            C0FHG c0fhg2 = this.a;
            long jLJLI4 = c0fhg2.LJLI(C0FHI.LIZ(c0fhg2));
            long j3 = C0FHI.LIZ(c0fhg2).j;
            long jLIZ7 = C371070EZy.LIZ(((int) (jLJLI4 >> 32)) + ((int) (j3 >> 32)), C387380F0r.LIZJ(jLJLI4) + C387380F0r.LIZJ(j3));
            long jLIZ8 = C371070EZy.LIZ(((int) (jLIZ6 >> 32)) - ((int) (jLIZ7 >> 32)), C387380F0r.LIZJ(jLIZ6) - C387380F0r.LIZJ(jLIZ7));
            NodeCoordinator nodeCoordinator = C0FHI.LIZ(this.a).i.k;
            Intrinsics.checkNotNull(nodeCoordinator);
            NodeCoordinator nodeCoordinator2 = c0fhgLIZ.i.k;
            Intrinsics.checkNotNull(nodeCoordinator2);
            return nodeCoordinator.LJJIJLIJ(nodeCoordinator2, C0EX3.LIZ((int) (jLIZ8 >> 32), C387380F0r.LIZJ(jLIZ8)));
        }
        C0FHG c0fhgLIZ2 = C0FHI.LIZ(this.a);
        long jLJJIJLIJ = LJJIJLIJ(c0fhgLIZ2.l, j);
        NodeCoordinator nodeCoordinator3 = c0fhgLIZ2.i;
        nodeCoordinator3.getClass();
        int i = C0EYM.LJ;
        return C0EYM.LJII(jLJJIJLIJ, nodeCoordinator3.LJJIJLIJ(interfaceC372210Ebo, C0EYM.LIZIZ));
    }
}
