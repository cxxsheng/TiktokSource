package androidx.compose.foundation.gestures;

import X.InterfaceC371230EaE;
import X.InterfaceC371240EaF;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public final class ForEachGestureKt {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0065 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.InterfaceC371240EaF r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3
            if (r0 == 0) goto L68
            r5 = r8
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3 r5 = (androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L68
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L3e
            if (r0 != r4) goto L6e
            java.lang.Object r7 = r5.L$0
            X.0EaF r7 = (X.InterfaceC371240EaF) r7
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            X.0Edu r1 = (X.C373510Edu) r1
            java.util.List<X.0EdT> r3 = r1.LIZ
            int r2 = r3.size()
            r1 = 0
        L2f:
            if (r1 >= r2) goto L76
            java.lang.Object r0 = r3.get(r1)
            X.0EdT r0 = (X.C373240EdT) r0
            boolean r0 = r0.LIZLLL
            if (r0 != 0) goto L5b
            int r1 = r1 + 1
            goto L2f
        L3e:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0Edu r0 = r7.LJJLIIIJILLIZJL()
            java.util.List<X.0EdT> r3 = r0.LIZ
            int r2 = r3.size()
            r1 = 0
        L4c:
            if (r1 >= r2) goto L76
            java.lang.Object r0 = r3.get(r1)
            X.0EdT r0 = (X.C373240EdT) r0
            boolean r0 = r0.LIZLLL
            if (r0 != 0) goto L5b
            int r1 = r1 + 1
            goto L4c
        L5b:
            androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r5.L$0 = r7
            r5.label = r4
            java.lang.Object r1 = r7.LJJJJ(r0, r5)
            if (r1 != r6) goto L26
            return r6
        L68:
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3 r5 = new androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3
            r5.<init>(r8)
            goto L12
        L6e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L76:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ForEachGestureKt.LIZ(X.0EaF, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object LIZIZ(InterfaceC371230EaE interfaceC371230EaE, Function2<? super InterfaceC371240EaF, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objLJJL = interfaceC371230EaE.LJJL(new ForEachGestureKt$awaitEachGesture$2(continuation.getContext(), function2, null), continuation);
        if (objLJJL == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJJL;
        }
        return Unit.INSTANCE;
    }
}
