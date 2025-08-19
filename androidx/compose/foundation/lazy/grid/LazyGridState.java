package androidx.compose.foundation.lazy.grid;

import X.AnonymousClass0974;
import X.C0F07;
import X.C0F0R;
import X.C0F0S;
import X.C0F0T;
import X.C0F0U;
import X.C0F0V;
import X.C0F0X;
import X.C0F12;
import X.C0F13;
import X.C0F15;
import X.C0F18;
import X.C0F1F;
import X.C0F2I;
import X.C0F2V;
import X.C0F43;
import X.C0FAH;
import X.C0FAS;
import X.C371090Ea0;
import X.C385960Exz;
import X.C387270F0g;
import X.C387280F0h;
import X.C388910F6o;
import X.C392820FLp;
import X.InterfaceC371120Ea3;
import X.InterfaceC371170Ea8;
import X.InterfaceC385850Exo;
import X.InterfaceC387260F0f;
import X.InterfaceC387760F2d;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.node.LayoutNode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class LazyGridState implements InterfaceC371170Ea8 {
    public static final C0FAH LJJ = C0F0R.LIZ(AFLambdaS360S0000000_8.get$arr$(45), AFLambdaS421S0000000_8.get$arr$(21));
    public final C387270F0g LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;
    public final C371090Ea0 LIZJ;
    public float LIZLLL;
    public final ParcelableSnapshotMutableIntState LJ;
    public InterfaceC371120Ea3 LJFF;
    public boolean LJI;
    public final DefaultScrollableState LJII;
    public final boolean LJIIIIZZ;
    public int LJIIIZ;
    public final C392820FLp<C0F0V> LJIIJ;
    public boolean LJIIJJI;
    public InterfaceC385850Exo LJIIL;
    public final C387280F0h LJIILIIL;
    public final AwaitFirstLayoutModifier LJIILJJIL;
    public final ParcelableSnapshotMutableState LJIILL;
    public final C0F18 LJIILLIIL;
    public final C0F2I LJIIZILJ;
    public final C0FAS LJIJ;
    public final AnonymousClass0974<Unit> LJIJI;
    public final ParcelableSnapshotMutableState LJIJJ;
    public final ParcelableSnapshotMutableState LJIJJLI;
    public final C0F0S LJIL;

    public LazyGridState() {
        this(0, 0);
    }

    @Override // X.InterfaceC371170Ea8
    public final boolean LIZIZ() {
        return this.LJII.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC371170Ea8
    public final boolean LIZ() {
        return ((Boolean) this.LJIJJ.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC371170Ea8
    public final boolean LIZJ() {
        return ((Boolean) this.LJIJJLI.getValue()).booleanValue();
    }

    public final int LJI() {
        return this.LIZ.LIZ.LJFF();
    }

    public final C0F2V LJII() {
        return (C0F2V) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC371170Ea8
    public final float LIZLLL(float f) {
        return this.LJII.LIZLLL(f);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0F0h] */
    public LazyGridState(int i, int i2) {
        this.LIZ = new C387270F0g(i, i2);
        C0F12 c0f12 = C0F15.LIZ;
        C388910F6o.LJI();
        C0F0U c0f0u = C0F0U.LIZ;
        this.LIZIZ = C388910F6o.LJ(c0f12, c0f0u);
        this.LIZJ = new C371090Ea0();
        this.LJ = C0F07.LIZ(0);
        this.LJI = true;
        this.LJII = new DefaultScrollableState(new ALambdaS892S0100000_8(this, 24));
        this.LJIIIIZZ = true;
        this.LJIIIZ = -1;
        this.LJIIJ = new C392820FLp<>(new C0F0V[16]);
        this.LJIILIIL = new InterfaceC387260F0f() { // from class: X.0F0h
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
                this.LIZIZ.LJIIL = layoutNode;
            }

            @Override // X.InterfaceC387190Ezy
            public final Object LJFF(Object obj, Function2 function2) {
                return function2.invoke(obj, this);
            }
        };
        this.LJIILJJIL = new AwaitFirstLayoutModifier();
        AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(1);
        C388910F6o.LJIILIIL();
        this.LJIILL = C388910F6o.LJ(aFLambdaS356S0000000_4, C385960Exz.LIZ);
        this.LJIILLIIL = new C0F18();
        this.LJIIZILJ = new C0F2I();
        this.LJIJ = new C0FAS();
        Unit unit = Unit.INSTANCE;
        C388910F6o.LJI();
        this.LJIJI = C388910F6o.LJ(unit, c0f0u);
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LJIJJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIJJLI = C388910F6o.LJ(bool, C385960Exz.LIZ);
        this.LJIL = new C0F0S();
    }

    public final void LJIIIIZZ(float f, C0F2V c0f2v) {
        boolean z;
        int iLIZ;
        int i;
        int index;
        Object objLIZ;
        C392820FLp<C0F0V> c392820FLp;
        int i2;
        int iLIZ2;
        C0F0S c0f0s = this.LJIL;
        if (this.LJIIIIZZ && (!c0f2v.LIZ().isEmpty())) {
            if (f < 0.0f) {
                z = true;
                InterfaceC387760F2d interfaceC387760F2d = (InterfaceC387760F2d) CollectionsKt___CollectionsKt.last((List) c0f2v.LIZ());
                if (this.LJI) {
                    iLIZ2 = interfaceC387760F2d.getRow();
                } else {
                    iLIZ2 = interfaceC387760F2d.LIZ();
                }
                i = iLIZ2 + 1;
                index = ((InterfaceC387760F2d) CollectionsKt___CollectionsKt.last((List) c0f2v.LIZ())).getIndex() + 1;
            } else {
                z = false;
                InterfaceC387760F2d interfaceC387760F2d2 = (InterfaceC387760F2d) CollectionsKt___CollectionsKt.first((List) c0f2v.LIZ());
                if (this.LJI) {
                    iLIZ = interfaceC387760F2d2.getRow();
                } else {
                    iLIZ = interfaceC387760F2d2.LIZ();
                }
                i = iLIZ - 1;
                index = ((InterfaceC387760F2d) CollectionsKt___CollectionsKt.first((List) c0f2v.LIZ())).getIndex() - 1;
            }
            if (i != this.LJIIIZ && index >= 0 && index < c0f2v.LIZIZ()) {
                if (this.LJIIJJI != z && (i2 = (c392820FLp = this.LJIIJ).c) > 0) {
                    C0F0V[] c0f0vArr = c392820FLp.a;
                    int i3 = 0;
                    do {
                        c0f0vArr[i3].cancel();
                        i3++;
                    } while (i3 < i2);
                }
                this.LJIIJJI = z;
                this.LJIIIZ = i;
                this.LJIIJ.LJFF();
                List list = (List) ((Function1) this.LJIILL.getValue()).invoke(Integer.valueOf(i));
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    Pair pair = (Pair) list.get(i4);
                    C392820FLp<C0F0V> c392820FLp2 = this.LJIIJ;
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    long j = ((C0F43) pair.getSecond()).LIZ;
                    C0F0T c0f0t = c0f0s.LIZ;
                    if (c0f0t == null || (objLIZ = c0f0t.LIZ(iIntValue, j)) == null) {
                        objLIZ = C0F0X.LIZ;
                    }
                    c392820FLp2.LIZIZ(objLIZ);
                }
            }
        }
    }

    public final void LJFF(C0F12 c0f12, boolean z) {
        Object obj;
        int i;
        C0F13[] c0f13Arr;
        C0F13 c0f13;
        int iLIZ;
        int i2;
        int iLIZ2;
        C0F13[] c0f13Arr2;
        C0F13 c0f132;
        this.LIZLLL -= c0f12.LIZLLL;
        this.LIZIZ.setValue(c0f12);
        boolean z2 = false;
        if (z) {
            C387270F0g c387270F0g = this.LIZ;
            int i3 = c0f12.LIZIZ;
            c387270F0g.getClass();
            if (i3 >= 0.0f) {
                c387270F0g.LIZIZ.LJ(i3);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scrollOffset should be non-negative (");
                sb.append(i3);
                sb.append(')');
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        } else {
            C387270F0g c387270F0g2 = this.LIZ;
            c387270F0g2.getClass();
            C0F1F c0f1f = c0f12.LIZ;
            if (c0f1f != null && (c0f13Arr2 = c0f1f.LIZIZ) != null && (c0f132 = (C0F13) ArraysKt___ArraysKt.firstOrNull(c0f13Arr2)) != null) {
                obj = c0f132.LIZIZ;
            } else {
                obj = null;
            }
            c387270F0g2.LIZLLL = obj;
            if (c387270F0g2.LIZJ || c0f12.LJIIIIZZ > 0) {
                c387270F0g2.LIZJ = true;
                int i4 = c0f12.LIZIZ;
                if (i4 >= 0.0f) {
                    C0F1F c0f1f2 = c0f12.LIZ;
                    if (c0f1f2 != null && (c0f13Arr = c0f1f2.LIZIZ) != null && (c0f13 = (C0F13) ArraysKt___ArraysKt.firstOrNull(c0f13Arr)) != null) {
                        i = c0f13.LIZ;
                    } else {
                        i = 0;
                    }
                    c387270F0g2.LIZ(i, i4);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("scrollOffset should be non-negative (");
                    sb2.append(i4);
                    sb2.append(')');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    strRelease2.toString();
                    throw new IllegalStateException(strRelease2);
                }
            }
            if (this.LJIIIZ != -1 && (!c0f12.LJFF.isEmpty())) {
                if (this.LJIIJJI) {
                    InterfaceC387760F2d interfaceC387760F2d = (InterfaceC387760F2d) CollectionsKt___CollectionsKt.last((List) c0f12.LJFF);
                    if (this.LJI) {
                        iLIZ2 = interfaceC387760F2d.getRow();
                    } else {
                        iLIZ2 = interfaceC387760F2d.LIZ();
                    }
                    i2 = iLIZ2 + 1;
                } else {
                    InterfaceC387760F2d interfaceC387760F2d2 = (InterfaceC387760F2d) CollectionsKt___CollectionsKt.first((List) c0f12.LJFF);
                    if (this.LJI) {
                        iLIZ = interfaceC387760F2d2.getRow();
                    } else {
                        iLIZ = interfaceC387760F2d2.LIZ();
                    }
                    i2 = iLIZ - 1;
                }
                if (this.LJIIIZ != i2) {
                    this.LJIIIZ = -1;
                    C392820FLp<C0F0V> c392820FLp = this.LJIIJ;
                    int i5 = c392820FLp.c;
                    if (i5 > 0) {
                        C0F0V[] c0f0vArr = c392820FLp.a;
                        int i6 = 0;
                        do {
                            c0f0vArr[i6].cancel();
                            i6++;
                        } while (i6 < i5);
                    }
                    this.LJIIJ.LJFF();
                }
            }
        }
        C0F1F c0f1f3 = c0f12.LIZ;
        if ((c0f1f3 != null && c0f1f3.LIZ != 0) || c0f12.LIZIZ != 0) {
            z2 = true;
        }
        this.LJIJJLI.setValue(Boolean.valueOf(z2));
        this.LJIJJ.setValue(Boolean.valueOf(c0f12.LIZJ));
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
            boolean r0 = r9 instanceof androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            if (r0 == 0) goto L5f
            r5 = r9
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r5 = (androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1) r5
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
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = (androidx.compose.foundation.lazy.grid.LazyGridState) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4d
        L38:
            kotlin.ResultKt.throwOnFailure(r4)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r0 = r6.LJIILJJIL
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
            androidx.compose.foundation.gestures.DefaultScrollableState r1 = r0.LJII
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.L$2 = r0
            r5.label = r2
            java.lang.Object r0 = r1.LJ(r7, r8, r5)
            if (r0 != r3) goto L25
            return r3
        L5f:
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r5 = new androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            r5.<init>(r6, r9)
            goto L12
        L65:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridState.LJ(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
