package androidx.compose.foundation.gestures.snapping;

import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class SnapFlingBehaviorKt {
    public static final float LIZ = 400;

    public static final float LIZJ(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        if (f2 > 0.0f) {
            return RangesKt___RangesKt.coerceAtMost(f, f2);
        }
        return RangesKt___RangesKt.coerceAtLeast(f, f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.InterfaceC371550Eak r11, float r12, X.C386420Eyj<java.lang.Float, X.C373210EdQ> r13, X.InterfaceC384990EwQ<java.lang.Float> r14, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r15, kotlin.coroutines.Continuation<? super X.C386540Eyv<java.lang.Float, X.C373210EdQ>> r16) {
        /*
            r3 = r16
            r6 = r12
            boolean r0 = r3 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1
            if (r0 == 0) goto L6f
            r4 = r3
            androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1 r4 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6f
            int r2 = r2 - r1
            r4.label = r2
        L15:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L3c
            if (r0 != r2) goto L75
            float r6 = r4.F$0
            java.lang.Object r7 = r4.L$1
            kotlin.jvm.internal.Ref$FloatRef r7 = (kotlin.jvm.internal.Ref.FloatRef) r7
            java.lang.Object r13 = r4.L$0
            X.0Eyj r13 = (X.C386420Eyj) r13
            kotlin.ResultKt.throwOnFailure(r1)
        L2f:
            X.0Eyv r1 = new X.0Eyv
            float r0 = r7.element
            float r6 = r6 - r0
            java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r6)
            r1.<init>(r0, r13)
            return r1
        L3c:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$FloatRef r7 = new kotlin.jvm.internal.Ref$FloatRef
            r7.<init>()
            java.lang.Object r0 = r13.LJI()
            java.lang.Number r0 = (java.lang.Number) r0
            float r1 = r0.floatValue()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L6d
            r0 = 1
        L54:
            r0 = r0 ^ 1
            kotlin.jvm.internal.ALambdaS1S0300001_8 r5 = new kotlin.jvm.internal.ALambdaS1S0300001_8
            r10 = 0
            r9 = r15
            r8 = r11
            r5.<init>(r6, r7, r8, r9, r10)
            r4.L$0 = r13
            r4.L$1 = r7
            r4.F$0 = r6
            r4.label = r2
            java.lang.Object r0 = androidx.compose.animation.core.SuspendAnimationKt.LIZJ(r13, r14, r0, r5, r4)
            if (r0 != r3) goto L2f
            return r3
        L6d:
            r0 = 0
            goto L54
        L6f:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1 r4 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1
            r4.<init>(r3)
            goto L15
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.LIZ(X.0Eak, float, X.0Eyj, X.0EwQ, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(X.InterfaceC371550Eak r15, float r16, float r17, X.C386420Eyj<java.lang.Float, X.C373210EdQ> r18, X.InterfaceC386000Ey3<java.lang.Float> r19, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super X.C386540Eyv<java.lang.Float, X.C373210EdQ>> r21) {
        /*
            r3 = r21
            r13 = r18
            r5 = r16
            boolean r0 = r3 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateWithTarget$1
            if (r0 == 0) goto La1
            r6 = r3
            androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateWithTarget$1 r6 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateWithTarget$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La1
            int r2 = r2 - r1
            r6.label = r2
        L18:
            java.lang.Object r7 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L56
            if (r0 != r2) goto La8
            float r1 = r6.F$1
            float r5 = r6.F$0
            java.lang.Object r9 = r6.L$1
            kotlin.jvm.internal.Ref$FloatRef r9 = (kotlin.jvm.internal.Ref.FloatRef) r9
            java.lang.Object r13 = r6.L$0
            X.0Eyj r13 = (X.C386420Eyj) r13
            kotlin.ResultKt.throwOnFailure(r7)
        L35:
            java.lang.Object r0 = r13.LJI()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r4 = LIZJ(r0, r1)
            X.0Eyv r2 = new X.0Eyv
            float r0 = r9.element
            float r5 = r5 - r0
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r5)
            r0 = 29
            X.0Eyj r0 = X.C386440Eyl.LIZIZ(r13, r3, r4, r0)
            r2.<init>(r1, r0)
            return r2
        L56:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.internal.Ref$FloatRef r9 = new kotlin.jvm.internal.Ref$FloatRef
            r9.<init>()
            java.lang.Object r0 = r13.LJI()
            java.lang.Number r0 = (java.lang.Number) r0
            float r1 = r0.floatValue()
            java.lang.Float r14 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r5)
            java.lang.Object r0 = r13.LJI()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L9f
            r0 = 1
        L7b:
            r16 = r0 ^ 1
            kotlin.jvm.internal.ALambdaS1S0300001_8 r7 = new kotlin.jvm.internal.ALambdaS1S0300001_8
            r12 = 1
            r11 = r20
            r8 = r17
            r10 = r15
            r7.<init>(r8, r9, r10, r11, r12)
            r6.L$0 = r13
            r6.L$1 = r9
            r6.F$0 = r5
            r6.F$1 = r1
            r6.label = r2
            r15 = r19
            r17 = r7
            r18 = r6
            java.lang.Object r0 = androidx.compose.animation.core.SuspendAnimationKt.LIZLLL(r13, r14, r15, r16, r17, r18)
            if (r0 != r4) goto L35
            return r4
        L9f:
            r0 = 0
            goto L7b
        La1:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateWithTarget$1 r6 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateWithTarget$1
            r6.<init>(r3)
            goto L18
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.LIZIZ(X.0Eak, float, float, X.0Eyj, X.0Ey3, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
