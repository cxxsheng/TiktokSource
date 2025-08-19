package X;

import androidx.collection.RenamedLongSparseArray;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.NodeCoordinator;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Edo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373450Edo extends C373460Edp {
    public final C0FK7 LIZIZ;
    public NodeCoordinator LJ;
    public C373510Edu LJFF;
    public boolean LJI;
    public final C373520Edv LIZJ = new C373520Edv();
    public final RenamedLongSparseArray<C373240EdT> LIZLLL = new RenamedLongSparseArray<>(2);
    public boolean LJII = true;
    public boolean LJIIIIZZ = true;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Node(pointerInputFilter=");
        sb.append(this.LIZIZ);
        sb.append(", children=");
        sb.append(this.LIZ);
        sb.append(", pointerIds=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final void LIZLLL() {
        C392820FLp<C373450Edo> c392820FLp = this.LIZ;
        int i = c392820FLp.c;
        if (i > 0) {
            C373450Edo[] c373450EdoArr = c392820FLp.a;
            int i2 = 0;
            do {
                c373450EdoArr[i2].LIZLLL();
                i2++;
            } while (i2 < i);
        }
        C0FKA c0fkaLIZJ = this.LIZIZ;
        ?? c392820FLp2 = 0;
        while (c0fkaLIZJ != 0) {
            if (c0fkaLIZJ instanceof InterfaceC373440Edn) {
                ((InterfaceC373440Edn) c0fkaLIZJ).LJJJJI();
            } else if ((c0fkaLIZJ.c & 16) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                C0FK7 c0fk7 = c0fkaLIZJ.o;
                int i3 = 0;
                c392820FLp2 = c392820FLp2;
                c0fkaLIZJ = c0fkaLIZJ;
                while (c0fk7 != null) {
                    if ((c0fk7.c & 16) != 0) {
                        i3++;
                        c392820FLp2 = c392820FLp2;
                        if (i3 == 1) {
                            c0fkaLIZJ = c0fk7;
                        } else {
                            if (c392820FLp2 == 0) {
                                c392820FLp2 = new C392820FLp(new C0FK7[16]);
                            }
                            if (c0fkaLIZJ != 0) {
                                c392820FLp2.LIZIZ(c0fkaLIZJ);
                                c0fkaLIZJ = 0;
                            }
                            c392820FLp2.LIZIZ(c0fk7);
                        }
                    }
                    c0fk7 = c0fk7.f;
                    c392820FLp2 = c392820FLp2;
                    c0fkaLIZJ = c0fkaLIZJ;
                }
                if (i3 == 1) {
                }
            }
            c0fkaLIZJ = C0FK2.LIZJ(c392820FLp2);
        }
    }

    public C373450Edo(C0FK7 c0fk7) {
        this.LIZIZ = c0fk7;
    }

    @Override // X.C373460Edp
    public final void LIZIZ(C373500Edt c373500Edt) {
        super.LIZIZ(c373500Edt);
        C373510Edu c373510Edu = this.LJFF;
        if (c373510Edu == null) {
            return;
        }
        this.LJI = this.LJII;
        List<C373240EdT> list = c373510Edu.LIZ;
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C373240EdT c373240EdT = list.get(i);
            if (!c373240EdT.LIZLLL && (!c373500Edt.LIZ(c373240EdT.LIZ) || !this.LJII)) {
                C373520Edv c373520Edv = this.LIZJ;
                long j = c373240EdT.LIZ;
                int i2 = c373520Edv.LIZ;
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        break;
                    }
                    if (j == c373520Edv.LIZIZ[i3]) {
                        int i4 = c373520Edv.LIZ;
                        if (i3 < i4) {
                            int i5 = i4 - 1;
                            while (i3 < i5) {
                                long[] jArr = c373520Edv.LIZIZ;
                                int i6 = i3 + 1;
                                jArr[i3] = jArr[i6];
                                i3 = i6;
                            }
                            c373520Edv.LIZ--;
                        }
                    } else {
                        i3++;
                    }
                }
            }
        }
        this.LJII = false;
        if (c373510Edu.LIZJ == 5) {
            z = true;
        }
        this.LJIIIIZZ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final boolean LJ(C373500Edt c373500Edt) {
        C392820FLp<C373450Edo> c392820FLp;
        int i;
        boolean z = false;
        int i2 = 0;
        z = false;
        if (!this.LIZLLL.isEmpty() && this.LIZIZ.f1548m) {
            C373510Edu c373510Edu = this.LJFF;
            Intrinsics.checkNotNull(c373510Edu);
            NodeCoordinator nodeCoordinator = this.LJ;
            Intrinsics.checkNotNull(nodeCoordinator);
            long j = nodeCoordinator.c;
            C0FKA c0fkaLIZJ = this.LIZIZ;
            ?? c392820FLp2 = 0;
            while (c0fkaLIZJ != 0) {
                if (c0fkaLIZJ instanceof InterfaceC373440Edn) {
                    ((InterfaceC373440Edn) c0fkaLIZJ).LJJLI(c373510Edu, PointerEventPass.Final, j);
                } else if ((c0fkaLIZJ.c & 16) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                    C0FK7 c0fk7 = c0fkaLIZJ.o;
                    int i3 = 0;
                    c392820FLp2 = c392820FLp2;
                    c0fkaLIZJ = c0fkaLIZJ;
                    while (c0fk7 != null) {
                        if ((c0fk7.c & 16) != 0) {
                            i3++;
                            c392820FLp2 = c392820FLp2;
                            if (i3 == 1) {
                                c0fkaLIZJ = c0fk7;
                            } else {
                                if (c392820FLp2 == 0) {
                                    c392820FLp2 = new C392820FLp(new C0FK7[16]);
                                }
                                if (c0fkaLIZJ != 0) {
                                    c392820FLp2.LIZIZ(c0fkaLIZJ);
                                    c0fkaLIZJ = 0;
                                }
                                c392820FLp2.LIZIZ(c0fk7);
                            }
                        }
                        c0fk7 = c0fk7.f;
                        c392820FLp2 = c392820FLp2;
                        c0fkaLIZJ = c0fkaLIZJ;
                    }
                    if (i3 == 1) {
                    }
                }
                c0fkaLIZJ = C0FK2.LIZJ(c392820FLp2);
            }
            if (this.LIZIZ.f1548m && (i = (c392820FLp = this.LIZ).c) > 0) {
                C373450Edo[] c373450EdoArr = c392820FLp.a;
                do {
                    c373450EdoArr[i2].LJ(c373500Edt);
                    i2++;
                } while (i2 < i);
            }
            z = true;
        }
        LIZIZ(c373500Edt);
        this.LIZLLL.clear();
        this.LJ = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r9v10, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final boolean LJFF(C373500Edt c373500Edt, boolean z) {
        C392820FLp<C373450Edo> c392820FLp;
        int i;
        if (this.LIZLLL.isEmpty() || !this.LIZIZ.f1548m) {
            return false;
        }
        C373510Edu c373510Edu = this.LJFF;
        Intrinsics.checkNotNull(c373510Edu);
        NodeCoordinator nodeCoordinator = this.LJ;
        Intrinsics.checkNotNull(nodeCoordinator);
        long j = nodeCoordinator.c;
        C0FKA c0fkaLIZJ = this.LIZIZ;
        ?? c392820FLp2 = 0;
        while (c0fkaLIZJ != 0) {
            if (c0fkaLIZJ instanceof InterfaceC373440Edn) {
                ((InterfaceC373440Edn) c0fkaLIZJ).LJJLI(c373510Edu, PointerEventPass.Initial, j);
            } else if ((c0fkaLIZJ.c & 16) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                C0FK7 c0fk7 = c0fkaLIZJ.o;
                int i2 = 0;
                c392820FLp2 = c392820FLp2;
                c0fkaLIZJ = c0fkaLIZJ;
                while (c0fk7 != null) {
                    if ((c0fk7.c & 16) != 0) {
                        i2++;
                        c392820FLp2 = c392820FLp2;
                        if (i2 == 1) {
                            c0fkaLIZJ = c0fk7;
                        } else {
                            if (c392820FLp2 == 0) {
                                c392820FLp2 = new C392820FLp(new C0FK7[16]);
                            }
                            if (c0fkaLIZJ != 0) {
                                c392820FLp2.LIZIZ(c0fkaLIZJ);
                                c0fkaLIZJ = 0;
                            }
                            c392820FLp2.LIZIZ(c0fk7);
                        }
                    }
                    c0fk7 = c0fk7.f;
                    c392820FLp2 = c392820FLp2;
                    c0fkaLIZJ = c0fkaLIZJ;
                }
                if (i2 == 1) {
                }
            }
            c0fkaLIZJ = C0FK2.LIZJ(c392820FLp2);
        }
        if (this.LIZIZ.f1548m && (i = (c392820FLp = this.LIZ).c) > 0) {
            C373450Edo[] c373450EdoArr = c392820FLp.a;
            int i3 = 0;
            do {
                C373450Edo c373450Edo = c373450EdoArr[i3];
                Intrinsics.checkNotNull(this.LJ);
                c373450Edo.LJFF(c373500Edt, z);
                i3++;
            } while (i3 < i);
        }
        C0FKA c0fkaLIZJ2 = this.LIZIZ;
        if (c0fkaLIZJ2.f1548m) {
            ?? c392820FLp3 = 0;
            do {
                if (c0fkaLIZJ2 instanceof InterfaceC373440Edn) {
                    ((InterfaceC373440Edn) c0fkaLIZJ2).LJJLI(c373510Edu, PointerEventPass.Main, j);
                } else if ((c0fkaLIZJ2.c & 16) != 0 && (c0fkaLIZJ2 instanceof C0FKA)) {
                    C0FK7 c0fk72 = c0fkaLIZJ2.o;
                    int i4 = 0;
                    c392820FLp3 = c392820FLp3;
                    c0fkaLIZJ2 = c0fkaLIZJ2;
                    while (c0fk72 != null) {
                        if ((c0fk72.c & 16) != 0) {
                            i4++;
                            c392820FLp3 = c392820FLp3;
                            if (i4 == 1) {
                                c0fkaLIZJ2 = c0fk72;
                            } else {
                                if (c392820FLp3 == 0) {
                                    c392820FLp3 = new C392820FLp(new C0FK7[16]);
                                }
                                if (c0fkaLIZJ2 != 0) {
                                    c392820FLp3.LIZIZ(c0fkaLIZJ2);
                                    c0fkaLIZJ2 = 0;
                                }
                                c392820FLp3.LIZIZ(c0fk72);
                            }
                        }
                        c0fk72 = c0fk72.f;
                        c392820FLp3 = c392820FLp3;
                        c0fkaLIZJ2 = c0fkaLIZJ2;
                    }
                    if (i4 == 1) {
                    }
                }
                c0fkaLIZJ2 = C0FK2.LIZJ(c392820FLp3);
            } while (c0fkaLIZJ2 != 0);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // X.C373460Edp
    public final boolean LIZ(RenamedLongSparseArray<C373240EdT> renamedLongSparseArray, InterfaceC372210Ebo interfaceC372210Ebo, C373500Edt c373500Edt, boolean z) {
        Object obj;
        boolean z2;
        C373510Edu c373510Edu;
        int i;
        C373520Edv c373520Edv;
        int i2;
        boolean zLIZ = super.LIZ(renamedLongSparseArray, interfaceC372210Ebo, c373500Edt, z);
        C0FK7 c0fk7LIZJ = this.LIZIZ;
        ?? r2 = 1;
        if (!c0fk7LIZJ.f1548m) {
            return true;
        }
        C392820FLp c392820FLp = null;
        do {
            if (c0fk7LIZJ instanceof InterfaceC373440Edn) {
                this.LJ = C0FK2.LIZLLL(c0fk7LIZJ, 16);
            } else if ((c0fk7LIZJ.c & 16) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                int i3 = 0;
                for (C0FK7 c0fk7 = ((C0FKA) c0fk7LIZJ).o; c0fk7 != null; c0fk7 = c0fk7.f) {
                    if ((c0fk7.c & 16) != 0) {
                        i3++;
                        if (i3 == 1) {
                            c0fk7LIZJ = c0fk7;
                        } else {
                            if (c392820FLp == null) {
                                c392820FLp = new C392820FLp(new C0FK7[16]);
                            }
                            if (c0fk7LIZJ != null) {
                                c392820FLp.LIZIZ(c0fk7LIZJ);
                                c0fk7LIZJ = null;
                            }
                            c392820FLp.LIZIZ(c0fk7);
                        }
                    }
                }
                if (i3 == 1) {
                }
            }
            c0fk7LIZJ = C0FK2.LIZJ(c392820FLp);
        } while (c0fk7LIZJ != null);
        int size = renamedLongSparseArray.size();
        int i4 = 0;
        while (i4 < size) {
            long jKeyAt = renamedLongSparseArray.keyAt(i4);
            C373240EdT c373240EdTValueAt = renamedLongSparseArray.valueAt(i4);
            C373520Edv c373520Edv2 = this.LIZJ;
            int i5 = c373520Edv2.LIZ;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    break;
                }
                if (c373520Edv2.LIZIZ[i6] == jKeyAt) {
                    List<C371590Eao> listEmptyList = c373240EdTValueAt.LJIIJ;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    ArrayList arrayList = new ArrayList(listEmptyList.size());
                    List<C371590Eao> listEmptyList2 = c373240EdTValueAt.LJIIJ;
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    int size2 = listEmptyList2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        C371590Eao c371590Eao = listEmptyList2.get(i7);
                        long j = c371590Eao.LIZ;
                        NodeCoordinator nodeCoordinator = this.LJ;
                        Intrinsics.checkNotNull(nodeCoordinator);
                        arrayList.add(new C371590Eao(j, nodeCoordinator.LJJIJLIJ(interfaceC372210Ebo, c371590Eao.LIZIZ), c371590Eao.LIZJ));
                    }
                    RenamedLongSparseArray<C373240EdT> renamedLongSparseArray2 = this.LIZLLL;
                    NodeCoordinator nodeCoordinator2 = this.LJ;
                    Intrinsics.checkNotNull(nodeCoordinator2);
                    long jLJJIJLIJ = nodeCoordinator2.LJJIJLIJ(interfaceC372210Ebo, c373240EdTValueAt.LJI);
                    NodeCoordinator nodeCoordinator3 = this.LJ;
                    Intrinsics.checkNotNull(nodeCoordinator3);
                    C373240EdT c373240EdT = new C373240EdT(c373240EdTValueAt.LIZ, c373240EdTValueAt.LIZIZ, nodeCoordinator3.LJJIJLIJ(interfaceC372210Ebo, c373240EdTValueAt.LIZJ), c373240EdTValueAt.LIZLLL, c373240EdTValueAt.LJ, c373240EdTValueAt.LJFF, jLJJIJLIJ, c373240EdTValueAt.LJII, c373240EdTValueAt.LJIIIIZZ, arrayList, c373240EdTValueAt.LJIIIZ, c373240EdTValueAt.LJIIJJI);
                    c373240EdT.LJIIL = c373240EdTValueAt.LJIIL;
                    renamedLongSparseArray2.put(jKeyAt, c373240EdT);
                } else {
                    i6++;
                }
            }
            i4++;
            r2 = 1;
        }
        if (this.LIZLLL.isEmpty()) {
            this.LIZJ.LIZ = 0;
            this.LIZ.LJFF();
            return r2;
        }
        for (int i8 = this.LIZJ.LIZ - r2; -1 < i8; i8--) {
            if (!renamedLongSparseArray.containsKey(this.LIZJ.LIZIZ[i8]) && i8 < (i2 = (c373520Edv = this.LIZJ).LIZ)) {
                int i9 = i2 - 1;
                int i10 = i8;
                while (i10 < i9) {
                    long[] jArr = c373520Edv.LIZIZ;
                    int i11 = i10 + 1;
                    jArr[i10] = jArr[i11];
                    i10 = i11;
                }
                c373520Edv.LIZ--;
            }
        }
        ArrayList arrayList2 = new ArrayList(this.LIZLLL.size());
        int size3 = this.LIZLLL.size();
        for (int i12 = 0; i12 < size3; i12++) {
            arrayList2.add(this.LIZLLL.valueAt(i12));
        }
        C373510Edu c373510Edu2 = new C373510Edu(arrayList2, c373500Edt);
        int size4 = arrayList2.size();
        int i13 = 0;
        while (true) {
            if (i13 < size4) {
                obj = arrayList2.get(i13);
                if (c373500Edt.LIZ(((C373240EdT) obj).LIZ)) {
                    break;
                }
                i13++;
            } else {
                obj = null;
                break;
            }
        }
        C373240EdT c373240EdT2 = (C373240EdT) obj;
        if (c373240EdT2 != null) {
            if (!z) {
                this.LJII = false;
            } else if (!this.LJII && (c373240EdT2.LIZLLL || c373240EdT2.LJII)) {
                Intrinsics.checkNotNull(this.LJ);
                this.LJII = !C371320EaN.LIZLLL(c373240EdT2, r0.c);
            }
            boolean z3 = this.LJII;
            boolean z4 = this.LJI;
            int i14 = 5;
            if (z3 != z4 && ((i = c373510Edu2.LIZJ) == 3 || i == 4 || i == 5)) {
                if (z3) {
                    i14 = 4;
                }
                c373510Edu2.LIZJ = i14;
            } else {
                int i15 = c373510Edu2.LIZJ;
                if (i15 == 4 && z4 && !this.LJIIIIZZ) {
                    c373510Edu2.LIZJ = 3;
                } else if (i15 == 5 && z3 && c373240EdT2.LIZLLL) {
                    c373510Edu2.LIZJ = 3;
                }
            }
        }
        if (!zLIZ && c373510Edu2.LIZJ == 3 && (c373510Edu = this.LJFF) != null && c373510Edu.LIZ.size() == c373510Edu2.LIZ.size()) {
            int size5 = c373510Edu2.LIZ.size();
            for (int i16 = 0; i16 < size5; i16++) {
                if (!C0EYM.LIZIZ(c373510Edu.LIZ.get(i16).LIZJ, c373510Edu2.LIZ.get(i16).LIZJ)) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = true;
            break;
        }
        this.LJFF = c373510Edu2;
        return z2;
    }
}
