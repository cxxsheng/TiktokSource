package X;

import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.GlobalSnapshot;
import androidx.compose.runtime.snapshots.NestedReadonlySnapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import androidx.compose.runtime.snapshots.SnapshotKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FR5, reason: invalid class name */
/* loaded from: classes54.dex */
public class C0FR5 extends C0FR4 {
    public static final int[] LJIILJJIL = new int[0];
    public final Function1<Object, Unit> LJFF;
    public final Function1<Object, Unit> LJI;
    public int LJII;
    public IdentityArraySet<C0FRD> LJIIIIZZ;
    public List<? extends C0FRD> LJIIIZ;
    public SnapshotIdSet LJIIJ;
    public int[] LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;

    @Override // X.C0FR4
    public boolean LJI() {
        return false;
    }

    @Override // X.C0FR4
    public final Function1<Object, Unit> LJFF() {
        return this.LJFF;
    }

    @Override // X.C0FR4
    public int LJII() {
        return this.LJII;
    }

    @Override // X.C0FR4
    public final Function1<Object, Unit> LJIIIIZZ() {
        return this.LJI;
    }

    public IdentityArraySet<C0FRD> LJIL() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0FR4
    public void LJIIJ() {
        this.LJIIL++;
    }

    @Override // X.C0FR4
    public void LIZJ() {
        if (!this.LIZJ) {
            super.LIZJ();
            LJIIJJI();
        }
    }

    @Override // X.C0FR4
    public void LJIIL() {
        if (!this.LJIILIIL && !this.LIZJ) {
            LJIJJ();
        }
    }

    @Override // X.C0FR4
    public final void LIZIZ() {
        SnapshotKt.LIZLLL = SnapshotKt.LIZLLL.LIZLLL(LIZLLL()).LIZ(this.LJIIJ);
    }

    @Override // X.C0FR4
    public final void LJIILJJIL() {
        int length = this.LJIIJJI.length;
        for (int i = 0; i < length; i++) {
            SnapshotKt.LJIJ(this.LJIIJJI[i]);
        }
        int i2 = this.LIZLLL;
        if (i2 >= 0) {
            SnapshotKt.LJIJ(i2);
            this.LIZLLL = -1;
        }
    }

