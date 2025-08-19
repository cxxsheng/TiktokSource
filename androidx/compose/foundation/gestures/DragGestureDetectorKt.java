package androidx.compose.foundation.gestures;

import X.C371100Ea1;
import X.C371250EaG;
import X.C371260EaH;
import X.C373240EdT;
import X.C373510Edu;
import X.InterfaceC371400EaV;
import java.util.List;

/* loaded from: classes54.dex */
public final class DragGestureDetectorKt {
    public static final C371250EaG LIZ = new InterfaceC371400EaV() { // from class: X.0EaG
        @Override // X.InterfaceC371400EaV
        public final float LIZ(long j) {
            return Math.abs(C0EYM.LIZLLL(j));
        }

        @Override // X.InterfaceC371400EaV
        public final long LIZIZ(float f, long j) {
            return C0EX3.LIZ(C0EYM.LIZLLL(j) - (Math.signum(C0EYM.LIZLLL(j)) * f), C0EYM.LJ(j));
        }
    };
    public static final C371260EaH LIZIZ = new InterfaceC371400EaV() { // from class: X.0EaH
        @Override // X.InterfaceC371400EaV
        public final float LIZ(long j) {
            return Math.abs(C0EYM.LJ(j));
        }

        @Override // X.InterfaceC371400EaV
        public final long LIZIZ(float f, long j) {
            return C0EX3.LIZ(C0EYM.LIZLLL(j), C0EYM.LJ(j) - (Math.signum(C0EYM.LJ(j)) * f));
        }
    };
    public static final float LIZJ = ((float) 0.125d) / 18;

