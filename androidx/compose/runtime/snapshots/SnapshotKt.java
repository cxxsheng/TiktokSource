package androidx.compose.runtime.snapshots;

import X.C020A;
import X.C0FOF;
import X.C0FR2;
import X.C0FR4;
import X.C0FR5;
import X.C0FR7;
import X.C0FRA;
import X.C0FRB;
import X.C0FRD;
import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import androidx.compose.runtime.snapshots.SnapshotKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SnapshotKt {
    public static final Function1<SnapshotIdSet, Unit> LIZ = AFLambdaS360S0000000_8.get$arr$(57);
    public static final C0FOF<C0FR4> LIZIZ = new C0FOF<>();
    public static final Object LIZJ = new Object();
    public static SnapshotIdSet LIZLLL;
    public static int LJ;
    public static final C0FRB LJFF;
    public static final C0FRA<C0FRD> LJI;
    public static List<? extends Function2<? super Set<? extends Object>, ? super C0FR4, Unit>> LJII;
    public static List<? extends Function1<Object, Unit>> LJIIIIZZ;
    public static final AtomicReference<GlobalSnapshot> LJIIIZ;
    public static final C0FR4 LJIIJ;
    public static final AtomicInt LJIIJJI;

    public static final void LIZIZ() {
        LIZ(AFLambdaS360S0000000_8.get$arr$(56));
    }

    public static final void LJIILL() {
        "Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString();
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final C0FR4 LJFF() {
        C0FR4 c0fr4LIZ = LIZIZ.LIZ();
        if (c0fr4LIZ == null) {
            return LJIIIZ.get();
        }
        return c0fr4LIZ;
    }

    static {
        SnapshotIdSet snapshotIdSet = SnapshotIdSet.e;
        LIZLLL = snapshotIdSet;
        LJ = 1;
        LJFF = new C0FRB();
        LJI = new C0FRA<>();
        LJII = CollectionsKt__CollectionsKt.emptyList();
        LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
        int i = LJ;
        LJ = i + 1;
        GlobalSnapshot globalSnapshot = new GlobalSnapshot(i, snapshotIdSet);
        LIZLLL = LIZLLL.LJIIIIZZ(globalSnapshot.LIZIZ);
        AtomicReference<GlobalSnapshot> atomicReference = new AtomicReference<>(globalSnapshot);
        LJIIIZ = atomicReference;
        LJIIJ = atomicReference.get();
        LJIIJJI = new AtomicInt(0);
    }

    public static final void LIZJ() {
        C0FRD c0frd;
        C0FRA<C0FRD> c0fra = LJI;
        int i = c0fra.LIZ;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            C020A<C0FRD> c020a = c0fra.LIZJ[i3];
            if (c020a != null && (c0frd = c020a.get()) != null && !(!LJIILIIL(c0frd))) {
                if (i2 != i3) {
                    c0fra.LIZJ[i2] = c020a;
                    int[] iArr = c0fra.LIZIZ;
                    iArr[i2] = iArr[i3];
                }
                i2++;
            }
        }
        for (int i4 = i2; i4 < i; i4++) {
            c0fra.LIZJ[i4] = null;
            c0fra.LIZIZ[i4] = 0;
        }
        if (i2 != i) {
            c0fra.LIZ = i2;
        }
    }

    public static final <T extends C0FR2> T LJ(T t2) {
        C0FR4 c0fr4LJFF = LJFF();
        T t3 = (T) LJIILLIIL(t2, c0fr4LJFF.LIZLLL(), c0fr4LJFF.LJ());
        if (t3 == null) {
            synchronized (LIZJ) {
                C0FR4 c0fr4LJFF2 = LJFF();
                t3 = (T) LJIILLIIL(t2, c0fr4LJFF2.LIZLLL(), c0fr4LJFF2.LJ());
            }
            if (t3 == null) {
                LJIILL();
                throw null;
            }
        }
        return t3;
    }

    public static final <T> T LIZ(Function1<? super SnapshotIdSet, ? extends T> function1) {
        GlobalSnapshot globalSnapshot;
        IdentityArraySet<C0FRD> identityArraySet;
        T t2;
        Intrinsics.checkNotNull(LJIIJ, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (LIZJ) {
            globalSnapshot = LJIIIZ.get();
            identityArraySet = globalSnapshot.LJIIIIZZ;
            if (identityArraySet != null) {
                LJIIJJI.add(1);
            }
            t2 = (T) LJIJI(globalSnapshot, function1);
        }
        if (identityArraySet != null) {
            try {
                List<? extends Function2<? super Set<? extends Object>, ? super C0FR4, Unit>> list = LJII;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).invoke(identityArraySet, globalSnapshot);
                }
            } finally {
                LJIIJJI.add(-1);
            }
        }
        synchronized (LIZJ) {
            LIZJ();
            if (identityArraySet != null) {
                Object[] objArr = identityArraySet.b;
                int i2 = identityArraySet.a;
                for (int i3 = 0; i3 < i2; i3++) {
                    Object obj = objArr[i3];
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                    LJIILJJIL((C0FRD) obj);
                }
            }
        }
        return t2;
    }

    public static final boolean LJIILIIL(C0FRD c0frd) {
        C0FR2 c0fr2;
        C0FRB c0frb = LJFF;
        int i = LJ;
        if (c0frb.LIZ > 0) {
            i = c0frb.LIZIZ[0];
        }
        C0FR2 c0fr22 = null;
        C0FR2 c0fr2LJIILLIIL = null;
        int i2 = 0;
        for (C0FR2 c0fr2LJIILLIIL2 = c0frd.LJIILLIIL(); c0fr2LJIILLIIL2 != null; c0fr2LJIILLIIL2 = c0fr2LJIILLIIL2.LIZIZ) {
            int i3 = c0fr2LJIILLIIL2.LIZ;
            if (i3 != 0) {
                if (i3 < i) {
                    if (c0fr22 == null) {
                        i2++;
                        c0fr22 = c0fr2LJIILLIIL2;
                    } else {
                        if (i3 < c0fr22.LIZ) {
                            c0fr2 = c0fr22;
                            c0fr22 = c0fr2LJIILLIIL2;
                        } else {
                            c0fr2 = c0fr2LJIILLIIL2;
                        }
                        if (c0fr2LJIILLIIL == null) {
                            c0fr2LJIILLIIL = c0frd.LJIILLIIL();
                            C0FR2 c0fr23 = c0fr2LJIILLIIL;
                            while (true) {
                                if (c0fr2LJIILLIIL != null) {
                                    int i4 = c0fr2LJIILLIIL.LIZ;
                                    if (i4 >= i) {
                                        break;
                                    }
                                    if (c0fr23.LIZ < i4) {
                                        c0fr23 = c0fr2LJIILLIIL;
                                    }
                                    c0fr2LJIILLIIL = c0fr2LJIILLIIL.LIZIZ;
                                } else {
                                    c0fr2LJIILLIIL = c0fr23;
                                    break;
                                }
                            }
                        }
                        c0fr22.LIZ = 0;
                        c0fr22.LIZ(c0fr2LJIILLIIL);
                        c0fr22 = c0fr2;
                    }
                } else {
                    i2++;
                }
            }
        }
        if (i2 <= 1) {
            return false;
        }
        return true;
    }

    public static final void LJIJ(int i) {
        int i2;
        C0FRB c0frb = LJFF;
        int i3 = c0frb.LIZLLL[i];
        c0frb.LIZIZ(i3, c0frb.LIZ - 1);
        c0frb.LIZ--;
        int[] iArr = c0frb.LIZIZ;
        int i4 = iArr[i3];
        int i5 = i3;
        while (i5 > 0) {
            int i6 = ((i5 + 1) >> 1) - 1;
            if (iArr[i6] <= i4) {
                break;
            }
            c0frb.LIZIZ(i6, i5);
            i5 = i6;
        }
        int[] iArr2 = c0frb.LIZIZ;
        int i7 = c0frb.LIZ >> 1;
        while (i3 < i7) {
            int i8 = (i3 + 1) << 1;
            int i9 = i8 - 1;
            if (i8 < c0frb.LIZ && (i2 = iArr2[i8]) < iArr2[i9]) {
                if (i2 >= iArr2[i3]) {
                    break;
                }
                c0frb.LIZIZ(i8, i3);
                i3 = i8;
            } else {
                if (iArr2[i9] >= iArr2[i3]) {
                    break;
                }
                c0frb.LIZIZ(i9, i3);
                i3 = i9;
            }
        }
        c0frb.LIZLLL[i] = c0frb.LJ;
        c0frb.LJ = i;
    }

    public static final void LJIJJ(C0FR4 c0fr4) {
        Object objValueOf;
        int i;
        C0FR5 c0fr5;
        if (!LIZLLL.LJ(c0fr4.LIZLLL())) {
            StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
            sb.append(c0fr4.LIZLLL());
            sb.append(", disposed=");
            sb.append(c0fr4.LIZJ);
            sb.append(", applied=");
            if ((c0fr4 instanceof C0FR5) && (c0fr5 = (C0FR5) c0fr4) != null) {
                objValueOf = Boolean.valueOf(c0fr5.LJIILIIL);
            } else {
                objValueOf = "read-only";
            }
            sb.append(objValueOf);
            sb.append(", lowestPin=");
            synchronized (LIZJ) {
                C0FRB c0frb = LJFF;
                if (c0frb.LIZ > 0) {
                    i = c0frb.LIZIZ[0];
                } else {
                    i = -1;
                }
            }
            sb.append(i);
            String string = sb.toString();
            string.toString();
            throw new IllegalStateException(string);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (r6 < 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007b, code lost:
    
        r6 = -(r6 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:?, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILJJIL(final X.C0FRD r19) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotKt.LJIILJJIL(X.0FRD):void");
    }

    public static final Function1<Object, Unit> LJII(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        if (function1 != null) {
            if (function12 != null && !Intrinsics.areEqual(function1, function12)) {
                return new ALambdaS481S0200000_8(function1, function12, (Function1<Object, Unit>) 29);
            }
            return function1;
        }
        return function12;
    }

    public static final void LJIIJ(C0FR4 c0fr4, C0FRD c0frd) {
        c0fr4.LJIJ(c0fr4.LJII() + 1);
        Function1<Object, Unit> function1LJIIIIZZ = c0fr4.LJIIIIZZ();
        if (function1LJIIIIZZ != null) {
            function1LJIIIIZZ.invoke(c0frd);
        }
    }

    public static final <T> T LJIJI(C0FR4 c0fr4, Function1<? super SnapshotIdSet, ? extends T> function1) {
        T tInvoke = function1.invoke(LIZLLL.LIZLLL(c0fr4.LIZLLL()));
        synchronized (LIZJ) {
            int i = LJ;
            LJ = i + 1;
            LIZLLL = LIZLLL.LIZLLL(c0fr4.LIZLLL());
            LJIIIZ.set(new GlobalSnapshot(i, LIZLLL));
            c0fr4.LIZJ();
            LIZLLL = LIZLLL.LJIIIIZZ(i);
        }
        return tInvoke;
    }

    public static final <T extends C0FR2> T LJIIIIZZ(T t2, C0FRD c0frd) {
        C0FR2 c0fr2LJIILLIIL = c0frd.LJIILLIIL();
        C0FRB c0frb = LJFF;
        int i = LJ;
        if (c0frb.LIZ > 0) {
            i = c0frb.LIZIZ[0];
        }
        int i2 = i - 1;
        SnapshotIdSet snapshotIdSet = SnapshotIdSet.e;
        T t3 = null;
        C0FR2 c0fr2 = null;
        while (true) {
            if (c0fr2LJIILLIIL == null) {
                break;
            }
            int i3 = c0fr2LJIILLIIL.LIZ;
            if (i3 == 0) {
                break;
            }
            if (i3 <= i2 && !snapshotIdSet.LJ(i3)) {
                if (c0fr2 == null) {
                    c0fr2 = c0fr2LJIILLIIL;
                } else if (c0fr2LJIILLIIL.LIZ >= c0fr2.LIZ) {
                    t3 = (T) c0fr2;
                }
            }
            c0fr2LJIILLIIL = c0fr2LJIILLIIL.LIZIZ;
        }
        t3 = (T) c0fr2LJIILLIIL;
        if (t3 != null) {
            t3.LIZ = UserPublishActiveness.INVALID_VALUE;
            return t3;
        }
        T t4 = (T) t2.LIZIZ();
        t4.LIZ = UserPublishActiveness.INVALID_VALUE;
        t4.LIZIZ = c0frd.LJIILLIIL();
        Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked$lambda$15");
        c0frd.LJI(t4);
        Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return t4;
    }

    public static final <T extends C0FR2> T LJIIZILJ(T t2, C0FRD c0frd) {
        C0FR4 c0fr4LJFF = LJFF();
        Function1<Object, Unit> function1LJFF = c0fr4LJFF.LJFF();
        if (function1LJFF != null) {
            function1LJFF.invoke(c0frd);
        }
        T t3 = (T) LJIILLIIL(t2, c0fr4LJFF.LIZLLL(), c0fr4LJFF.LJ());
        if (t3 == null) {
            synchronized (LIZJ) {
                C0FR4 c0fr4LJFF2 = LJFF();
                C0FR2 c0fr2LJIILLIIL = c0frd.LJIILLIIL();
                Intrinsics.checkNotNull(c0fr2LJIILLIIL, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
                t3 = (T) LJIILLIIL(c0fr2LJIILLIIL, c0fr4LJFF2.LIZLLL(), c0fr4LJFF2.LJ());
                if (t3 == null) {
                    LJIILL();
                    throw null;
                }
            }
        }
        return t3;
    }

    public static final C0FR4 LIZLLL(final C0FR4 c0fr4, final Function1<Object, Unit> function1, final boolean z) {
        C0FR5 c0fr5;
        boolean z2 = c0fr4 instanceof C0FR5;
        if (!z2 && c0fr4 != null) {
            return new C0FR4(c0fr4, function1, z) { // from class: X.0FR8
                public final C0FR4 LJFF;
                public final boolean LJI;
                public final boolean LJII;
                public final Function1<Object, Unit> LJIIIIZZ;

                @Override // X.C0FR4
                public final Function1<Object, Unit> LJIIIIZZ() {
                    return null;
                }

                @Override // X.C0FR4
                public final Function1<Object, Unit> LJFF() {
                    return this.LJIIIIZZ;
                }

                @Override // X.C0FR4
                public final void LJIIJ() {
                    C0FRI.LIZ();
                    throw null;
                }

                @Override // X.C0FR4
                public final void LJIIJJI() {
                    C0FRI.LIZ();
                    throw null;
                }

                @Override // X.C0FR4
                public final void LJIIL() {
                    LJIJJ().LJIIL();
                }

                @Override // X.C0FR4
                public final void LIZJ() {
                    C0FR4 c0fr42;
                    this.LIZJ = true;
                    if (this.LJII && (c0fr42 = this.LJFF) != null) {
                        c0fr42.LIZJ();
                    }
                }

                @Override // X.C0FR4
                public final int LIZLLL() {
                    return LJIJJ().LIZLLL();
                }

                @Override // X.C0FR4
                public final SnapshotIdSet LJ() {
                    return LJIJJ().LJ();
                }

                @Override // X.C0FR4
                public final boolean LJI() {
                    return LJIJJ().LJI();
                }

                public final C0FR4 LJIJJ() {
                    C0FR4 c0fr42 = this.LJFF;
                    if (c0fr42 == null) {
                        return SnapshotKt.LJIIIZ.get();
                    }
                    return c0fr42;
                }

                @Override // X.C0FR4
                public final void LJIILIIL(C0FRD c0frd) {
                    LJIJJ().LJIILIIL(c0frd);
                }

                @Override // X.C0FR4
                public final C0FR4 LJIJI(Function1<Object, Unit> function12) {
                    Function1<Object, Unit> function1LJI = SnapshotKt.LJI(function12, this.LJIIIIZZ, true);
                    if (!this.LJI) {
                        return SnapshotKt.LIZLLL(LJIJJ().LJIJI(null), function1LJI, true);
                    }
                    return LJIJJ().LJIJI(function1LJI);
                }

                {
                    Function1<Object, Unit> function1LJFF;
                    super(0, SnapshotIdSet.e);
                    this.LJFF = c0fr4;
                    this.LJI = false;
                    this.LJII = z;
                    this.LJIIIIZZ = SnapshotKt.LJI(function1, (c0fr4 == null || (function1LJFF = c0fr4.LJFF()) == null) ? SnapshotKt.LJIIIZ.get().LJFF : function1LJFF, false);
                }
            };
        }
        if (z2) {
            c0fr5 = (C0FR5) c0fr4;
        } else {
            c0fr5 = null;
        }
        return new C0FR7(c0fr5, function1, null, false, z);
    }

    public static final Function1<Object, Unit> LJI(Function1<Object, Unit> function1, Function1<Object, Unit> function12, boolean z) {
        if (!z) {
            function12 = null;
        }
        if (function1 != null) {
            if (function12 != null && !Intrinsics.areEqual(function1, function12)) {
                return new ALambdaS481S0200000_8(function1, function12, (Function1<Object, Unit>) 28);
            }
            return function1;
        }
        return function12;
    }

    public static final <T extends C0FR2> T LJIIIZ(T t2, C0FRD c0frd, C0FR4 c0fr4) {
        T t3;
        synchronized (LIZJ) {
            t3 = (T) LJIIIIZZ(t2, c0frd);
            t3.LIZ(t2);
            t3.LIZ = c0fr4.LIZLLL();
        }
        return t3;
    }

    public static final <T extends C0FR2> T LJIILLIIL(T t2, int i, SnapshotIdSet snapshotIdSet) {
        T t3 = null;
        while (t2 != null) {
            int i2 = t2.LIZ;
            if (i2 != 0 && i2 <= i && !snapshotIdSet.LJ(i2) && (t3 == null || t3.LIZ < t2.LIZ)) {
                t3 = t2;
            }
            t2 = (T) t2.LIZIZ;
        }
        if (t3 == null) {
            return null;
        }
        return t3;
    }

    public static final <T extends C0FR2> T LJIJJLI(T t2, C0FRD c0frd, C0FR4 c0fr4) {
        if (c0fr4.LJI()) {
            c0fr4.LJIILIIL(c0frd);
        }
        T t3 = (T) LJIILLIIL(t2, c0fr4.LIZLLL(), c0fr4.LJ());
        if (t3 != null) {
            if (t3.LIZ == c0fr4.LIZLLL()) {
                return t3;
            }
            T t4 = (T) LJIIIZ(t3, c0frd, c0fr4);
            c0fr4.LJIILIIL(c0frd);
            return t4;
        }
        LJIILL();
        throw null;
    }

    public static final Map<C0FR2, C0FR2> LJIIJJI(C0FR5 c0fr5, C0FR5 c0fr52, SnapshotIdSet snapshotIdSet) {
        C0FR2 c0fr2LJIILLIIL;
        IdentityArraySet<C0FRD> identityArraySetLJIL = c0fr52.LJIL();
        int iLIZLLL = c0fr5.LIZLLL();
        if (identityArraySetLJIL == null) {
            return null;
        }
        SnapshotIdSet snapshotIdSetLJI = c0fr52.LJ().LJIIIIZZ(c0fr52.LIZLLL()).LJI(c0fr52.LJIIJ);
        Object[] objArr = identityArraySetLJIL.b;
        int i = identityArraySetLJIL.a;
        HashMap map = null;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            C0FRD c0frd = (C0FRD) obj;
            C0FR2 c0fr2LJIILLIIL2 = c0frd.LJIILLIIL();
            C0FR2 c0fr2LJIILLIIL3 = LJIILLIIL(c0fr2LJIILLIIL2, iLIZLLL, snapshotIdSet);
            if (c0fr2LJIILLIIL3 != null && (c0fr2LJIILLIIL = LJIILLIIL(c0fr2LJIILLIIL2, iLIZLLL, snapshotIdSetLJI)) != null && !Intrinsics.areEqual(c0fr2LJIILLIIL3, c0fr2LJIILLIIL)) {
                C0FR2 c0fr2LJIILLIIL4 = LJIILLIIL(c0fr2LJIILLIIL2, c0fr52.LIZLLL(), c0fr52.LJ());
                if (c0fr2LJIILLIIL4 != null) {
                    C0FR2 c0fr2LJIILJJIL = c0frd.LJIILJJIL(c0fr2LJIILLIIL, c0fr2LJIILLIIL3, c0fr2LJIILLIIL4);
                    if (c0fr2LJIILJJIL == null) {
                        return null;
                    }
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(c0fr2LJIILLIIL3, c0fr2LJIILJJIL);
                } else {
                    LJIILL();
                    throw null;
                }
            }
        }
        return map;
    }

    public static final <T extends C0FR2> T LJIIL(T t2, C0FRD c0frd, C0FR4 c0fr4, T t3) {
        T t4;
        if (c0fr4.LJI()) {
            c0fr4.LJIILIIL(c0frd);
        }
        int iLIZLLL = c0fr4.LIZLLL();
        if (t3.LIZ == iLIZLLL) {
            return t3;
        }
        synchronized (LIZJ) {
            t4 = (T) LJIIIIZZ(t2, c0frd);
        }
        t4.LIZ = iLIZLLL;
        c0fr4.LJIILIIL(c0frd);
        return t4;
    }
}
