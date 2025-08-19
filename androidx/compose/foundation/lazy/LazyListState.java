package androidx.compose.foundation.lazy;

import X.AbstractC386260EyT;
import X.AnonymousClass0974;
import X.C0F0P;
import X.C0F0Q;
import X.C0F0R;
import X.C0F0S;
import X.C0F0T;
import X.C0F0U;
import X.C0F0V;
import X.C0F0X;
import X.C0F0Y;
import X.C0F2I;
import X.C0F42;
import X.C0FAH;
import X.C0FAS;
import X.C0FQP;
import X.C0FR4;
import X.C371090Ea0;
import X.C373210EdQ;
import X.C373280EdX;
import X.C385960Exz;
import X.C386420Eyj;
import X.C386440Eyl;
import X.C386560Eyx;
import X.C386810EzM;
import X.C387290F0i;
import X.C387310F0k;
import X.C387350F0o;
import X.C388910F6o;
import X.InterfaceC371120Ea3;
import X.InterfaceC371170Ea8;
import X.InterfaceC384620Evp;
import X.InterfaceC384660Evt;
import X.InterfaceC385850Exo;
import X.InterfaceC387260F0f;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.node.LayoutNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class LazyListState implements InterfaceC371170Ea8 {
    public static final C0FAH LJJII = C0F0R.LIZ(AFLambdaS360S0000000_8.get$arr$(42), AFLambdaS421S0000000_8.get$arr$(19));
    public boolean LIZ;
    public C387290F0i LIZIZ;
    public final C0F0P LIZJ;
    public final C386810EzM LIZLLL;
    public final ParcelableSnapshotMutableState LJ;
    public final C371090Ea0 LJFF;
    public float LJI;
    public InterfaceC371120Ea3 LJII;
    public final DefaultScrollableState LJIIIIZZ;
    public final boolean LJIIIZ;
    public int LJIIJ;
    public C0F0V LJIIJJI;
    public boolean LJIIL;
    public InterfaceC385850Exo LJIILIIL;
    public final C0F0Q LJIILJJIL;
    public final AwaitFirstLayoutModifier LJIILL;
    public final C387350F0o LJIILLIIL;
    public final C0F2I LJIIZILJ;
    public long LJIJ;
    public final C0FAS LJIJI;
    public final ParcelableSnapshotMutableState LJIJJ;
    public final ParcelableSnapshotMutableState LJIJJLI;
    public final AnonymousClass0974<Unit> LJIL;
    public final C0F0S LJJ;
    public CoroutineScope LJJI;
    public C386420Eyj<Float, C373210EdQ> LJJIFFI;

    public LazyListState() {
        this(0, 0);
    }

    @Override // X.InterfaceC371170Ea8
    public final boolean LIZIZ() {
        return this.LJIIIIZZ.LIZIZ();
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
        return this.LIZJ.LIZ.LJFF();
    }

    public final int LJII() {
        return this.LIZJ.LIZIZ.LJFF();
    }

    public final InterfaceC384660Evt LJIIIIZZ() {
        return (InterfaceC384660Evt) this.LJ.getValue();
    }

    @Override // X.InterfaceC371170Ea8
    public final float LIZLLL(float f) {
        return this.LJIIIIZZ.LIZLLL(f);
    }

    public final void LJIIIZ(float f, InterfaceC384660Evt interfaceC384660Evt) {
        boolean z;
        int index;
        C0F0V c0f0vLIZ;
        C0F0V c0f0v;
        if (this.LJIIIZ && (!interfaceC384660Evt.LIZ().isEmpty())) {
            if (f < 0.0f) {
                z = true;
                index = ((InterfaceC384620Evp) CollectionsKt___CollectionsKt.last((List) interfaceC384660Evt.LIZ())).getIndex() + 1;
            } else {
                z = false;
                index = ((InterfaceC384620Evp) CollectionsKt___CollectionsKt.first((List) interfaceC384660Evt.LIZ())).getIndex() - 1;
            }
            if (index != this.LJIIJ && index >= 0 && index < interfaceC384660Evt.LIZIZ()) {
                if (this.LJIIL != z && (c0f0v = this.LJIIJJI) != null) {
                    c0f0v.cancel();
                }
                this.LJIIL = z;
                this.LJIIJ = index;
                C0F0S c0f0s = this.LJJ;
                long j = this.LJIJ;
                C0F0T c0f0t = c0f0s.LIZ;
                if (c0f0t == null || (c0f0vLIZ = c0f0t.LIZ(index, j)) == null) {
                    c0f0vLIZ = C0F0X.LIZ;
                }
                this.LJIIJJI = c0f0vLIZ;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0F0Q] */
    public LazyListState(int i, int i2) {
        this.LIZJ = new C0F0P(i, i2);
        this.LIZLLL = new C386810EzM(this);
        C387290F0i c387290F0i = C0F0Y.LIZIZ;
        C388910F6o.LJI();
        C0F0U c0f0u = C0F0U.LIZ;
        this.LJ = C388910F6o.LJ(c387290F0i, c0f0u);
        this.LJFF = new C371090Ea0();
        this.LJII = new C373280EdX(1.0f, 1.0f);
        this.LJIIIIZZ = new DefaultScrollableState(new ALambdaS892S0100000_8(this, 23));
        this.LJIIIZ = true;
        this.LJIIJ = -1;
        this.LJIILJJIL = new InterfaceC387260F0f() { // from class: X.0F0Q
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
                this.LIZIZ.LJIILIIL = layoutNode;
            }

            @Override // X.InterfaceC387190Ezy
            public final Object LJFF(Object obj, Function2 function2) {
                return function2.invoke(obj, this);
            }
        };
        this.LJIILL = new AwaitFirstLayoutModifier();
        this.LJIILLIIL = new C387350F0o();
        this.LJIIZILJ = new C0F2I();
        this.LJIJ = C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, UserPublishActiveness.INVALID_VALUE);
        this.LJIJI = new C0FAS();
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LJIJJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIJJLI = C388910F6o.LJ(bool, C385960Exz.LIZ);
        Unit unit = Unit.INSTANCE;
        C388910F6o.LJI();
        this.LJIL = C388910F6o.LJ(unit, c0f0u);
        this.LJJ = new C0F0S();
        C386560Eyx c386560Eyx = VectorConvertersKt.LIZ;
        this.LJJIFFI = new C386420Eyj<>(c386560Eyx, Float.valueOf(0.0f), (AbstractC386260EyT) c386560Eyx.LIZ.invoke(Float.valueOf(0.0f)), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final Object LJIIJ(int i, int i2, Continuation<? super Unit> continuation) {
        Object objLJ = LJ(MutatePriority.Default, new LazyListState$scrollToItem$2(this, i, i2, null), continuation);
        if (objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJ;
        }
        return Unit.INSTANCE;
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
            boolean r0 = r9 instanceof androidx.compose.foundation.lazy.LazyListState$scroll$1
            if (r0 == 0) goto L5f
            r5 = r9
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r5 = (androidx.compose.foundation.lazy.LazyListState$scroll$1) r5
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
            androidx.compose.foundation.lazy.LazyListState r0 = (androidx.compose.foundation.lazy.LazyListState) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4d
        L38:
            kotlin.ResultKt.throwOnFailure(r4)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r0 = r6.LJIILL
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
            androidx.compose.foundation.gestures.DefaultScrollableState r1 = r0.LJIIIIZZ
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.L$2 = r0
            r5.label = r2
            java.lang.Object r0 = r1.LJ(r7, r8, r5)
            if (r0 != r3) goto L25
            return r3
        L5f:
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r5 = new androidx.compose.foundation.lazy.LazyListState$scroll$1
            r5.<init>(r6, r9)
            goto L12
        L65:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListState.LJ(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJFF(C387290F0i c387290F0i, boolean z, boolean z2) {
        Object obj;
        int i;
        int index;
        if (!z && this.LIZ) {
            this.LIZIZ = c387290F0i;
            return;
        }
        boolean z3 = true;
        if (z) {
            this.LIZ = true;
        }
        if (z2) {
            C0F0P c0f0p = this.LIZJ;
            int i2 = c387290F0i.LIZIZ;
            c0f0p.getClass();
            if (i2 >= 0.0f) {
                c0f0p.LIZIZ.LJ(i2);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scrollOffset should be non-negative (");
                sb.append(i2);
                sb.append(')');
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        } else {
            C0F0P c0f0p2 = this.LIZJ;
            c0f0p2.getClass();
            C387310F0k c387310F0k = c387290F0i.LIZ;
            if (c387310F0k != null) {
                obj = c387310F0k.LJIIJJI;
            } else {
                obj = null;
            }
            c0f0p2.LIZLLL = obj;
            if (c0f0p2.LIZJ || c387290F0i.LJIIIZ > 0) {
                c0f0p2.LIZJ = true;
                int i3 = c387290F0i.LIZIZ;
                if (i3 >= 0.0f) {
                    if (c387310F0k != null) {
                        i = c387310F0k.LIZ;
                    } else {
                        i = 0;
                    }
                    c0f0p2.LIZ(i, i3);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("scrollOffset should be non-negative (");
                    sb2.append(i3);
                    sb2.append(')');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    strRelease2.toString();
                    throw new IllegalStateException(strRelease2);
                }
            }
            if (this.LJIIJ != -1 && (!c387290F0i.LJI.isEmpty())) {
                if (this.LJIIL) {
                    index = ((InterfaceC384620Evp) CollectionsKt___CollectionsKt.last((List) c387290F0i.LJI)).getIndex() + 1;
                } else {
                    index = ((InterfaceC384620Evp) CollectionsKt___CollectionsKt.first((List) c387290F0i.LJI)).getIndex() - 1;
                }
                if (this.LJIIJ != index) {
                    this.LJIIJ = -1;
                    C0F0V c0f0v = this.LJIIJJI;
                    if (c0f0v != null) {
                        c0f0v.cancel();
                    }
                    this.LJIIJJI = null;
                }
            }
        }
        C387310F0k c387310F0k2 = c387290F0i.LIZ;
        if ((c387310F0k2 == null || c387310F0k2.LIZ == 0) && c387290F0i.LIZIZ == 0) {
            z3 = false;
        }
        this.LJIJJLI.setValue(Boolean.valueOf(z3));
        this.LJIJJ.setValue(Boolean.valueOf(c387290F0i.LIZJ));
        this.LJI -= c387290F0i.LIZLLL;
        this.LJ.setValue(c387290F0i);
        if (!z) {
            return;
        }
        float f = c387290F0i.LJ;
        if (f <= this.LJII.LJJLIIIJJIZ(C0F0Y.LIZ)) {
            return;
        }
        C0FR4 c0fr4LIZ = C0FQP.LIZ();
        try {
            C0FR4 c0fr4LJIIIZ = c0fr4LIZ.LJIIIZ();
            try {
                float fFloatValue = this.LJJIFFI.getValue().floatValue();
                C386420Eyj<Float, C373210EdQ> c386420Eyj = this.LJJIFFI;
                if (c386420Eyj.f) {
                    this.LJJIFFI = C386440Eyl.LIZIZ(c386420Eyj, fFloatValue - f, 0.0f, 30);
                    CoroutineScope coroutineScope = this.LJJI;
                    if (coroutineScope != null) {
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$1(this, null), 3, null);
                    }
                } else {
                    this.LJJIFFI = new C386420Eyj<>(VectorConvertersKt.LIZ, Float.valueOf(-f), null, 60);
                    CoroutineScope coroutineScope2 = this.LJJI;
                    if (coroutineScope2 != null) {
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$2(this, null), 3, null);
                    }
                }
            } finally {
                C0FR4.LJIILL(c0fr4LJIIIZ);
            }
        } finally {
            c0fr4LIZ.LIZJ();
        }
    }
}
