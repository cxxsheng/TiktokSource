package androidx.compose.foundation.gestures;

import X.C0EYM;
import X.InterfaceC371030EZu;
import X.InterfaceC371230EaE;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class TapGestureDetectorKt {
    public static final Function3<InterfaceC371030EZu, C0EYM, Continuation<? super Unit>, Object> LIZ = new TapGestureDetectorKt$NoPressGesture$1(null);

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c5, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b3 -> B:12:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(X.InterfaceC371240EaF r14, androidx.compose.ui.input.pointer.PointerEventPass r15, kotlin.coroutines.Continuation<? super X.C373240EdT> r16) {
        /*
            r3 = r16
            boolean r0 = r3 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$2
            if (r0 == 0) goto Lb6
            r10 = r3
            androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$2 r10 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$2) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb6
            int r2 = r2 - r1
            r10.label = r2
        L14:
            java.lang.Object r4 = r10.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r8 = 0
            r13 = 0
            r7 = 2
            r6 = 1
            if (r0 == 0) goto L4c
            if (r0 == r6) goto L5c
            if (r0 != r7) goto Lbd
            java.lang.Object r15 = r10.L$1
            androidx.compose.ui.input.pointer.PointerEventPass r15 = (androidx.compose.ui.input.pointer.PointerEventPass) r15
            java.lang.Object r14 = r10.L$0
            X.0EaF r14 = (X.InterfaceC371240EaF) r14
            kotlin.ResultKt.throwOnFailure(r4)
        L31:
            X.0Edu r4 = (X.C373510Edu) r4
            java.util.List<X.0EdT> r3 = r4.LIZ
            int r2 = r3.size()
            r1 = 0
        L3a:
            if (r1 >= r2) goto L4f
            java.lang.Object r0 = r3.get(r1)
            X.0EdT r0 = (X.C373240EdT) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L49
            return r13
        L49:
            int r1 = r1 + 1
            goto L3a
        L4c:
            kotlin.ResultKt.throwOnFailure(r4)
        L4f:
            r10.L$0 = r14
            r10.L$1 = r15
            r10.label = r6
            java.lang.Object r4 = r14.LJJJJ(r15, r10)
            if (r4 != r9) goto L67
            return r9
        L5c:
            java.lang.Object r15 = r10.L$1
            androidx.compose.ui.input.pointer.PointerEventPass r15 = (androidx.compose.ui.input.pointer.PointerEventPass) r15
            java.lang.Object r14 = r10.L$0
            X.0EaF r14 = (X.InterfaceC371240EaF) r14
            kotlin.ResultKt.throwOnFailure(r4)
        L67:
            X.0Edu r4 = (X.C373510Edu) r4
            java.util.List<X.0EdT> r3 = r4.LIZ
            int r2 = r3.size()
            r1 = 0
        L70:
            if (r1 >= r2) goto Lc6
            java.lang.Object r0 = r3.get(r1)
            X.0EdT r0 = (X.C373240EdT) r0
            boolean r0 = X.C371320EaN.LIZIZ(r0)
            if (r0 != 0) goto La4
            java.util.List<X.0EdT> r11 = r4.LIZ
            int r5 = r11.size()
            r4 = 0
        L85:
            if (r4 >= r5) goto La7
            java.lang.Object r12 = r11.get(r4)
            X.0EdT r12 = (X.C373240EdT) r12
            boolean r0 = r12.LIZIZ()
            if (r0 != 0) goto Lc5
            long r2 = r14.LIZ()
            long r0 = r14.LJJZZI()
            boolean r0 = X.C371320EaN.LJ(r12, r2, r0)
            if (r0 != 0) goto Lc5
            int r4 = r4 + 1
            goto L85
        La4:
            int r1 = r1 + 1
            goto L70
        La7:
            androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r10.L$0 = r14
            r10.L$1 = r15
            r10.label = r7
            java.lang.Object r4 = r14.LJJJJ(r0, r10)
            if (r4 != r9) goto L31
            return r9
        Lb6:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$2 r10 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$2
            r10.<init>(r3)
            goto L14
        Lbd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc5:
            return r13
        Lc6:
            java.util.List<X.0EdT> r0 = r4.LIZ
            java.lang.Object r0 = r0.get(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt.LIZJ(X.0EaF, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object LIZIZ(InterfaceC371230EaE interfaceC371230EaE, Function3<? super InterfaceC371030EZu, ? super C0EYM, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super C0EYM, Unit> function1, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new TapGestureDetectorKt$detectTapAndPress$2(interfaceC371230EaE, function3, function1, new PressGestureScopeImpl(interfaceC371230EaE), null), continuation);
        if (objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCoroutineScope;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0067 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.InterfaceC371240EaF r10, boolean r11, androidx.compose.ui.input.pointer.PointerEventPass r12, kotlin.coroutines.Continuation<? super X.C373240EdT> r13) {
        /*
            boolean r0 = r13 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            if (r0 == 0) goto L6a
            r8 = r13
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r8 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6a
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r9 = r8.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 1
            if (r0 == 0) goto L51
            if (r0 != r6) goto L77
            boolean r11 = r8.Z$0
            java.lang.Object r12 = r8.L$1
            androidx.compose.ui.input.pointer.PointerEventPass r12 = (androidx.compose.ui.input.pointer.PointerEventPass) r12
            java.lang.Object r10 = r8.L$0
            X.0EaF r10 = (X.InterfaceC371240EaF) r10
            kotlin.ResultKt.throwOnFailure(r9)
        L2c:
            X.0Edu r9 = (X.C373510Edu) r9
            java.util.List<X.0EdT> r5 = r9.LIZ
            int r4 = r5.size()
            r3 = 0
            r2 = 0
        L36:
            if (r2 >= r4) goto L70
            java.lang.Object r1 = r5.get(r2)
            X.0EdT r1 = (X.C373240EdT) r1
            if (r11 == 0) goto L55
            boolean r0 = r1.LIZIZ()
            if (r0 != 0) goto L5b
            boolean r0 = r1.LJII
            if (r0 != 0) goto L5b
            boolean r0 = r1.LIZLLL
            if (r0 == 0) goto L5b
        L4e:
            int r2 = r2 + 1
            goto L36
        L51:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5b
        L55:
            boolean r0 = X.C371320EaN.LIZ(r1)
            if (r0 != 0) goto L4e
        L5b:
            r8.L$0 = r10
            r8.L$1 = r12
            r8.Z$0 = r11
            r8.label = r6
            java.lang.Object r9 = r10.LJJJJ(r12, r8)
            if (r9 != r7) goto L2c
            return r7
        L6a:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r8 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            r8.<init>(r13)
            goto L12
        L70:
            java.util.List<X.0EdT> r0 = r9.LIZ
            java.lang.Object r0 = r0.get(r3)
            return r0
        L77:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt.LIZ(X.0EaF, boolean, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
