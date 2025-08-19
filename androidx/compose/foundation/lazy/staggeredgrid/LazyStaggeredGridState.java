package androidx.compose.foundation.lazy.staggeredgrid;

import X.AnonymousClass0974;
import X.C0F0R;
import X.C0F0S;
import X.C0F0T;
import X.C0F0U;
import X.C0F0V;
import X.C0F0X;
import X.C0F16;
import X.C0F17;
import X.C0F1A;
import X.C0F1B;
import X.C0F2F;
import X.C0F2I;
import X.C0F2L;
import X.C0F2W;
import X.C0F41;
import X.C0FAH;
import X.C0FAS;
import X.C0FQP;
import X.C0FR4;
import X.C371090Ea0;
import X.C385960Exz;
import X.C387230F0c;
import X.C387380F0r;
import X.C387560F1j;
import X.C387680F1v;
import X.C388910F6o;
import X.InterfaceC371170Ea8;
import X.InterfaceC371550Eak;
import X.InterfaceC385580ExN;
import X.InterfaceC385590ExO;
import X.InterfaceC385850Exo;
import X.InterfaceC387260F0f;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.node.LayoutNode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS23S0001000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class LazyStaggeredGridState implements InterfaceC371170Ea8 {
    public static final C0FAH LJIL = C0F0R.LIZ(AFLambdaS360S0000000_8.get$arr$(48), AFLambdaS421S0000000_8.get$arr$(23));
    public final C0F1A LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;
    public final LazyStaggeredGridLaneInfo LIZJ;
    public final ParcelableSnapshotMutableState LIZLLL;
    public final ParcelableSnapshotMutableState LJ;
    public InterfaceC385850Exo LJFF;
    public final C387230F0c LJI;
    public final AwaitFirstLayoutModifier LJII;
    public final C0F2I LJIIIIZZ;
    public final boolean LJIIIZ;
    public final C0F0S LJIIJ;
    public final DefaultScrollableState LJIIJJI;
    public float LJIIL;
    public boolean LJIILIIL;
    public C0F2W LJIILJJIL;
    public C387680F1v LJIILL;
    public int LJIILLIIL;
    public final Map<Integer, C0F0V> LJIIZILJ;
    public final C371090Ea0 LJIJ;
    public final C0FAS LJIJI;
    public final C0F17 LJIJJ;
    public final AnonymousClass0974<Unit> LJIJJLI;

    @Override // X.InterfaceC371170Ea8
    public final boolean LIZIZ() {
        return this.LJIIJJI.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC371170Ea8
    public final boolean LIZ() {
        return ((Boolean) this.LIZLLL.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC371170Ea8
    public final boolean LIZJ() {
        return ((Boolean) this.LJ.getValue()).booleanValue();
    }

    public final InterfaceC385580ExN LJI() {
        return (InterfaceC385580ExN) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC371170Ea8
    public final float LIZLLL(float f) {
        return this.LJIIJJI.LIZLLL(f);
    }

    public LazyStaggeredGridState(int i, int i2) {
        this(new int[]{i}, new int[]{i2});
    }

    public final int[] LJIIIZ(C0F2L c0f2l, int[] iArr) {
        C0F1A c0f1a = this.LIZ;
        Object obj = c0f1a.LJI;
        int iIntValue = 0;
        Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 0);
        if (orNull != null) {
            iIntValue = orNull.intValue();
        }
        int iLIZ = C0F2F.LIZ(c0f2l, iIntValue, obj);
        if (!ArraysKt___ArraysKt.contains(iArr, iLIZ)) {
            c0f1a.LJII.LJI(iLIZ);
            int[] iArrInvoke = c0f1a.LIZ.invoke(Integer.valueOf(iLIZ), Integer.valueOf(iArr.length));
            c0f1a.LIZIZ.setValue(iArrInvoke);
            c0f1a.LIZJ.LJ(C0F1A.LIZJ(iArrInvoke));
            return iArrInvoke;
        }
        return iArr;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0F0c] */
    public LazyStaggeredGridState(int[] iArr, int[] iArr2) {
        this.LIZ = new C0F1A(iArr, iArr2, new LazyStaggeredGridState$scrollPosition$1(this));
        C0F1B c0f1b = C387560F1j.LIZ;
        C388910F6o.LJI();
        C0F0U c0f0u = C0F0U.LIZ;
        this.LIZIZ = C388910F6o.LJ(c0f1b, c0f0u);
        this.LIZJ = new LazyStaggeredGridLaneInfo();
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        this.LJI = new InterfaceC387260F0f() { // from class: X.0F0c
            @Override // X.InterfaceC387190Ezy
            public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
                return C0F0A.LIZ(this, interfaceC387190Ezy);
            }

            @Override // X.InterfaceC387190Ezy
            public final /* synthetic */ boolean LJIJI(Function1 function1) {
                return C387070Ezm.LIZ(this, function1);
            }

            @Override // X.InterfaceC387260F0f
            public final void LJIIZILJ(LayoutNode layoutNode) {
                this.LIZIZ.LJFF = layoutNode;
            }

            @Override // X.InterfaceC387190Ezy
            public final Object LJFF(Object obj, Function2 function2) {
                return function2.invoke(obj, this);
            }
        };
        this.LJII = new AwaitFirstLayoutModifier();
        this.LJIIIIZZ = new C0F2I();
        this.LJIIIZ = true;
        this.LJIIJ = new C0F0S();
        this.LJIIJJI = new DefaultScrollableState(new ALambdaS892S0100000_8(this, 35));
        this.LJIILLIIL = -1;
        this.LJIIZILJ = new LinkedHashMap();
        this.LJIJ = new C371090Ea0();
        this.LJIJI = new C0FAS();
        this.LJIJJ = new C0F17();
        Unit unit = Unit.INSTANCE;
        C388910F6o.LJI();
        this.LJIJJLI = C388910F6o.LJ(unit, c0f0u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(C0F1B c0f1b, boolean z) {
        Object obj;
        C0F16 c0f16;
        this.LJIIL -= c0f1b.LIZJ;
        this.LIZIZ.setValue(c0f1b);
        boolean z2 = false;
        if (z) {
            C0F1A c0f1a = this.LIZ;
            int[] iArr = c0f1b.LIZIZ;
            c0f1a.LIZLLL.setValue(iArr);
            c0f1a.LJ.LJ(C0F1A.LIZLLL((int[]) c0f1a.LIZIZ.getValue(), iArr));
        } else {
            C0F1A c0f1a2 = this.LIZ;
            c0f1a2.getClass();
            int iLIZJ = C0F1A.LIZJ(c0f1b.LIZ);
            List<C0F16> list = c0f1b.LJII;
            int size = list.size();
            int i = 0;
            while (true) {
                obj = null;
                if (i < size) {
                    c0f16 = list.get(i);
                    if (c0f16.LIZ == iLIZJ) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    c0f16 = null;
                    break;
                }
            }
            C0F16 c0f162 = c0f16;
            if (c0f162 != null) {
                obj = c0f162.LIZIZ;
            }
            c0f1a2.LJI = obj;
            c0f1a2.LJII.LJI(iLIZJ);
            if (c0f1a2.LJFF || c0f1b.LJI > 0) {
                c0f1a2.LJFF = true;
                C0FR4 c0fr4LIZ = C0FQP.LIZ();
                try {
                    C0FR4 c0fr4LJIIIZ = c0fr4LIZ.LJIIIZ();
                    try {
                        int[] iArr2 = c0f1b.LIZ;
                        int[] iArr3 = c0f1b.LIZIZ;
                        c0f1a2.LIZIZ.setValue(iArr2);
                        c0f1a2.LIZJ.LJ(C0F1A.LIZJ(iArr2));
                        c0f1a2.LIZLLL.setValue(iArr3);
                        c0f1a2.LJ.LJ(C0F1A.LIZLLL(iArr2, iArr3));
                    } finally {
                        C0FR4.LJIILL(c0fr4LJIIIZ);
                    }
                } finally {
                    c0fr4LIZ.LIZJ();
                }
            }
            List<C0F16> list2 = c0f1b.LJII;
            if (this.LJIILLIIL != -1 && (!list2.isEmpty())) {
                int index = ((InterfaceC385590ExO) CollectionsKt___CollectionsKt.first((List) list2)).getIndex();
                int index2 = ((InterfaceC385590ExO) CollectionsKt___CollectionsKt.last((List) list2)).getIndex();
                int i2 = this.LJIILLIIL;
                if (index > i2 || i2 > index2) {
                    this.LJIILLIIL = -1;
                    Iterator it = ((LinkedHashMap) this.LJIIZILJ).values().iterator();
                    while (it.hasNext()) {
                        ((C0F0V) it.next()).cancel();
                    }
                    ((LinkedHashMap) this.LJIIZILJ).clear();
                }
            }
        }
        if (c0f1b.LIZ[0] != 0 || c0f1b.LIZIZ[0] > 0) {
            z2 = true;
        }
        this.LJ.setValue(Boolean.valueOf(z2));
        this.LIZLLL.setValue(Boolean.valueOf(c0f1b.LJ));
    }

    public final void LJII(float f, InterfaceC385580ExN interfaceC385580ExN) {
        boolean z;
        int index;
        int[] iArr;
        int i;
        int length;
        int i2;
        long jLIZLLL;
        C0F0V c0f0vLIZ;
        int[] iArr2;
        if (this.LJIIIZ && (!interfaceC385580ExN.LIZ().isEmpty())) {
            if (f < 0.0f) {
                z = true;
                index = ((InterfaceC385590ExO) CollectionsKt___CollectionsKt.last((List) interfaceC385580ExN.LIZ())).getIndex();
            } else {
                z = false;
                index = ((InterfaceC385590ExO) CollectionsKt___CollectionsKt.first((List) interfaceC385580ExN.LIZ())).getIndex();
            }
            if (index == this.LJIILLIIL) {
                return;
            }
            this.LJIILLIIL = index;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            C0F2W c0f2w = this.LJIILJJIL;
            if (c0f2w != null && (iArr = c0f2w.LIZIZ) != null) {
                int length2 = iArr.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    if (z) {
                        LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo = this.LIZJ;
                        index++;
                        int length3 = lazyStaggeredGridLaneInfo.LIZ + lazyStaggeredGridLaneInfo.LIZIZ.length;
                        while (true) {
                            if (index < length3) {
                                if (lazyStaggeredGridLaneInfo.LIZ(index, i3)) {
                                    break;
                                } else {
                                    index++;
                                }
                            } else {
                                index = lazyStaggeredGridLaneInfo.LIZ + lazyStaggeredGridLaneInfo.LIZIZ.length;
                                break;
                            }
                        }
                    } else {
                        index = this.LIZJ.LIZLLL(index, i3);
                    }
                    if (index < 0 || index >= interfaceC385580ExN.LIZIZ() || linkedHashSet.contains(Integer.valueOf(index))) {
                        break;
                    }
                    linkedHashSet.add(Integer.valueOf(index));
                    if (!this.LJIIZILJ.containsKey(Integer.valueOf(index))) {
                        C387680F1v c387680F1v = this.LJIILL;
                        if (c387680F1v != null && c387680F1v.LIZ(index)) {
                            i = 0;
                            C0F2W c0f2w2 = this.LJIILJJIL;
                            if (c0f2w2 != null && (iArr2 = c0f2w2.LIZIZ) != null) {
                                length = iArr2.length;
                            } else {
                                length = 0;
                            }
                        } else {
                            i = i3;
                            length = 1;
                        }
                        C0F2W c0f2w3 = this.LJIILJJIL;
                        if (c0f2w3 == null) {
                            i2 = 0;
                        } else if (length == 1) {
                            i2 = c0f2w3.LIZIZ[i];
                        } else {
                            int[] iArr3 = c0f2w3.LIZ;
                            int i4 = iArr3[i];
                            int i5 = (i + length) - 1;
                            i2 = (iArr3[i5] + c0f2w3.LIZIZ[i5]) - i4;
                        }
                        if (this.LJIILIIL) {
                            jLIZLLL = C0F41.LJ(i2);
                        } else {
                            jLIZLLL = C0F41.LIZLLL(i2);
                        }
                        Integer numValueOf = Integer.valueOf(index);
                        Map<Integer, C0F0V> map = this.LJIIZILJ;
                        C0F0T c0f0t = this.LJIIJ.LIZ;
                        if (c0f0t == null || (c0f0vLIZ = c0f0t.LIZ(index, jLIZLLL)) == null) {
                            c0f0vLIZ = C0F0X.LIZ;
                        }
                        map.put(numValueOf, c0f0vLIZ);
                    }
                }
            }
            Iterator it = ((LinkedHashMap) this.LJIIZILJ).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!linkedHashSet.contains(entry.getKey())) {
                    ((C0F0V) entry.getValue()).cancel();
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    @Override // X.InterfaceC371170Ea8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function2<? super X.InterfaceC371550Eak, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
            if (r0 == 0) goto L5f
            r5 = r9
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r5 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5f
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L38
            if (r0 == r1) goto L28
            if (r0 != r2) goto L65
            kotlin.ResultKt.throwOnFailure(r4)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r8 = r5.L$2
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r7 = r5.L$1
            androidx.compose.foundation.MutatePriority r7 = (androidx.compose.foundation.MutatePriority) r7
            java.lang.Object r0 = r5.L$0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4d
        L38:
            kotlin.ResultKt.throwOnFailure(r4)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r0 = r6.LJII
            r5.L$0 = r6
            r5.L$1 = r7
            r5.L$2 = r8
            r5.label = r1
            java.lang.Object r0 = r0.LJIILJJIL(r5)
            if (r0 != r3) goto L4c
            return r3
        L4c:
            r0 = r6
        L4d:
            androidx.compose.foundation.gestures.DefaultScrollableState r1 = r0.LJIIJJI
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.L$2 = r0
            r5.label = r2
            java.lang.Object r0 = r1.LJ(r7, r8, r5)
            if (r0 != r3) goto L25
            return r3
        L5f:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r5 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
            r5.<init>(r6, r9)
            goto L12
        L65:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.LJ(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(InterfaceC371550Eak interfaceC371550Eak, int i, int i2) {
        int iLIZJ;
        InterfaceC385580ExN interfaceC385580ExNLJI = LJI();
        if (!interfaceC385580ExNLJI.LIZ().isEmpty()) {
            int index = ((InterfaceC385590ExO) CollectionsKt___CollectionsKt.first((List) interfaceC385580ExNLJI.LIZ())).getIndex();
            if (i <= ((InterfaceC385590ExO) CollectionsKt___CollectionsKt.last((List) interfaceC385580ExNLJI.LIZ())).getIndex() && index <= i) {
                InterfaceC385590ExO interfaceC385590ExO = (InterfaceC385590ExO) CollectionsKt___CollectionsKt.getOrNull(interfaceC385580ExNLJI.LIZ(), CollectionsKt__CollectionsKt.binarySearch$default(interfaceC385580ExNLJI.LIZ(), 0, 0, new ALambdaS23S0001000_8(i, 1), 3, (Object) null));
                if (interfaceC385590ExO != null) {
                    boolean z = this.LJIILIIL;
                    long jLIZ = interfaceC385590ExO.LIZ();
                    if (z) {
                        iLIZJ = C387380F0r.LIZJ(jLIZ);
                    } else {
                        iLIZJ = (int) (jLIZ >> 32);
                    }
                    interfaceC371550Eak.LIZ(iLIZJ + i2);
                    return;
                }
            }
        }
        C0F1A c0f1a = this.LIZ;
        int[] iArrInvoke = c0f1a.LIZ.invoke(Integer.valueOf(i), Integer.valueOf(((int[]) c0f1a.LIZIZ.getValue()).length));
        int length = iArrInvoke.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = i2;
        }
        c0f1a.LIZIZ.setValue(iArrInvoke);
        c0f1a.LIZJ.LJ(C0F1A.LIZJ(iArrInvoke));
        c0f1a.LIZLLL.setValue(iArr);
        c0f1a.LJ.LJ(C0F1A.LIZLLL(iArrInvoke, iArr));
        c0f1a.LJII.LJI(i);
        c0f1a.LJI = null;
        InterfaceC385850Exo interfaceC385850Exo = this.LJFF;
        if (interfaceC385850Exo == null) {
            return;
        }
        interfaceC385850Exo.LJFF();
    }
}