    public static final boolean LIZLLL(C373510Edu c373510Edu, long j) {
        C373240EdT c373240EdT;
        List<C373240EdT> list = c373510Edu.LIZ;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                c373240EdT = list.get(i);
                if (C371100Ea1.LIZ(c373240EdT.LIZ, j)) {
                    break;
                }
                i++;
            } else {
                c373240EdT = null;
                break;
            }
        }
        C373240EdT c373240EdT2 = c373240EdT;
        if (c373240EdT2 != null && c373240EdT2.LIZLLL) {
            z = true;
        }
        return true ^ z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a9, code lost:
    
        if ((!X.C0EYM.LIZIZ(X.C371320EaN.LJFF(r8, true), X.C0EYM.LIZIZ)) != false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004c A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x009a -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.InterfaceC371240EaF r14, long r15, kotlin.coroutines.Continuation<? super X.C373240EdT> r17) {
        /*
            r3 = r17
            boolean r0 = r3 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1
            if (r0 == 0) goto Lb2
            r7 = r3
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1 r7 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb2
            int r2 = r2 - r1
            r7.label = r2
        L14:
            java.lang.Object r11 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r13 = 0
            r5 = 1
            if (r0 == 0) goto L6e
            if (r0 != r5) goto Lb9
            java.lang.Object r4 = r7.L$1
            kotlin.jvm.internal.Ref$LongRef r4 = (kotlin.jvm.internal.Ref.LongRef) r4
            java.lang.Object r14 = r7.L$0
            X.0EaF r14 = (X.InterfaceC371240EaF) r14
            kotlin.ResultKt.throwOnFailure(r11)
        L2d:
            X.0Edu r11 = (X.C373510Edu) r11
            java.util.List<X.0EdT> r12 = r11.LIZ
            int r10 = r12.size()
            r9 = 0
        L36:
            if (r9 >= r10) goto L4c
            java.lang.Object r8 = r12.get(r9)
            r0 = r8
            X.0EdT r0 = (X.C373240EdT) r0
            long r2 = r0.LIZ
            long r0 = r4.element
            boolean r0 = X.C371100Ea1.LIZ(r2, r0)
            if (r0 != 0) goto L4d
            int r9 = r9 + 1
            goto L36
        L4c:
            r8 = r13
        L4d:
            X.0EdT r8 = (X.C373240EdT) r8
            if (r8 == 0) goto Lc1
            boolean r0 = X.C371320EaN.LIZJ(r8)
            if (r0 == 0) goto L9d
            java.util.List<X.0EdT> r9 = r11.LIZ
            int r3 = r9.size()
            r2 = 0
        L5e:
            if (r2 >= r3) goto L85
            java.lang.Object r1 = r9.get(r2)
            r0 = r1
            X.0EdT r0 = (X.C373240EdT) r0
            boolean r0 = r0.LIZLLL
            if (r0 != 0) goto L86
            int r2 = r2 + 1
            goto L5e
        L6e:
            kotlin.ResultKt.throwOnFailure(r11)
            X.0Edu r2 = r14.LJJLIIIJILLIZJL()
            r0 = r15
            boolean r2 = LIZLLL(r2, r0)
            if (r2 == 0) goto L7d
            return r13
        L7d:
            kotlin.jvm.internal.Ref$LongRef r4 = new kotlin.jvm.internal.Ref$LongRef
            r4.<init>()
            r4.element = r0
            goto L8e
        L85:
            r1 = r13
        L86:
            X.0EdT r1 = (X.C373240EdT) r1
            if (r1 == 0) goto Lab
            long r0 = r1.LIZ
            r4.element = r0
        L8e:
            r7.L$0 = r14
            r7.L$1 = r4
            r7.label = r5
            androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            java.lang.Object r11 = r14.LJJJJ(r0, r7)
            if (r11 != r6) goto L2d
            return r6
        L9d:
            long r2 = X.C371320EaN.LJFF(r8, r5)
            long r0 = X.C0EYM.LIZIZ
            boolean r0 = X.C0EYM.LIZIZ(r2, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L8e
        Lab:
            boolean r0 = r8.LIZIZ()
            if (r0 != 0) goto Lc1
            return r8
        Lb2:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1 r7 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1
            r7.<init>(r3)
            goto L14
        Lb9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc1:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.LIZ(X.0EaF, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0094: RETURN (r5 I:java.lang.Object) (LINE:50725012), block:B:33:0x0094 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0090: IGET (r0 I:T) = (r9 I:kotlin.jvm.internal.Ref$ObjectRef) (LINE:50725008) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object, block:B:31:0x0090 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(X.InterfaceC371240EaF r10, long r11, kotlin.coroutines.Continuation<? super X.C373240EdT> r13) {
        /*
            boolean r0 = r13 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1
            if (r0 == 0) goto L27
            r7 = r13
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1 r7 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L27
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r8 = 1
            r0 = 0
            if (r1 == 0) goto L39
            if (r1 != r8) goto L31
            java.lang.Object r9 = r7.L$1
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            java.lang.Object r5 = r7.L$0
            goto L2d
        L27:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1 r7 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1
            r7.<init>(r13)
            goto L12
        L2d:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L90
            return r0
        L31:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L39:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0Edu r1 = r10.LJJLIIIJILLIZJL()
            boolean r1 = LIZLLL(r1, r11)
            if (r1 == 0) goto L47
            return r0
        L47:
            X.0Edu r1 = r10.LJJLIIIJILLIZJL()
            java.util.List<X.0EdT> r9 = r1.LIZ
            int r4 = r9.size()
            r3 = 0
        L52:
            if (r3 >= r4) goto L66
            java.lang.Object r5 = r9.get(r3)
            r1 = r5
            X.0EdT r1 = (X.C373240EdT) r1
            long r1 = r1.LIZ
            boolean r1 = X.C371100Ea1.LIZ(r1, r11)
            if (r1 != 0) goto L67
            int r3 = r3 + 1
            goto L52
        L66:
            r5 = r0
        L67:
            if (r5 != 0) goto L6a
            return r0
        L6a:
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            r4.element = r5
            X.0EaY r1 = r10.getViewConfiguration()
            long r2 = r1.LIZIZ()
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2 r1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L90
            r1.<init>(r4, r9, r0)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L90
            r7.L$0 = r5     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L90
            r7.L$1 = r9     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L90
            r7.label = r8     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L90
            java.lang.Object r1 = r10.LJJLIIJ(r2, r1, r7)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L90
            if (r1 != r6) goto L95
            return r6
        L90:
            T r0 = r9.element
            if (r0 != 0) goto L95
            return r5
        L95:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.LIZIZ(X.0EaF, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0052 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(X.InterfaceC371240EaF r5, long r6, kotlin.jvm.functions.Function1<? super X.C373240EdT, kotlin.Unit> r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            if (r0 == 0) goto L55
            r4 = r9
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r4 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L55
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L3f
            if (r0 != r1) goto L5b
            java.lang.Object r8 = r4.L$1
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r5 = r4.L$0
            X.0EaF r5 = (X.InterfaceC371240EaF) r5
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            X.0EdT r3 = (X.C373240EdT) r3
            if (r3 != 0) goto L34
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L34:
            boolean r0 = X.C371320EaN.LIZJ(r3)
            if (r0 == 0) goto L43
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r3)
            goto L48
        L43:
            r8.invoke(r3)
            long r6 = r3.LIZ
        L48:
            r4.L$0 = r5
            r4.L$1 = r8
            r4.label = r1
            java.lang.Object r3 = LIZ(r5, r6, r4)
            if (r3 != r2) goto L2a
            return r2
        L55:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r4 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            r4.<init>(r9)
            goto L12
        L5b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.LIZJ(X.0EaF, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
