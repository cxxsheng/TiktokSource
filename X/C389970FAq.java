package X;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389970FAq implements InterfaceC388360F4l, InterfaceC370990EZq {
    public final C389960FAp a = new C389960FAp();
    public InterfaceC390010FAu b;

    @Override // X.InterfaceC388360F4l
    public final long LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // X.InterfaceC388360F4l
    public final void LJIIJJI(long j, float f, long j2, float f2, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LJIIJJI(j, f, j2, f2, abstractC390430FCk, c0fd9, i);
    }

    @Override // X.InterfaceC388360F4l
    public final void LJIJ(long j, long j2, long j3, long j4, AbstractC390430FCk abstractC390430FCk, float f, C0FD9 c0fd9, int i) {
        this.a.LJIJ(j, j2, j3, j4, abstractC390430FCk, f, c0fd9, i);
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJII(long j) {
        C389960FAp c389960FAp = this.a;
        c389960FAp.getClass();
        return C386950Eza.LIZJ(c389960FAp, j);
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJIII(C0F22 c0f22, long j, long j2, long j3, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LJJIII(c0f22, j, j2, j3, f, abstractC390430FCk, c0fd9, i);
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return this.a.LJJIIZI(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final int LJJIJIIJIL(float f) {
        C389960FAp c389960FAp = this.a;
        c389960FAp.getClass();
        return C386950Eza.LIZ(f, c389960FAp);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJIJIL(long j) {
        C389960FAp c389960FAp = this.a;
        c389960FAp.getClass();
        return C386950Eza.LIZIZ(c389960FAp, j);
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJJI(long j, long j2, long j3, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LJJJI(j, j2, j3, f, abstractC390430FCk, c0fd9, i);
    }

    @Override // X.InterfaceC371130Ea4
    public final float LJJJIL(long j) {
        C389960FAp c389960FAp = this.a;
        c389960FAp.getClass();
        return C0F05.LIZ(c389960FAp, j);
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJLIIIJJI(C0EV3 c0ev3, long j, long j2, long j3, long j4, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i, int i2) {
        this.a.LJJLIIIJJI(c0ev3, j, j2, j3, j4, f, abstractC390430FCk, c0fd9, i, i2);
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJLIIIJLJLI(long j, float f, float f2, long j2, long j3, float f3, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LJJLIIIJLJLI(j, f, f2, j2, j3, f3, abstractC390430FCk, c0fd9, i);
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJLIL(C0F8Q c0f8q, C0F22 c0f22, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LJJLIL(c0f8q, c0f22, f, abstractC390430FCk, c0fd9, i);
    }

    @Override // X.InterfaceC388360F4l
    public final long LJJLJLI() {
        return this.a.LJJLJLI();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return this.a.LJLJL(i);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return this.a.LJLJLJ(f);
    }

    @Override // X.InterfaceC388360F4l
    public final void LJLL(C0F8Q c0f8q, long j, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LJLL(c0f8q, j, f, abstractC390430FCk, c0fd9, i);
    }

    @Override // X.InterfaceC388360F4l
    public final void LJLLILLLL(C0F22 c0f22, long j, long j2, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LJLLILLLL(c0f22, j, j2, f, abstractC390430FCk, c0fd9, i);
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.a.getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.a.getFontScale();
    }

    @Override // X.InterfaceC388360F4l
    public final C389950FAo LJJIJ() {
        return this.a.b;
    }

    @Override // X.InterfaceC388360F4l
    public final LayoutDirection getLayoutDirection() {
        return this.a.a.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r12v11, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0FLp] */
    @Override // X.InterfaceC370990EZq
    public final void LJJJJIZL() {
        InterfaceC372460EcD canvas = this.a.b.getCanvas();
        InterfaceC390010FAu interfaceC390010FAu = this.b;
        Intrinsics.checkNotNull(interfaceC390010FAu);
        C0FKA c0fkaLIZJ = interfaceC390010FAu.getNode().f;
        if (c0fkaLIZJ != 0 && (c0fkaLIZJ.d & 4) != 0) {
            do {
                int i = c0fkaLIZJ.c;
                if ((i & 2) != 0) {
                    break;
                }
                if ((i & 4) != 0) {
                    ?? c392820FLp = 0;
                    do {
                        if (c0fkaLIZJ instanceof InterfaceC390010FAu) {
                            InterfaceC390010FAu interfaceC390010FAu2 = (InterfaceC390010FAu) c0fkaLIZJ;
                            NodeCoordinator nodeCoordinatorLIZLLL = C0FK2.LIZLLL(interfaceC390010FAu2, 4);
                            long jLIZIZ = C386400Eyh.LIZIZ(nodeCoordinatorLIZLLL.c);
                            LayoutNode layoutNode = nodeCoordinatorLIZLLL.i;
                            layoutNode.getClass();
                            C0FBS.LIZ(layoutNode).getSharedDrawScope().LIZLLL(canvas, jLIZIZ, nodeCoordinatorLIZLLL, interfaceC390010FAu2);
                        } else if ((c0fkaLIZJ.c & 4) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                            C0FK7 c0fk7 = c0fkaLIZJ.o;
                            int i2 = 0;
                            c392820FLp = c392820FLp;
                            c0fkaLIZJ = c0fkaLIZJ;
                            while (c0fk7 != null) {
                                if ((c0fk7.c & 4) != 0) {
                                    i2++;
                                    c392820FLp = c392820FLp;
                                    if (i2 == 1) {
                                        c0fkaLIZJ = c0fk7;
                                    } else {
                                        if (c392820FLp == 0) {
                                            c392820FLp = new C392820FLp(new C0FK7[16]);
                                        }
                                        if (c0fkaLIZJ != 0) {
                                            c392820FLp.LIZIZ(c0fkaLIZJ);
                                            c0fkaLIZJ = 0;
                                        }
                                        c392820FLp.LIZIZ(c0fk7);
                                    }
                                }
                                c0fk7 = c0fk7.f;
                                c392820FLp = c392820FLp;
                                c0fkaLIZJ = c0fkaLIZJ;
                            }
                            if (i2 == 1) {
                            }
                        }
                        c0fkaLIZJ = C0FK2.LIZJ(c392820FLp);
                    } while (c0fkaLIZJ != 0);
                    return;
                }
                c0fkaLIZJ = c0fkaLIZJ.f;
            } while (c0fkaLIZJ != 0);
        }
        NodeCoordinator nodeCoordinatorLIZLLL2 = C0FK2.LIZLLL(interfaceC390010FAu, 4);
        if (nodeCoordinatorLIZLLL2.LJLJLLL() == interfaceC390010FAu.getNode()) {
            nodeCoordinatorLIZLLL2 = nodeCoordinatorLIZLLL2.j;
            Intrinsics.checkNotNull(nodeCoordinatorLIZLLL2);
        }
        nodeCoordinatorLIZLLL2.LLF(canvas);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return f * this.a.getDensity();
    }

    public final void LIZLLL(InterfaceC372460EcD interfaceC372460EcD, long j, NodeCoordinator nodeCoordinator, InterfaceC390010FAu interfaceC390010FAu) {
        InterfaceC390010FAu interfaceC390010FAu2 = this.b;
        this.b = interfaceC390010FAu;
        C389960FAp c389960FAp = this.a;
        LayoutDirection layoutDirection = nodeCoordinator.i.r;
        C389980FAr c389980FAr = c389960FAp.a;
        InterfaceC371120Ea3 interfaceC371120Ea3 = c389980FAr.LIZ;
        LayoutDirection layoutDirection2 = c389980FAr.LIZIZ;
        InterfaceC372460EcD interfaceC372460EcD2 = c389980FAr.LIZJ;
        long j2 = c389980FAr.LIZLLL;
        c389980FAr.LIZ = nodeCoordinator;
        c389980FAr.LIZIZ = layoutDirection;
        c389980FAr.LIZJ = interfaceC372460EcD;
        c389980FAr.LIZLLL = j;
        interfaceC372460EcD.save();
        interfaceC390010FAu.LJIIIIZZ(this);
        interfaceC372460EcD.restore();
        C389980FAr c389980FAr2 = c389960FAp.a;
        c389980FAr2.LIZ = interfaceC371120Ea3;
        c389980FAr2.LIZIZ = layoutDirection2;
        c389980FAr2.LIZJ = interfaceC372460EcD2;
        c389980FAr2.LIZLLL = j2;
        this.b = interfaceC390010FAu2;
    }
}
