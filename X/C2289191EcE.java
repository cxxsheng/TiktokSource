package X;

import androidx.core.util.Pools;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1EcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289191EcE implements InterfaceC2289541Ecn {
    public final InterfaceC2289531Ecm LIZLLL;
    public final Pools.SimplePool LIZ = new Pools.SimplePool(30);
    public final ArrayList<C2289281EcN> LIZIZ = new ArrayList<>();
    public final ArrayList<C2289281EcN> LIZJ = new ArrayList<>();
    public int LJFF = 0;
    public final C2289471Ecg LJ = new C2289471Ecg(this);

    public final boolean LJII() {
        if (this.LIZIZ.size() > 0) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        int size = this.LIZJ.size();
        for (int i = 0; i < size; i++) {
            ((C2289291EcO) this.LIZLLL).LIZ(this.LIZJ.get(i));
        }
        LJIIJJI(this.LIZJ);
        this.LJFF = 0;
    }

    public final void LIZJ() {
        LIZIZ();
        int size = this.LIZIZ.size();
        for (int i = 0; i < size; i++) {
            C2289281EcN c2289281EcN = this.LIZIZ.get(i);
            int i2 = c2289281EcN.LIZ;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 == 8) {
                            ((C2289291EcO) this.LIZLLL).LIZ(c2289281EcN);
                            C2289291EcO c2289291EcO = (C2289291EcO) this.LIZLLL;
                            c2289291EcO.LIZ.offsetPositionRecordsForMove(c2289281EcN.LIZIZ, c2289281EcN.LIZLLL);
                            c2289291EcO.LIZ.mItemsAddedOrRemoved = true;
                        }
                    } else {
                        ((C2289291EcO) this.LIZLLL).LIZ(c2289281EcN);
                        C2289291EcO c2289291EcO2 = (C2289291EcO) this.LIZLLL;
                        c2289291EcO2.LIZ.viewRangeUpdate(c2289281EcN.LIZIZ, c2289281EcN.LIZLLL, c2289281EcN.LIZJ);
                        c2289291EcO2.LIZ.mItemsChanged = true;
                    }
                } else {
                    ((C2289291EcO) this.LIZLLL).LIZ(c2289281EcN);
                    InterfaceC2289531Ecm interfaceC2289531Ecm = this.LIZLLL;
                    int i3 = c2289281EcN.LIZIZ;
                    int i4 = c2289281EcN.LIZLLL;
                    C2289291EcO c2289291EcO3 = (C2289291EcO) interfaceC2289531Ecm;
                    c2289291EcO3.LIZ.offsetPositionRecordsForRemove(i3, i4, true);
                    RecyclerView recyclerView = c2289291EcO3.LIZ;
                    recyclerView.mItemsAddedOrRemoved = true;
                    recyclerView.mState.mDeletedInvisibleItemCountSincePreviousLayout += i4;
                }
            } else {
                ((C2289291EcO) this.LIZLLL).LIZ(c2289281EcN);
                C2289291EcO c2289291EcO4 = (C2289291EcO) this.LIZLLL;
                c2289291EcO4.LIZ.offsetPositionRecordsForInsert(c2289281EcN.LIZIZ, c2289281EcN.LIZLLL);
                c2289291EcO4.LIZ.mItemsAddedOrRemoved = true;
            }
        }
        LJIIJJI(this.LIZIZ);
        this.LJFF = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2289191EcE.LJIIJ():void");
    }

    public final boolean LJI(int i) {
        if ((i & this.LJFF) != 0) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI(List<C2289281EcN> list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C2289281EcN c2289281EcN = (C2289281EcN) arrayList.get(i);
            c2289281EcN.LIZJ = null;
            this.LIZ.release(c2289281EcN);
        }
        arrayList.clear();
    }

    public C2289191EcE(C2289291EcO c2289291EcO) {
        this.LIZLLL = c2289291EcO;
    }

    public final boolean LIZ(int i) {
        int size = this.LIZJ.size();
        for (int i2 = 0; i2 < size; i2++) {
            C2289281EcN c2289281EcN = this.LIZJ.get(i2);
            int i3 = c2289281EcN.LIZ;
            if (i3 == 8) {
                if (LJFF(c2289281EcN.LIZLLL, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = c2289281EcN.LIZIZ;
                int i5 = c2289281EcN.LIZLLL + i4;
                while (i4 < i5) {
                    if (LJFF(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void LJIIIZ(C2289281EcN c2289281EcN) {
        this.LIZJ.add(c2289281EcN);
        int i = c2289281EcN.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 8) {
                        InterfaceC2289531Ecm interfaceC2289531Ecm = this.LIZLLL;
                        C2289291EcO c2289291EcO = (C2289291EcO) interfaceC2289531Ecm;
                        c2289291EcO.LIZ.offsetPositionRecordsForMove(c2289281EcN.LIZIZ, c2289281EcN.LIZLLL);
                        c2289291EcO.LIZ.mItemsAddedOrRemoved = true;
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown update op type for ");
                    sb.append(c2289281EcN);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                InterfaceC2289531Ecm interfaceC2289531Ecm2 = this.LIZLLL;
                C2289291EcO c2289291EcO2 = (C2289291EcO) interfaceC2289531Ecm2;
                c2289291EcO2.LIZ.viewRangeUpdate(c2289281EcN.LIZIZ, c2289281EcN.LIZLLL, c2289281EcN.LIZJ);
                c2289291EcO2.LIZ.mItemsChanged = true;
                return;
            }
            InterfaceC2289531Ecm interfaceC2289531Ecm3 = this.LIZLLL;
            C2289291EcO c2289291EcO3 = (C2289291EcO) interfaceC2289531Ecm3;
            c2289291EcO3.LIZ.offsetPositionRecordsForRemove(c2289281EcN.LIZIZ, c2289281EcN.LIZLLL, false);
            c2289291EcO3.LIZ.mItemsAddedOrRemoved = true;
            return;
        }
        InterfaceC2289531Ecm interfaceC2289531Ecm4 = this.LIZLLL;
        C2289291EcO c2289291EcO4 = (C2289291EcO) interfaceC2289531Ecm4;
        c2289291EcO4.LIZ.offsetPositionRecordsForInsert(c2289281EcN.LIZIZ, c2289281EcN.LIZLLL);
        c2289291EcO4.LIZ.mItemsAddedOrRemoved = true;
    }

    public final void LIZLLL(C2289281EcN c2289281EcN) {
        int i;
        int i2 = c2289281EcN.LIZ;
        if (i2 != 1 && i2 != 8) {
            int iLJIIL = LJIIL(c2289281EcN.LIZIZ, i2);
            int i3 = c2289281EcN.LIZIZ;
            int i4 = c2289281EcN.LIZ;
            if (i4 != 2) {
                if (i4 == 4) {
                    i = 1;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("op should be remove or update.");
                    sb.append(c2289281EcN);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                i = 0;
            }
            int i5 = 1;
            for (int i6 = 1; i6 < c2289281EcN.LIZLLL; i6++) {
                int iLJIIL2 = LJIIL(c2289281EcN.LIZIZ + (i * i6), c2289281EcN.LIZ);
                int i7 = c2289281EcN.LIZ;
                if (i7 == 2 ? iLJIIL2 == iLJIIL : !(i7 != 4 || iLJIIL2 != iLJIIL + 1)) {
                    i5++;
                } else {
                    C2289281EcN c2289281EcNLJIIIIZZ = LJIIIIZZ(i7, iLJIIL, i5, c2289281EcN.LIZJ);
                    LJ(c2289281EcNLJIIIIZZ, i3);
                    c2289281EcNLJIIIIZZ.LIZJ = null;
                    this.LIZ.release(c2289281EcNLJIIIIZZ);
                    if (c2289281EcN.LIZ == 4) {
                        i3 += i5;
                    }
                    i5 = 1;
                    iLJIIL = iLJIIL2;
                }
            }
            Object obj = c2289281EcN.LIZJ;
            c2289281EcN.LIZJ = null;
            this.LIZ.release(c2289281EcN);
            if (i5 > 0) {
                C2289281EcN c2289281EcNLJIIIIZZ2 = LJIIIIZZ(c2289281EcN.LIZ, iLJIIL, i5, obj);
                LJ(c2289281EcNLJIIIIZZ2, i3);
                c2289281EcNLJIIIIZZ2.LIZJ = null;
                this.LIZ.release(c2289281EcNLJIIIIZZ2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    public final void LJ(C2289281EcN c2289281EcN, int i) {
        ((C2289291EcO) this.LIZLLL).LIZ(c2289281EcN);
        int i2 = c2289281EcN.LIZ;
        if (i2 != 2) {
            if (i2 == 4) {
                C2289291EcO c2289291EcO = (C2289291EcO) this.LIZLLL;
                c2289291EcO.LIZ.viewRangeUpdate(i, c2289281EcN.LIZLLL, c2289281EcN.LIZJ);
                c2289291EcO.LIZ.mItemsChanged = true;
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
        InterfaceC2289531Ecm interfaceC2289531Ecm = this.LIZLLL;
        int i3 = c2289281EcN.LIZLLL;
        C2289291EcO c2289291EcO2 = (C2289291EcO) interfaceC2289531Ecm;
        c2289291EcO2.LIZ.offsetPositionRecordsForRemove(i, i3, true);
        RecyclerView recyclerView = c2289291EcO2.LIZ;
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.mDeletedInvisibleItemCountSincePreviousLayout += i3;
    }

    public final int LJFF(int i, int i2) {
        int size = this.LIZJ.size();
        while (i2 < size) {
            C2289281EcN c2289281EcN = this.LIZJ.get(i2);
            int i3 = c2289281EcN.LIZ;
            if (i3 == 8) {
                int i4 = c2289281EcN.LIZIZ;
                if (i4 == i) {
                    i = c2289281EcN.LIZLLL;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (c2289281EcN.LIZLLL <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = c2289281EcN.LIZIZ;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = c2289281EcN.LIZLLL;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += c2289281EcN.LIZLLL;
                }
            }
            i2++;
        }
        return i;
    }

    public final int LJIIL(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.LIZJ.size() - 1; size >= 0; size--) {
            C2289281EcN c2289281EcN = this.LIZJ.get(size);
            int i5 = c2289281EcN.LIZ;
            if (i5 == 8) {
                int i6 = c2289281EcN.LIZIZ;
                int i7 = c2289281EcN.LIZLLL;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i >= i4 && i <= i3) {
                    if (i4 == i6) {
                        if (i2 == 1) {
                            c2289281EcN.LIZLLL = i7 + 1;
                        } else if (i2 == 2) {
                            c2289281EcN.LIZLLL = i7 - 1;
                        }
                        i++;
                    } else {
                        if (i2 == 1) {
                            c2289281EcN.LIZIZ = i6 + 1;
                        } else if (i2 == 2) {
                            c2289281EcN.LIZIZ = i6 - 1;
                        }
                        i--;
                    }
                } else if (i < i6) {
                    if (i2 == 1) {
                        c2289281EcN.LIZIZ = i6 + 1;
                        c2289281EcN.LIZLLL = i7 + 1;
                    } else if (i2 == 2) {
                        c2289281EcN.LIZIZ = i6 - 1;
                        c2289281EcN.LIZLLL = i7 - 1;
                    }
                }
            } else {
                int i8 = c2289281EcN.LIZIZ;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= c2289281EcN.LIZLLL;
                    } else if (i5 == 2) {
                        i += c2289281EcN.LIZLLL;
                    }
                } else if (i2 == 1) {
                    c2289281EcN.LIZIZ = i8 + 1;
                } else if (i2 == 2) {
                    c2289281EcN.LIZIZ = i8 - 1;
                }
            }
        }
        for (int size2 = this.LIZJ.size() - 1; size2 >= 0; size2--) {
            C2289281EcN c2289281EcN2 = this.LIZJ.get(size2);
            if (c2289281EcN2.LIZ == 8) {
                int i9 = c2289281EcN2.LIZLLL;
                if (i9 == c2289281EcN2.LIZIZ || i9 < 0) {
                    this.LIZJ.remove(size2);
                    c2289281EcN2.LIZJ = null;
                    this.LIZ.release(c2289281EcN2);
                }
            } else if (c2289281EcN2.LIZLLL <= 0) {
                this.LIZJ.remove(size2);
                c2289281EcN2.LIZJ = null;
                this.LIZ.release(c2289281EcN2);
            }
        }
        return i;
    }

    public final C2289281EcN LJIIIIZZ(int i, int i2, int i3, Object obj) {
        C2289281EcN c2289281EcN = (C2289281EcN) this.LIZ.acquire();
        if (c2289281EcN == null) {
            return new C2289281EcN(i, i2, i3, obj);
        }
        c2289281EcN.LIZ = i;
        c2289281EcN.LIZIZ = i2;
        c2289281EcN.LIZLLL = i3;
        c2289281EcN.LIZJ = obj;
        return c2289281EcN;
    }
}
