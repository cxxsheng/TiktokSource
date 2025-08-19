package androidx.compose.material.ripple;

import X.C0EYM;
import X.C373210EdQ;
import X.C385960Exz;
import X.C386450Eym;
import X.C388910F6o;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.Unit;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class RippleAnimation {
    public C0EYM LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;
    public Float LIZLLL;
    public Float LJ;
    public C0EYM LJFF;
    public final Animatable<Float, C373210EdQ> LJI = C386450Eym.LIZ(0.0f);
    public final Animatable<Float, C373210EdQ> LJII = C386450Eym.LIZ(0.0f);
    public final Animatable<Float, C373210EdQ> LJIIIIZZ = C386450Eym.LIZ(0.0f);
    public final CompletableDeferred<Unit> LJIIIZ = CompletableDeferredKt.CompletableDeferred((Job) null);
    public final ParcelableSnapshotMutableState LJIIJ;
    public final ParcelableSnapshotMutableState LJIIJJI;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof androidx.compose.material.ripple.RippleAnimation$animate$1
            if (r0 == 0) goto L86
            r6 = r10
            androidx.compose.material.ripple.RippleAnimation$animate$1 r6 = (androidx.compose.material.ripple.RippleAnimation$animate$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L86
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r8 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 3
            r4 = 2
            r0 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 == r0) goto L2c
            if (r1 == r4) goto L64
            if (r1 != r7) goto L8c
            kotlin.ResultKt.throwOnFailure(r8)
        L29:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2c:
            java.lang.Object r2 = r6.L$0
            androidx.compose.material.ripple.RippleAnimation r2 = (androidx.compose.material.ripple.RippleAnimation) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L50
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            r6.L$0 = r9
            r6.label = r0
            androidx.compose.material.ripple.RippleAnimation$fadeIn$2 r0 = new androidx.compose.material.ripple.RippleAnimation$fadeIn$2
            r0.<init>(r9, r3)
            java.lang.Object r1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L4c
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L4c:
            if (r1 != r5) goto L4f
            return r5
        L4f:
            r2 = r9
        L50:
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r2.LJIIJ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            kotlinx.coroutines.CompletableDeferred<kotlin.Unit> r0 = r2.LJIIIZ
            r6.L$0 = r2
            r6.label = r4
            java.lang.Object r0 = r0.await(r6)
            if (r0 != r5) goto L6b
            return r5
        L64:
            java.lang.Object r2 = r6.L$0
            androidx.compose.material.ripple.RippleAnimation r2 = (androidx.compose.material.ripple.RippleAnimation) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L6b:
            r6.L$0 = r3
            r6.label = r7
            r2.getClass()
            androidx.compose.material.ripple.RippleAnimation$fadeOut$2 r0 = new androidx.compose.material.ripple.RippleAnimation$fadeOut$2
            r0.<init>(r2, r3)
            java.lang.Object r1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L83
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L83:
            if (r1 != r5) goto L29
            return r5
        L86:
            androidx.compose.material.ripple.RippleAnimation$animate$1 r6 = new androidx.compose.material.ripple.RippleAnimation$animate$1
            r6.<init>(r9, r10)
            goto L12
        L8c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ripple.RippleAnimation.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public RippleAnimation(C0EYM c0eym, float f, boolean z) {
        this.LIZ = c0eym;
        this.LIZIZ = f;
        this.LIZJ = z;
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LJIIJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJIIJJI = C388910F6o.LJ(bool, C385960Exz.LIZ);
    }
}
