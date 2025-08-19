package androidx.compose.foundation.gestures;

import X.C0EX3;
import X.C0EYM;
import X.C385960Exz;
import X.C388910F6o;
import X.InterfaceC371170Ea8;
import X.InterfaceC371310EaM;
import X.InterfaceC371540Eaj;
import X.InterfaceC371550Eak;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import kotlin.jvm.internal.ALambdaS62S0201000_8;

/* loaded from: classes54.dex */
public final class ScrollingLogic {
    public InterfaceC371170Ea8 LIZ;
    public Orientation LIZIZ;
    public InterfaceC371310EaM LIZJ;
    public boolean LIZLLL;
    public InterfaceC371540Eaj LJ;
    public NestedScrollDispatcher LJFF;
    public final ParcelableSnapshotMutableState LJI;

    public final long LIZLLL(float f) {
        if (f == 0.0f) {
            int i = C0EYM.LJ;
            return C0EYM.LIZIZ;
        }
        if (this.LIZIZ == Orientation.Horizontal) {
            return C0EX3.LIZ(f, 0.0f);
        }
        return C0EX3.LIZ(0.0f, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(long r12, kotlin.coroutines.Continuation<? super X.C371510Eag> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            r6 = r11
            if (r0 == 0) goto L4f
            r4 = r14
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r4 = (androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r4.label = r2
        L13:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2f
            if (r1 != r0) goto L55
            java.lang.Object r7 = r4.L$0
            kotlin.jvm.internal.Ref$LongRef r7 = (kotlin.jvm.internal.Ref.LongRef) r7
            kotlin.ResultKt.throwOnFailure(r3)
        L27:
            long r1 = r7.element
            X.0Eag r0 = new X.0Eag
            r0.<init>(r1)
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            r8 = r12
            r7.element = r8
            X.0Ea8 r1 = r6.LIZ
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2 r5 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2
            r10 = 0
            r5.<init>(r6, r7, r8, r10)
            r4.L$0 = r7
            r4.label = r0
            androidx.compose.foundation.MutatePriority r0 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r0 = r1.LJ(r0, r5, r4)
            if (r0 != r2) goto L27
            return r2
        L4f:
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r4 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            r4.<init>(r6, r14)
            goto L13
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic.LIZIZ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(long r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            if (r0 == 0) goto L2a
            r6 = r12
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r6 = (androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2a
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 2
            r8 = 1
            if (r0 == 0) goto L38
            if (r0 == r8) goto L30
            if (r0 == r7) goto L30
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2a:
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r6 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            r6.<init>(r9, r12)
            goto L12
        L30:
            java.lang.Object r0 = r6.L$0
            androidx.compose.foundation.gestures.ScrollingLogic r0 = (androidx.compose.foundation.gestures.ScrollingLogic) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L86
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r9.LJI
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            androidx.compose.foundation.gestures.Orientation r1 = r9.LIZIZ
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r1 != r0) goto L73
            r1 = 1
        L49:
            r0 = 0
            long r1 = X.C371510Eag.LIZ(r10, r0, r0, r1)
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 r4 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1
            r0 = 0
            r4.<init>(r9, r0)
            X.0EaM r3 = r9.LIZJ
            if (r3 == 0) goto L75
            X.0Ea8 r0 = r9.LIZ
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L68
            X.0Ea8 r0 = r9.LIZ
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L75
        L68:
            r6.L$0 = r9
            r6.label = r8
            java.lang.Object r0 = r3.LIZIZ(r1, r4, r6)
            if (r0 != r5) goto L85
            return r5
        L73:
            r1 = 2
            goto L49
        L75:
            X.0Eag r0 = new X.0Eag
            r0.<init>(r1)
            r6.L$0 = r9
            r6.label = r7
            java.lang.Object r0 = r4.invoke(r0, r6)
            if (r0 != r5) goto L85
            return r5
        L85:
            r0 = r9
        L86:
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r0.LJI
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic.LIZJ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long LIZ(InterfaceC371550Eak interfaceC371550Eak, long j, int i) {
        ALambdaS62S0201000_8 aLambdaS62S0201000_8 = new ALambdaS62S0201000_8(this, i, interfaceC371550Eak, 1);
        InterfaceC371310EaM interfaceC371310EaM = this.LIZJ;
        if (i == 4) {
            return ((C0EYM) aLambdaS62S0201000_8.invoke(new C0EYM(j))).LIZ;
        }
        if (interfaceC371310EaM != null && (this.LIZ.LIZ() || this.LIZ.LIZJ())) {
            return interfaceC371310EaM.LIZ(aLambdaS62S0201000_8, i, j);
        }
        return ((C0EYM) aLambdaS62S0201000_8.invoke(new C0EYM(j))).LIZ;
    }

    public ScrollingLogic(InterfaceC371170Ea8 interfaceC371170Ea8, Orientation orientation, InterfaceC371310EaM interfaceC371310EaM, boolean z, InterfaceC371540Eaj interfaceC371540Eaj, NestedScrollDispatcher nestedScrollDispatcher) {
        this.LIZ = interfaceC371170Ea8;
        this.LIZIZ = orientation;
        this.LIZJ = interfaceC371310EaM;
        this.LIZLLL = z;
        this.LJ = interfaceC371540Eaj;
        this.LJFF = nestedScrollDispatcher;
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LJI = C388910F6o.LJ(bool, C385960Exz.LIZ);
    }
}
