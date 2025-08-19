package X;

import com.android.dx.Comparison;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Hp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373571Hp2 {
    public final C2373051HoC<?, ?> LIZ;
    public final List<C2373671HpC> LIZIZ = new ArrayList();
    public C2373671HpC LIZJ;
    public boolean LIZLLL;
    public final C2373611Hp6<?> LJ;
    public final List<C2373611Hp6<?>> LJFF;
    public final List<C2373611Hp6<?>> LJI;
    public final C2373121HoJ LJII;
    public final List<C2373671HpC> LJIIIIZZ;
    public final C2374481HqV LJIIIZ;

    public final void LJIIJJI() {
        if (this.LIZ.LIZIZ.equals(C2372751Hni.LJ)) {
            LIZ(new C2373641Hp9(C2374451HqS.LLFII, this.LJII, null, C2373401Hol.c), null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("declared ");
        sb.append(this.LIZ.LIZIZ);
        sb.append(" but returned void");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final void LJ() {
        C2374471HqU c2374471HqU;
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            Iterator it = ((ArrayList) this.LJI).iterator();
            int iLIZLLL = 0;
            while (it.hasNext()) {
                C2373611Hp6 c2373611Hp6 = (C2373611Hp6) it.next();
                c2373611Hp6.LIZJ = iLIZLLL;
                c2373611Hp6.LIZLLL = C2372881Hnv.LIZLLL(iLIZLLL, c2373611Hp6.LIZIZ.LIZIZ);
                iLIZLLL += c2373611Hp6.LIZIZ.LIZIZ.LIZLLL();
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((ArrayList) this.LJFF).iterator();
            int iLIZLLL2 = iLIZLLL;
            while (it2.hasNext()) {
                C2373611Hp6 c2373611Hp62 = (C2373611Hp6) it2.next();
                C2374331HqG c2374331HqGLJIIIIZZ = C2374331HqG.LJIIIIZZ(iLIZLLL2 - iLIZLLL);
                c2373611Hp62.LIZJ = iLIZLLL2;
                c2373611Hp62.LIZLLL = C2372881Hnv.LIZLLL(iLIZLLL2, c2373611Hp62.LIZIZ.LIZIZ);
                iLIZLLL2 += c2373611Hp62.LIZIZ.LIZIZ.LIZLLL();
                C2372761Hnj c2372761Hnj = c2373611Hp62.LIZIZ.LIZIZ;
                C2374471HqU c2374471HqU2 = C2374451HqS.LIZ;
                int iLIZJ = c2372761Hnj.LIZJ();
                if (iLIZJ != 4) {
                    if (iLIZJ != 5) {
                        if (iLIZJ != 6) {
                            if (iLIZJ != 7) {
                                if (iLIZJ == 9) {
                                    c2374471HqU = C2374451HqS.LJIIJ;
                                } else {
                                    C2374451HqS.LIZIZ(c2372761Hnj);
                                    throw null;
                                }
                            } else {
                                c2374471HqU = C2374451HqS.LJII;
                            }
                        } else {
                            c2374471HqU = C2374451HqS.LJI;
                        }
                    } else {
                        c2374471HqU = C2374451HqS.LJIIIIZZ;
                    }
                } else {
                    c2374471HqU = C2374451HqS.LJIIIZ;
                }
                arrayList.add(new C2373631Hp8(c2374471HqU, this.LJII, c2373611Hp62.LIZ(), C2373401Hol.c, c2374331HqGLJIIIIZZ));
            }
            ((ArrayList) ((C2373671HpC) ((ArrayList) this.LIZIZ).get(0)).LIZ).addAll(0, arrayList);
            return;
        }
        throw new AssertionError();
    }

    public final void LIZIZ(C2373671HpC c2373671HpC) {
        C2373571Hp2 c2373571Hp2 = c2373671HpC.LIZIZ;
        if (c2373571Hp2 == this) {
            return;
        }
        if (c2373571Hp2 == null) {
            c2373671HpC.LIZIZ = this;
            ((ArrayList) this.LIZIZ).add(c2373671HpC);
            return;
        }
        throw new IllegalArgumentException("Cannot adopt label; it belongs to another Code");
    }

    public final <T> C2373611Hp6<T> LJIIIZ(C2372751Hni<T> c2372751Hni) {
        if (!this.LIZLLL) {
            C2373611Hp6<T> c2373611Hp6 = new C2373611Hp6<>(this, c2372751Hni);
            ((ArrayList) this.LJI).add(c2373611Hp6);
            return c2373611Hp6;
        }
        throw new IllegalStateException("Cannot allocate locals after adding instructions");
    }

    public final void LJII(C2373671HpC c2373671HpC) {
        LIZIZ(c2373671HpC);
        if (!c2373671HpC.LIZJ) {
            c2373671HpC.LIZJ = true;
            if (this.LIZJ != null) {
                LIZIZ(c2373671HpC);
                LIZ(new C2373641Hp9(C2374451HqS.LJIIZILJ, this.LJII, null, C2373401Hol.c), c2373671HpC);
            }
            this.LIZJ = c2373671HpC;
            return;
        }
        throw new IllegalStateException("already marked");
    }

    public C2373571Hp2(C2373691HpE c2373691HpE) {
        ArrayList arrayList = new ArrayList();
        this.LJFF = arrayList;
        this.LJI = new ArrayList();
        this.LJII = C2373121HoJ.LIZLLL;
        new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = C2374481HqV.c;
        C2373051HoC<?, ?> c2373051HoC = c2373691HpE.LIZ;
        this.LIZ = c2373051HoC;
        if ((c2373691HpE.LIZIZ & 8) != 0) {
            this.LJ = null;
        } else {
            C2373611Hp6<?> c2373611Hp6 = new C2373611Hp6<>(this, c2373051HoC.LIZ);
            this.LJ = c2373611Hp6;
            arrayList.add(c2373611Hp6);
        }
        for (C2372751Hni<?> c2372751Hni : c2373051HoC.LIZLLL.LIZ) {
            this.LJFF.add(new C2373611Hp6<>(this, c2372751Hni));
        }
        C2373671HpC c2373671HpC = new C2373671HpC();
        this.LIZJ = c2373671HpC;
        LIZIZ(c2373671HpC);
        this.LIZJ.LIZJ = true;
    }

    public final void LJIIJ(C2373611Hp6<?> c2373611Hp6) {
        C2374471HqU c2374471HqU;
        if (c2373611Hp6.LIZIZ.equals(this.LIZ.LIZIZ)) {
            C2372761Hnj c2372761Hnj = c2373611Hp6.LIZIZ.LIZIZ;
            C2374471HqU c2374471HqU2 = C2374451HqS.LIZ;
            int iLIZJ = c2372761Hnj.LIZJ();
            if (iLIZJ != 0) {
                if (iLIZJ != 9) {
                    if (iLIZJ != 4) {
                        if (iLIZJ != 5) {
                            if (iLIZJ != 6) {
                                if (iLIZJ == 7) {
                                    c2374471HqU = C2374451HqS.LLI;
                                } else {
                                    C2374451HqS.LIZIZ(c2372761Hnj);
                                    throw null;
                                }
                            } else {
                                c2374471HqU = C2374451HqS.LLFZ;
                            }
                        } else {
                            c2374471HqU = C2374451HqS.LLIFFJFJJ;
                        }
                    } else {
                        c2374471HqU = C2374451HqS.LLII;
                    }
                } else {
                    c2374471HqU = C2374451HqS.LLIIII;
                }
            } else {
                c2374471HqU = C2374451HqS.LLFII;
            }
            C2373121HoJ c2373121HoJ = this.LJII;
            C2372881Hnv c2372881HnvLIZ = c2373611Hp6.LIZ();
            C2373401Hol c2373401Hol = new C2373401Hol(1);
            c2373401Hol.LJ(0, c2372881HnvLIZ);
            LIZ(new C2373641Hp9(c2374471HqU, c2373121HoJ, null, c2373401Hol), null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("declared ");
        sb.append(this.LIZ.LIZIZ);
        sb.append(" but returned ");
        sb.append(c2373611Hp6.LIZIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void LIZJ(C2373611Hp6 c2373611Hp6, C2372751Hni c2372751Hni) {
        if (c2373611Hp6.LIZIZ.equals(c2372751Hni)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requested ");
        sb.append(c2372751Hni);
        sb.append(" but was ");
        sb.append(c2373611Hp6.LIZIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(C2373611Hp6<?> c2373611Hp6, boolean z) {
        C2374471HqU c2374471HqU;
        if (z) {
            C2372761Hnj c2372761Hnj = c2373611Hp6.LIZIZ.LIZIZ;
            C2374471HqU c2374471HqU2 = C2374451HqS.LIZ;
            c2372761Hnj.getClass();
            c2374471HqU = new C2374471HqU(56, c2372761Hnj, C2374481HqV.c, null);
        } else {
            C2372761Hnj c2372761Hnj2 = c2373611Hp6.LIZIZ.LIZIZ;
            C2374471HqU c2374471HqU3 = C2374451HqS.LIZ;
            c2372761Hnj2.getClass();
            c2374471HqU = new C2374471HqU(55, c2372761Hnj2, C2374481HqV.c, null);
        }
        LIZ(new C2373641Hp9(c2374471HqU, this.LJII, c2373611Hp6.LIZ(), C2373401Hol.c), null);
    }

    public final <V> void LJIIL(C2372841Hnr<?, ? extends V> c2372841Hnr, C2373611Hp6<V> c2373611Hp6) {
        C2374471HqU c2374471HqU;
        C2372761Hnj c2372761Hnj = c2373611Hp6.LIZIZ.LIZIZ;
        C2374471HqU c2374471HqU2 = C2374451HqS.LIZ;
        switch (c2372761Hnj.b) {
            case 1:
                c2374471HqU = C2374451HqS.LLJJL;
                break;
            case 2:
                c2374471HqU = C2374451HqS.LLJJLIIIJLLLLLLLZ;
                break;
            case 3:
                c2374471HqU = C2374451HqS.LLJL;
                break;
            case 4:
                c2374471HqU = C2374451HqS.LLJJJJJIL;
                break;
            case 5:
                c2374471HqU = C2374451HqS.LLJJJJ;
                break;
            case 6:
                c2374471HqU = C2374451HqS.LLJJJ;
                break;
            case 7:
                c2374471HqU = C2374451HqS.LLJJJIL;
                break;
            case 8:
                c2374471HqU = C2374451HqS.LLJLIL;
                break;
            case 9:
                c2374471HqU = C2374451HqS.LLJJJJLIIL;
                break;
            default:
                C2374451HqS.LIZIZ(c2372761Hnj);
                throw null;
        }
        LIZ(new C2373591Hp4(c2374471HqU, this.LJII, C2373401Hol.c, this.LJIIIZ, c2372841Hnr.LIZJ), null);
        LJIIIIZZ(c2373611Hp6, true);
    }

    public final void LIZ(AbstractC2373601Hp5 abstractC2373601Hp5, C2373671HpC c2373671HpC) {
        C2373671HpC c2373671HpC2 = this.LIZJ;
        if (c2373671HpC2 != null && c2373671HpC2.LIZJ) {
            ((ArrayList) c2373671HpC2.LIZ).add(abstractC2373601Hp5);
            int i = abstractC2373601Hp5.a.LJ;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 6) {
                                if (c2373671HpC == null) {
                                    ArrayList arrayList = new ArrayList(this.LJIIIIZZ);
                                    C2373671HpC c2373671HpC3 = new C2373671HpC();
                                    LIZIZ(c2373671HpC3);
                                    C2373671HpC c2373671HpC4 = this.LIZJ;
                                    c2373671HpC4.LJ = c2373671HpC3;
                                    c2373671HpC4.LJFF = null;
                                    c2373671HpC4.LIZLLL = arrayList;
                                    this.LIZJ = c2373671HpC3;
                                    c2373671HpC3.LIZJ = true;
                                    return;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("unexpected branch: ");
                                sb.append(c2373671HpC);
                                throw new IllegalArgumentException(StringBuilderCache.release(sb));
                            }
                            throw new IllegalArgumentException();
                        }
                        if (c2373671HpC != null) {
                            List<C2373671HpC> listEmptyList = Collections.emptyList();
                            C2373671HpC c2373671HpC5 = new C2373671HpC();
                            LIZIZ(c2373671HpC5);
                            C2373671HpC c2373671HpC6 = this.LIZJ;
                            c2373671HpC6.LJ = c2373671HpC5;
                            c2373671HpC6.LJFF = c2373671HpC;
                            c2373671HpC6.LIZLLL = listEmptyList;
                            this.LIZJ = c2373671HpC5;
                            c2373671HpC5.LIZJ = true;
                            return;
                        }
                        throw new IllegalArgumentException("branch == null");
                    }
                    if (c2373671HpC != null) {
                        this.LIZJ.LJ = c2373671HpC;
                        this.LIZJ = null;
                        return;
                    }
                    throw new IllegalArgumentException("branch == null");
                }
                if (c2373671HpC == null) {
                    this.LIZJ = null;
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unexpected branch: ");
                sb2.append(c2373671HpC);
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
            if (c2373671HpC == null) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("unexpected branch: ");
            sb3.append(c2373671HpC);
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
        throw new IllegalStateException("no current label");
    }

    public final <T> void LIZLLL(Comparison comparison, C2373671HpC c2373671HpC, C2373611Hp6<?> c2373611Hp6) {
        LIZIZ(c2373671HpC);
        C2374471HqU c2374471HqURop = comparison.rop(C2374481HqV.LJII(c2373611Hp6.LIZIZ.LIZIZ));
        C2373121HoJ c2373121HoJ = this.LJII;
        C2372881Hnv c2372881HnvLIZ = c2373611Hp6.LIZ();
        C2373401Hol c2373401Hol = new C2373401Hol(1);
        c2373401Hol.LJ(0, c2372881HnvLIZ);
        LIZ(new C2373641Hp9(c2374471HqURop, c2373121HoJ, null, c2373401Hol), c2373671HpC);
    }

    public final <D, R> void LJI(C2373051HoC<D, R> c2373051HoC, C2373611Hp6<? super R> c2373611Hp6, C2373611Hp6<? extends D> c2373611Hp62, C2373611Hp6<?>... c2373611Hp6Arr) {
        C2372781Hnl c2372781HnlLJ = C2372781Hnl.LJ(c2373051HoC.LIZ(true));
        C2374471HqU c2374471HqU = C2374451HqS.LIZ;
        LJFF(new C2374471HqU(51, c2372781HnlLJ.LIZLLL(), C2374481HqV.j), c2373051HoC, c2373611Hp6, c2373611Hp62, c2373611Hp6Arr);
    }

    public final <D, R> void LJFF(C2374471HqU c2374471HqU, C2373051HoC<D, R> c2373051HoC, C2373611Hp6<? super R> c2373611Hp6, C2373611Hp6<? extends D> c2373611Hp62, C2373611Hp6<?>... c2373611Hp6Arr) {
        int i;
        C2373121HoJ c2373121HoJ = this.LJII;
        if (c2373611Hp62 != null) {
            i = 1;
        } else {
            i = 0;
        }
        C2373401Hol c2373401Hol = new C2373401Hol(c2373611Hp6Arr.length + i);
        if (c2373611Hp62 != null) {
            c2373401Hol.LJ(0, c2373611Hp62.LIZ());
        }
        for (int i2 = 0; i2 < c2373611Hp6Arr.length; i2++) {
            c2373401Hol.LJ(i2 + i, c2373611Hp6Arr[i2].LIZ());
        }
        LIZ(new C2373591Hp4(c2374471HqU, c2373121HoJ, c2373401Hol, this.LJIIIZ, c2373051HoC.LJ), null);
        if (c2373611Hp6 != null) {
            LJIIIIZZ(c2373611Hp6, false);
        }
    }
}