    public final void LJJIIJ() {
        if (this.LJIILIIL && this.LIZLLL < 0) {
            "Unsupported operation on a disposed or applied snapshot".toString();
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
    }

    @Override // X.C0FR4
    public void LJIIJJI() {
        int i = this.LJIIL;
        if (i > 0) {
            int i2 = i - 1;
            this.LJIIL = i2;
            if (i2 == 0 && !this.LJIILIIL) {
                IdentityArraySet<C0FRD> identityArraySetLJIL = LJIL();
                if (identityArraySetLJIL != null) {
                    if (true ^ this.LJIILIIL) {
                        LJJII(null);
                        int iLIZLLL = LIZLLL();
                        Object[] objArr = identityArraySetLJIL.b;
                        int i3 = identityArraySetLJIL.a;
                        for (int i4 = 0; i4 < i3; i4++) {
                            Object obj = objArr[i4];
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                            for (C0FR2 c0fr2LJIILLIIL = ((C0FRD) obj).LJIILLIIL(); c0fr2LJIILLIIL != null; c0fr2LJIILLIIL = c0fr2LJIILLIIL.LIZIZ) {
                                int i5 = c0fr2LJIILLIIL.LIZ;
                                if (i5 == iLIZLLL || CollectionsKt___CollectionsKt.contains(this.LJIIJ, Integer.valueOf(i5))) {
                                    c0fr2LJIILLIIL.LIZ = 0;
                                }
                            }
                        }
                    } else {
                        "Unsupported operation on a snapshot that has been applied".toString();
                        throw new IllegalStateException("Unsupported operation on a snapshot that has been applied");
                    }
                }
                LIZ();
                return;
            }
            return;
        }
        "no pending nested snapshots".toString();
        throw new IllegalArgumentException("no pending nested snapshots");
    }

    public final void LJIJJ() {
        LJJI(LIZLLL());
        if (!this.LJIILIIL && !this.LIZJ) {
            int iLIZLLL = LIZLLL();
            synchronized (SnapshotKt.LIZJ) {
                int i = SnapshotKt.LJ;
                SnapshotKt.LJ = i + 1;
                LJIILLIIL(i);
                SnapshotKt.LIZLLL = SnapshotKt.LIZLLL.LJIIIIZZ(LIZLLL());
            }
            SnapshotIdSet snapshotIdSetLJ = LJ();
            int iLIZLLL2 = LIZLLL();
            for (int i2 = iLIZLLL + 1; i2 < iLIZLLL2; i2++) {
                snapshotIdSetLJ = snapshotIdSetLJ.LJIIIIZZ(i2);
            }
            LJIIZILJ(snapshotIdSetLJ);
        }
    }

    public C0FRE LJIJJLI() {
        Map<C0FR2, C0FR2> mapLJIIJJI;
        IdentityArraySet<C0FRD> identityArraySet;
        IdentityArraySet<C0FRD> identityArraySetLJIL = LJIL();
        if (identityArraySetLJIL != null) {
            AtomicReference<GlobalSnapshot> atomicReference = SnapshotKt.LJIIIZ;
            mapLJIIJJI = SnapshotKt.LJIIJJI(atomicReference.get(), this, SnapshotKt.LIZLLL.LIZLLL(atomicReference.get().LIZIZ));
        } else {
            mapLJIIJJI = null;
        }
        List<? extends Function2<? super Set<? extends Object>, ? super C0FR4, Unit>> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        synchronized (SnapshotKt.LIZJ) {
            SnapshotKt.LJIJJ(this);
            if (identityArraySetLJIL != null && identityArraySetLJIL.a != 0) {
                GlobalSnapshot globalSnapshot = SnapshotKt.LJIIIZ.get();
                C0FRE c0freLJJ = LJJ(SnapshotKt.LJ, mapLJIIJJI, SnapshotKt.LIZLLL.LIZLLL(globalSnapshot.LIZIZ));
                if (!Intrinsics.areEqual(c0freLJJ, C0FRG.LIZ)) {
                    return c0freLJJ;
                }
                LIZIZ();
                SnapshotKt.LJIJI(globalSnapshot, SnapshotKt.LIZ);
                identityArraySet = globalSnapshot.LJIIIIZZ;
                LJJII(null);
                globalSnapshot.LJIIIIZZ = null;
                listEmptyList = SnapshotKt.LJII;
            } else {
                LIZIZ();
                GlobalSnapshot globalSnapshot2 = SnapshotKt.LJIIIZ.get();
                SnapshotKt.LJIJI(globalSnapshot2, SnapshotKt.LIZ);
                identityArraySet = globalSnapshot2.LJIIIIZZ;
                if (identityArraySet != null && !identityArraySet.isEmpty()) {
                    listEmptyList = SnapshotKt.LJII;
                } else {
                    identityArraySet = null;
                }
            }
            this.LJIILIIL = true;
            if (identityArraySet != null && !identityArraySet.isEmpty()) {
                Intrinsics.checkNotNull(identityArraySet);
                int size = listEmptyList.size();
                for (int i = 0; i < size; i++) {
                    listEmptyList.get(i).invoke(identityArraySet, this);
                }
            }
            if (identityArraySetLJIL != null && !identityArraySetLJIL.isEmpty()) {
                int size2 = listEmptyList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    listEmptyList.get(i2).invoke(identityArraySetLJIL, this);
                }
            }
            synchronized (SnapshotKt.LIZJ) {
                LJIILJJIL();
                SnapshotKt.LIZJ();
                if (identityArraySet != null) {
                    Object[] objArr = identityArraySet.b;
                    int i3 = identityArraySet.a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        Object obj = objArr[i4];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                        SnapshotKt.LJIILJJIL((C0FRD) obj);
                    }
                }
                if (identityArraySetLJIL != null) {
                    Object[] objArr2 = identityArraySetLJIL.b;
                    int i5 = identityArraySetLJIL.a;
                    for (int i6 = 0; i6 < i5; i6++) {
                        Object obj2 = objArr2[i6];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                        SnapshotKt.LJIILJJIL((C0FRD) obj2);
                    }
                }
                List<? extends C0FRD> list = this.LJIIIZ;
                if (list != null) {
                    int size3 = list.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        SnapshotKt.LJIILJJIL(list.get(i7));
                    }
                }
                this.LJIIIZ = null;
            }
            return C0FRG.LIZ;
        }
    }

    @Override // X.C0FR4
    public void LJIJ(int i) {
        this.LJII = i;
    }

    public void LJJII(IdentityArraySet<C0FRD> identityArraySet) {
        this.LJIIIIZZ = identityArraySet;
    }

    public final void LJJI(int i) {
        synchronized (SnapshotKt.LIZJ) {
            this.LJIIJ = this.LJIIJ.LJIIIIZZ(i);
        }
    }

    public final void LJJIFFI(SnapshotIdSet snapshotIdSet) {
        synchronized (SnapshotKt.LIZJ) {
            this.LJIIJ = this.LJIIJ.LJI(snapshotIdSet);
        }
    }

    @Override // X.C0FR4
    public void LJIILIIL(C0FRD c0frd) {
        IdentityArraySet<C0FRD> identityArraySetLJIL = LJIL();
        if (identityArraySetLJIL == null) {
            identityArraySetLJIL = new IdentityArraySet<>();
            LJJII(identityArraySetLJIL);
        }
        identityArraySetLJIL.add(c0frd);
    }

    @Override // X.C0FR4
    public C0FR4 LJIJI(Function1<Object, Unit> function1) {
        NestedReadonlySnapshot nestedReadonlySnapshot;
        if (!this.LIZJ) {
            LJJIIJ();
            int iLIZLLL = LIZLLL();
            LJJI(LIZLLL());
            Object obj = SnapshotKt.LIZJ;
            synchronized (obj) {
                int i = SnapshotKt.LJ;
                SnapshotKt.LJ = i + 1;
                SnapshotKt.LIZLLL = SnapshotKt.LIZLLL.LJIIIIZZ(i);
                SnapshotIdSet snapshotIdSetLJ = LJ();
                while (true) {
                    iLIZLLL++;
                    if (iLIZLLL >= i) {
                        break;
                    }
                    snapshotIdSetLJ = snapshotIdSetLJ.LJIIIIZZ(iLIZLLL);
                }
                nestedReadonlySnapshot = new NestedReadonlySnapshot(i, snapshotIdSetLJ, function1, this);
            }
            if (!this.LJIILIIL && !this.LIZJ) {
                int iLIZLLL2 = LIZLLL();
                synchronized (obj) {
                    int i2 = SnapshotKt.LJ;
                    SnapshotKt.LJ = i2 + 1;
                    LJIILLIIL(i2);
                    SnapshotKt.LIZLLL = SnapshotKt.LIZLLL.LJIIIIZZ(LIZLLL());
                }
                SnapshotIdSet snapshotIdSetLJ2 = LJ();
                int iLIZLLL3 = LIZLLL();
                for (int i3 = iLIZLLL2 + 1; i3 < iLIZLLL3; i3++) {
                    snapshotIdSetLJ2 = snapshotIdSetLJ2.LJIIIIZZ(i3);
                }
                LJIIZILJ(snapshotIdSetLJ2);
            }
            return nestedReadonlySnapshot;
        }
        "Cannot use a disposed snapshot".toString();
        throw new IllegalArgumentException("Cannot use a disposed snapshot");
    }

    public C0FR5 LJJIII(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        C0FR5 c0fr5;
        if (!this.LIZJ) {
            LJJIIJ();
            LJJI(LIZLLL());
            Object obj = SnapshotKt.LIZJ;
            synchronized (obj) {
                final int i = SnapshotKt.LJ;
                SnapshotKt.LJ = i + 1;
                SnapshotKt.LIZLLL = SnapshotKt.LIZLLL.LJIIIIZZ(i);
                final SnapshotIdSet snapshotIdSetLJ = LJ();
                LJIIZILJ(snapshotIdSetLJ.LJIIIIZZ(i));
                for (int iLIZLLL = LIZLLL() + 1; iLIZLLL < i; iLIZLLL++) {
                    snapshotIdSetLJ = snapshotIdSetLJ.LJIIIIZZ(iLIZLLL);
                }
                final Function1<Object, Unit> function1LJI = SnapshotKt.LJI(function1, this.LJFF, true);
                final Function1<Object, Unit> function1LJII = SnapshotKt.LJII(function12, this.LJI);
                c0fr5 = new C0FR5(i, snapshotIdSetLJ, function1LJI, function1LJII, this) { // from class: X.0FR6
                    public final C0FR5 LJIILL;
                    public boolean LJIILLIIL;

                    @Override // X.C0FR5, X.C0FR4
                    public final void LIZJ() {
                        if (!this.LIZJ) {
                            super.LIZJ();
                            if (!this.LJIILLIIL) {
                                this.LJIILLIIL = true;
                                this.LJIILL.LJIIJJI();
                            }
                        }
                    }

                    @Override // X.C0FR5
                    public final C0FRE LJIJJLI() {
                        Map<C0FR2, C0FR2> mapLJIIJJI;
                        C0FR5 c0fr52 = this.LJIILL;
                        if (!c0fr52.LJIILIIL && !c0fr52.LIZJ) {
                            IdentityArraySet<C0FRD> identityArraySet = this.LJIIIIZZ;
                            int i2 = this.LIZIZ;
                            if (identityArraySet != null) {
                                mapLJIIJJI = SnapshotKt.LJIIJJI(c0fr52, this, c0fr52.LJ());
                            } else {
                                mapLJIIJJI = null;
                            }
                            synchronized (SnapshotKt.LIZJ) {
                                SnapshotKt.LJIJJ(this);
                                if (identityArraySet != null && identityArraySet.a != 0) {
                                    C0FRE c0freLJJ = LJJ(this.LJIILL.LIZLLL(), mapLJIIJJI, this.LJIILL.LJ());
                                    if (!Intrinsics.areEqual(c0freLJJ, C0FRG.LIZ)) {
                                        return c0freLJJ;
                                    }
                                    IdentityArraySet<C0FRD> identityArraySetLJIL = this.LJIILL.LJIL();
                                    if (identityArraySetLJIL != null) {
                                        identityArraySetLJIL.addAll((Collection<? extends C0FRD>) identityArraySet);
                                    } else {
                                        this.LJIILL.LJJII(identityArraySet);
                                        this.LJIIIIZZ = null;
                                    }
                                } else {
                                    LIZ();
                                }
                                if (this.LJIILL.LIZLLL() < i2) {
                                    this.LJIILL.LJIJJ();
                                }
                                C0FR5 c0fr53 = this.LJIILL;
                                c0fr53.LJIIZILJ(c0fr53.LJ().LIZLLL(i2).LIZ(this.LJIIJ));
                                this.LJIILL.LJJI(i2);
                                C0FR5 c0fr54 = this.LJIILL;
                                int i3 = this.LIZLLL;
                                this.LIZLLL = -1;
                                if (i3 >= 0) {
                                    c0fr54.LJIIJJI = ArraysKt___ArraysJvmKt.plus(c0fr54.LJIIJJI, i3);
                                } else {
                                    c0fr54.getClass();
                                }
                                this.LJIILL.LJJIFFI(this.LJIIJ);
                                C0FR5 c0fr55 = this.LJIILL;
                                int[] iArrPlus = this.LJIIJJI;
                                c0fr55.getClass();
                                if (iArrPlus.length != 0) {
                                    int[] iArr = c0fr55.LJIIJJI;
                                    if (iArr.length != 0) {
                                        iArrPlus = ArraysKt___ArraysJvmKt.plus(iArr, iArrPlus);
                                    }
                                    c0fr55.LJIIJJI = iArrPlus;
                                }
                                this.LJIILIIL = true;
                                if (!this.LJIILLIIL) {
                                    this.LJIILLIIL = true;
                                    this.LJIILL.LJIIJJI();
                                }
                                return C0FRG.LIZ;
                            }
                        }
                        return new C0FRF();
                    }

                    {
                        this.LJIILL = this;
                        this.LJIIJ();
                    }
                };
            }
            if (!this.LJIILIIL && !this.LIZJ) {
                int iLIZLLL2 = LIZLLL();
                synchronized (obj) {
                    int i2 = SnapshotKt.LJ;
                    SnapshotKt.LJ = i2 + 1;
                    LJIILLIIL(i2);
                    SnapshotKt.LIZLLL = SnapshotKt.LIZLLL.LJIIIIZZ(LIZLLL());
                }
                SnapshotIdSet snapshotIdSetLJ2 = LJ();
                int iLIZLLL3 = LIZLLL();
                for (int i3 = iLIZLLL2 + 1; i3 < iLIZLLL3; i3++) {
                    snapshotIdSetLJ2 = snapshotIdSetLJ2.LJIIIIZZ(i3);
                }
                LJIIZILJ(snapshotIdSetLJ2);
            }
            return c0fr5;
        }
        "Cannot use a disposed snapshot".toString();
        throw new IllegalArgumentException("Cannot use a disposed snapshot");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    public final C0FRE LJJ(int i, Map<C0FR2, ? extends C0FR2> map, SnapshotIdSet snapshotIdSet) {
        C0FR2 c0fr2LJIILLIIL;
        C0FR2 c0fr2LJIILJJIL;
        Pair pair;
        SnapshotIdSet snapshotIdSetLJI = LJ().LJIIIIZZ(LIZLLL()).LJI(this.LJIIJ);
        IdentityArraySet identityArraySetLJIL = LJIL();
        Intrinsics.checkNotNull(identityArraySetLJIL);
        Object[] objArr = identityArraySetLJIL.b;
        int i2 = identityArraySetLJIL.a;
        int i3 = 0;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        while (i3 < i2) {
            Object obj = objArr[i3];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            C0FRD c0frd = (C0FRD) obj;
            C0FR2 c0fr2LJIILLIIL2 = c0frd.LJIILLIIL();
            C0FR2 c0fr2LJIILLIIL3 = SnapshotKt.LJIILLIIL(c0fr2LJIILLIIL2, i, snapshotIdSet);
            if (c0fr2LJIILLIIL3 != null && (c0fr2LJIILLIIL = SnapshotKt.LJIILLIIL(c0fr2LJIILLIIL2, LIZLLL(), snapshotIdSetLJI)) != null && !Intrinsics.areEqual(c0fr2LJIILLIIL3, c0fr2LJIILLIIL)) {
                C0FR2 c0fr2LJIILLIIL4 = SnapshotKt.LJIILLIIL(c0fr2LJIILLIIL2, LIZLLL(), LJ());
                if (c0fr2LJIILLIIL4 != null) {
                    if ((map == null || (c0fr2LJIILJJIL = map.get(c0fr2LJIILLIIL3)) == null) && (c0fr2LJIILJJIL = c0frd.LJIILJJIL(c0fr2LJIILLIIL, c0fr2LJIILLIIL3, c0fr2LJIILLIIL4)) == null) {
                        return new C0FRF();
                    }
                    if (!Intrinsics.areEqual(c0fr2LJIILJJIL, c0fr2LJIILLIIL4)) {
                        if (Intrinsics.areEqual(c0fr2LJIILJJIL, c0fr2LJIILLIIL3)) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(TuplesKt.to(c0frd, c0fr2LJIILLIIL3.LIZIZ()));
                            arrayList2 = arrayList2;
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c0frd);
                        } else {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            if (!Intrinsics.areEqual(c0fr2LJIILJJIL, c0fr2LJIILLIIL)) {
                                pair = TuplesKt.to(c0frd, c0fr2LJIILJJIL);
                            } else {
                                pair = TuplesKt.to(c0frd, c0fr2LJIILLIIL.LIZIZ());
                            }
                            arrayList.add(pair);
                        }
                    }
                } else {
                    SnapshotKt.LJIILL();
                    throw null;
                }
            }
            i3++;
            arrayList2 = arrayList2;
        }
        if (arrayList != null) {
            LJIJJ();
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                Pair pair2 = (Pair) arrayList.get(i4);
                C0FRD c0frd2 = (C0FRD) pair2.getFirst();
                C0FR2 c0fr2 = (C0FR2) pair2.getSecond();
                c0fr2.LIZ = LIZLLL();
                synchronized (SnapshotKt.LIZJ) {
                    c0fr2.LIZIZ = c0frd2.LJIILLIIL();
                    c0frd2.LJI(c0fr2);
                }
            }
        }
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                identityArraySetLJIL.remove(arrayList2.get(i5));
            }
            List<? extends C0FRD> list = this.LJIIIZ;
            ArrayList arrayListPlus = arrayList2;
            if (list != null) {
                arrayListPlus = CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) arrayList2);
            }
            this.LJIIIZ = arrayListPlus;
        }
        return C0FRG.LIZ;
    }

    public C0FR5(int i, SnapshotIdSet snapshotIdSet, Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        super(i, snapshotIdSet);
        this.LJFF = function1;
        this.LJI = function12;
        this.LJIIJ = SnapshotIdSet.e;
        this.LJIIJJI = LJIILJJIL;
        this.LJIIL = 1;
    }
}
