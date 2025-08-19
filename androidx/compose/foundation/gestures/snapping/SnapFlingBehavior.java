package androidx.compose.foundation.gestures.snapping;

import X.C371520Eah;
import X.C373290EdY;
import X.C386070EyA;
import X.C386310EyY;
import X.InterfaceC371540Eaj;
import X.InterfaceC384990EwQ;
import X.InterfaceC386000Ey3;
import X.InterfaceC386590Ez0;
import androidx.compose.foundation.gestures.ScrollableKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SnapFlingBehavior implements InterfaceC371540Eaj {
    public final InterfaceC386590Ez0 LIZ;
    public final InterfaceC386000Ey3<Float> LIZIZ;
    public final InterfaceC384990EwQ<Float> LIZJ;
    public final InterfaceC386000Ey3<Float> LIZLLL;
    public final C373290EdY LJ = ScrollableKt.LJ;

    public final int hashCode() {
        return ((((((0 + this.LIZLLL.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SnapFlingBehavior)) {
            return false;
        }
        SnapFlingBehavior snapFlingBehavior = (SnapFlingBehavior) obj;
        if (!Intrinsics.areEqual(snapFlingBehavior.LIZLLL, this.LIZLLL) || !Intrinsics.areEqual(snapFlingBehavior.LIZJ, this.LIZJ) || !Intrinsics.areEqual(snapFlingBehavior.LIZIZ, this.LIZIZ) || !Intrinsics.areEqual(snapFlingBehavior.LIZ, this.LIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC371540Eaj
    public final Object LIZ(C371520Eah c371520Eah, float f, Continuation continuation) {
        return LIZJ(c371520Eah, f, AFLambdaS356S0000000_4.get$arr$(0), continuation);
    }

    public SnapFlingBehavior(InterfaceC386590Ez0 interfaceC386590Ez0, C386070EyA c386070EyA, InterfaceC384990EwQ interfaceC384990EwQ, C386310EyY c386310EyY) {
        this.LIZ = interfaceC386590Ez0;
        this.LIZIZ = c386070EyA;
        this.LIZJ = interfaceC384990EwQ;
        this.LIZLLL = c386310EyY;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C371520Eah r12, float r13, kotlin.jvm.functions.Function1 r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            r8 = r14
            boolean r0 = r15 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1
            r6 = r11
            if (r0 == 0) goto L49
            r4 = r15
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1 r4 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L49
            int r2 = r2 - r1
            r4.label = r2
        L14:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L4f
            java.lang.Object r8 = r4.L$0
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            r0 = 0
            java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r0)
            r8.invoke(r0)
            return r3
        L31:
            kotlin.ResultKt.throwOnFailure(r3)
            X.0EdY r0 = r6.LJ
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1 r5 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1
            r10 = 0
            r7 = r13
            r9 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r4.L$0 = r8
            r4.label = r1
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r4)
            if (r3 != r2) goto L28
            return r2
        L49:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1 r4 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$1
            r4.<init>(r6, r15)
            goto L14
        L4f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.LIZIZ(X.0Eah, float, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C371520Eah r6, float r7, kotlin.jvm.functions.Function1 r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$3
            if (r0 == 0) goto L4e
            r4 = r9
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$3 r4 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$3) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L42
            if (r1 != r0) goto L54
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.0Eyv r3 = (X.C386540Eyv) r3
            T r0 = r3.LIZ
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            X.0Eyj<T, V extends X.0EyT> r2 = r3.LIZIZ
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r2.LJI()
            java.lang.Number r0 = (java.lang.Number) r0
            float r1 = r0.floatValue()
        L3d:
            java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            return r0
        L42:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r0
            java.lang.Object r3 = r5.LIZIZ(r6, r7, r8, r4)
            if (r3 != r2) goto L22
            return r2
        L4e:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$3 r4 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$performFling$3
            r4.<init>(r5, r9)
            goto L12
        L54:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.LIZJ(X.0Eah, float, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.InterfaceC371550Eak r10, float r11, float r12, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super X.C386420Eyj<java.lang.Float, X.C373210EdQ>> r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1
            if (r0 == 0) goto L81
            r8 = r14
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1 r8 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L81
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r3 = r8.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r1 = 1
            if (r0 == 0) goto L27
            if (r0 != r1) goto L87
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.0Eyv r3 = (X.C386540Eyv) r3
            X.0Eyj<T, V extends X.0EyT> r0 = r3.LIZIZ
            return r0
        L27:
            kotlin.ResultKt.throwOnFailure(r3)
            float r0 = java.lang.Math.abs(r11)
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L8f
            float r0 = java.lang.Math.abs(r12)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L8f
            r8.label = r1
            X.0EwQ<java.lang.Float> r0 = r9.LIZJ
            X.0EyQ r3 = r0.LIZ()
            X.0EdQ r1 = new X.0EdQ
            r1.<init>(r4)
            X.0EdQ r0 = new X.0EdQ
            r0.<init>(r12)
            X.0EyT r0 = r3.LJ(r1, r0)
            X.0EdQ r0 = (X.C373210EdQ) r0
            float r0 = r0.LIZ
            float r1 = java.lang.Math.abs(r0)
            float r0 = java.lang.Math.abs(r11)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L79
            X.0Eys r3 = new X.0Eys
            X.0EwQ<java.lang.Float> r0 = r9.LIZJ
            r3.<init>(r0)
        L68:
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            r7 = r13
            r4 = r10
            java.lang.Object r3 = r3.LIZ(r4, r5, r6, r7, r8)
            if (r3 != r2) goto L22
            return r2
        L79:
            X.0Eyt r3 = new X.0Eyt
            X.0Ey3<java.lang.Float> r0 = r9.LIZIZ
            r3.<init>(r0)
            goto L68
        L81:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1 r8 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$tryApproach$1
            r8.<init>(r9, r14)
            goto L12
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8f:
            r0 = 28
            X.0Eyj r0 = X.C386440Eyl.LIZ(r11, r12, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior.LIZLLL(X.0Eak, float, float, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
