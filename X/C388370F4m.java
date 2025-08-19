package X;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388370F4m extends C0FK7 implements InterfaceC390010FAu {
    public long n;
    public C0F22 o;
    public float p;
    public InterfaceC388400F4p q;
    public C387000Ezf r;
    public LayoutDirection s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC388390F4o f1534t;
    public InterfaceC388400F4p u;

    @Override // X.InterfaceC390010FAu
    public final /* synthetic */ void LJJI() {
    }

    @Override // X.InterfaceC390010FAu
    public final void LJIIIIZZ(InterfaceC370990EZq interfaceC370990EZq) {
        AbstractC388390F4o abstractC388390F4oLIZ;
        C0FJY c0fjy;
        InterfaceC370990EZq interfaceC370990EZq2 = interfaceC370990EZq;
        if (this.q == C0F40.LIZ) {
            if (!ULong.m2047equalsimpl0(this.n, C0FBA.LJII)) {
                C388380F4n.LJFF(interfaceC370990EZq2, this.n, 0L, 0.0f, null, 126);
            }
            C0F22 c0f22 = this.o;
            if (c0f22 != null) {
                C388380F4n.LJ(interfaceC370990EZq2, c0f22, 0L, 0L, this.p, null, 0, 118);
            }
        } else {
            long jLIZIZ = interfaceC370990EZq2.LIZIZ();
            C387000Ezf c387000Ezf = this.r;
            int i = C387000Ezf.LIZLLL;
            if ((c387000Ezf instanceof C387000Ezf) && jLIZIZ == c387000Ezf.LIZ && interfaceC370990EZq2.getLayoutDirection() == this.s && Intrinsics.areEqual(this.u, this.q)) {
                abstractC388390F4oLIZ = this.f1534t;
                Intrinsics.checkNotNull(abstractC388390F4oLIZ);
            } else {
                abstractC388390F4oLIZ = this.q.LIZ(interfaceC370990EZq2.LIZIZ(), interfaceC370990EZq2.getLayoutDirection(), interfaceC370990EZq2);
            }
            C0FJY c0fjy2 = null;
            if (!ULong.m2047equalsimpl0(this.n, C0FBA.LJII)) {
                long j = this.n;
                C390410FCi c390410FCi = C390410FCi.LIZ;
                InterfaceC388360F4l.g4.getClass();
                int i2 = C0F3P.LIZIZ;
                if (abstractC388390F4oLIZ instanceof C388240F3z) {
                    C370530EXw c370530EXw = ((C388240F3z) abstractC388390F4oLIZ).LIZ;
                    interfaceC370990EZq2 = interfaceC370990EZq2;
                    interfaceC370990EZq2.LJJJI(j, C0EX3.LIZ(c370530EXw.LIZ, c370530EXw.LIZIZ), C386410Eyi.LIZ(c370530EXw.LIZJ - c370530EXw.LIZ, c370530EXw.LIZLLL - c370530EXw.LIZIZ), 1.0f, c390410FCi, null, i2);
                } else {
                    if (abstractC388390F4oLIZ instanceof C0F8L) {
                        C0F8L c0f8l = (C0F8L) abstractC388390F4oLIZ;
                        c0fjy = c0f8l.LIZIZ;
                        if (c0fjy == null) {
                            C0F8J c0f8j = c0f8l.LIZ;
                            float fLIZIZ = C0F8G.LIZIZ(c0f8j.LJII);
                            interfaceC370990EZq2 = interfaceC370990EZq2;
                            interfaceC370990EZq2.LJIJ(j, C0EX3.LIZ(c0f8j.LIZ, c0f8j.LIZIZ), C386410Eyi.LIZ(c0f8j.LIZJ - c0f8j.LIZ, c0f8j.LIZLLL - c0f8j.LIZIZ), C0F8H.LIZ(fLIZIZ, fLIZIZ), c390410FCi, 1.0f, null, i2);
                        }
                    } else if (abstractC388390F4oLIZ instanceof C388410F4q) {
                        abstractC388390F4oLIZ.getClass();
                        c0fjy = null;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC370990EZq2 = interfaceC370990EZq2;
                    interfaceC370990EZq2.LJLL(c0fjy, j, 1.0f, c390410FCi, null, i2);
                }
            }
            C0F22 c0f222 = this.o;
            if (c0f222 != null) {
                float f = this.p;
                C390410FCi c390410FCi2 = C390410FCi.LIZ;
                InterfaceC388360F4l.g4.getClass();
                int i3 = C0F3P.LIZIZ;
                if (abstractC388390F4oLIZ instanceof C388240F3z) {
                    C370530EXw c370530EXw2 = ((C388240F3z) abstractC388390F4oLIZ).LIZ;
                    interfaceC370990EZq2 = interfaceC370990EZq2;
                    interfaceC370990EZq2.LJLLILLLL(c0f222, C0EX3.LIZ(c370530EXw2.LIZ, c370530EXw2.LIZIZ), C386410Eyi.LIZ(c370530EXw2.LIZJ - c370530EXw2.LIZ, c370530EXw2.LIZLLL - c370530EXw2.LIZIZ), f, c390410FCi2, null, i3);
                } else {
                    if (abstractC388390F4oLIZ instanceof C0F8L) {
                        C0F8L c0f8l2 = (C0F8L) abstractC388390F4oLIZ;
                        c0fjy2 = c0f8l2.LIZIZ;
                        if (c0fjy2 == null) {
                            C0F8J c0f8j2 = c0f8l2.LIZ;
                            float fLIZIZ2 = C0F8G.LIZIZ(c0f8j2.LJII);
                            interfaceC370990EZq2.LJJIII(c0f222, C0EX3.LIZ(c0f8j2.LIZ, c0f8j2.LIZIZ), C386410Eyi.LIZ(c0f8j2.LIZJ - c0f8j2.LIZ, c0f8j2.LIZLLL - c0f8j2.LIZIZ), C0F8H.LIZ(fLIZIZ2, fLIZIZ2), f, c390410FCi2, null, i3);
                        }
                    } else if (abstractC388390F4oLIZ instanceof C388410F4q) {
                        abstractC388390F4oLIZ.getClass();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC370990EZq2.LJJLIL(c0fjy2, c0f222, f, c390410FCi2, null, i3);
                }
            }
            this.f1534t = abstractC388390F4oLIZ;
            this.r = new C387000Ezf(interfaceC370990EZq2.LIZIZ());
            this.s = interfaceC370990EZq2.getLayoutDirection();
            this.u = this.q;
        }
        interfaceC370990EZq2.LJJJJIZL();
    }

    public C388370F4m(long j, C0F22 c0f22, float f, InterfaceC388400F4p interfaceC388400F4p) {
        this.n = j;
        this.o = c0f22;
        this.p = f;
        this.q = interfaceC388400F4p;
    }
}
