package androidx.compose.foundation.text.selection;

import X.C372220Ebp;
import X.C372230Ebq;
import X.C373230EdS;
import X.C373240EdT;
import X.C373510Edu;
import X.C387180Ezx;
import X.InterfaceC387190Ezy;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import java.util.List;

/* loaded from: classes54.dex */
public final class SelectionGesturesKt {
    public static final boolean LIZIZ(C373510Edu c373510Edu) {
        List<C373240EdT> list = c373510Edu.LIZ;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).LJIIIIZZ != 2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004d -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.InterfaceC371240EaF r8, kotlin.coroutines.Continuation<? super X.C373510Edu> r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            if (r0 == 0) goto L50
            r7 = r9
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r7 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L50
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 1
            if (r0 == 0) goto L40
            if (r0 != r4) goto L57
            java.lang.Object r8 = r7.L$0
            X.0EaF r8 = (X.InterfaceC371240EaF) r8
            kotlin.ResultKt.throwOnFailure(r6)
        L26:
            X.0Edu r6 = (X.C373510Edu) r6
            java.util.List<X.0EdT> r3 = r6.LIZ
            int r2 = r3.size()
            r1 = 0
        L2f:
            if (r1 >= r2) goto L56
            java.lang.Object r0 = r3.get(r1)
            X.0EdT r0 = (X.C373240EdT) r0
            boolean r0 = X.C371320EaN.LIZ(r0)
            if (r0 == 0) goto L43
            int r1 = r1 + 1
            goto L2f
        L40:
            kotlin.ResultKt.throwOnFailure(r6)
        L43:
            androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r7.L$0 = r8
            r7.label = r4
            java.lang.Object r6 = r8.LJJJJ(r0, r7)
            if (r6 != r5) goto L26
            return r5
        L50:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r7 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            r7.<init>(r9)
            goto L12
        L56:
            return r6
        L57:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt.LIZ(X.0EaF, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final InterfaceC387190Ezy LIZLLL(C387180Ezx c387180Ezx, C372230Ebq c372230Ebq, C372220Ebp c372220Ebp) {
        SelectionGesturesKt$selectionGestureInput$1 selectionGesturesKt$selectionGestureInput$1 = new SelectionGesturesKt$selectionGestureInput$1(c372230Ebq, c372220Ebp, null);
        C373510Edu c373510Edu = C373230EdS.LIZ;
        SuspendPointerInputElement suspendPointerInputElement = new SuspendPointerInputElement(c372230Ebq, c372220Ebp, selectionGesturesKt$selectionGestureInput$1, 4);
        c387180Ezx.getClass();
        return suspendPointerInputElement;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae A[Catch: CancellationException -> 0x00d6, TryCatch #0 {CancellationException -> 0x00d6, blocks: (B:30:0x00a3, B:31:0x00a6, B:33:0x00ae, B:35:0x00ba, B:37:0x00c6, B:38:0x00c9, B:39:0x00cc, B:40:0x00d0, B:20:0x0063, B:21:0x0066, B:23:0x006a, B:27:0x0085, B:17:0x004a), top: B:46:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0 A[Catch: CancellationException -> 0x00d6, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x00d6, blocks: (B:30:0x00a3, B:31:0x00a6, B:33:0x00ae, B:35:0x00ba, B:37:0x00c6, B:38:0x00c9, B:39:0x00cc, B:40:0x00d0, B:20:0x0063, B:21:0x0066, B:23:0x006a, B:27:0x0085, B:17:0x004a), top: B:46:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJ(X.InterfaceC371240EaF r10, X.InterfaceC371340EaP r11, X.C373510Edu r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            boolean r0 = r13 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1
            if (r0 == 0) goto L2c
            r5 = r13
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1 r5 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2c
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r9 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 0
            r7 = 2
            r8 = 1
            if (r0 == 0) goto L47
            if (r0 == r8) goto L3a
            if (r0 != r7) goto L32
            java.lang.Object r11 = r5.L$1
            X.0EaP r11 = (X.InterfaceC371340EaP) r11
            java.lang.Object r10 = r5.L$0
            X.0EaF r10 = (X.InterfaceC371240EaF) r10
            goto La3
        L2c:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1 r5 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$1
            r5.<init>(r13)
            goto L12
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3a:
            java.lang.Object r2 = r5.L$2
            X.0EdT r2 = (X.C373240EdT) r2
            java.lang.Object r11 = r5.L$1
            X.0EaP r11 = (X.InterfaceC371340EaP) r11
            java.lang.Object r10 = r5.L$0
            X.0EaF r10 = (X.InterfaceC371240EaF) r10
            goto L63
        L47:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.List<X.0EdT> r0 = r12.LIZ     // Catch: java.util.concurrent.CancellationException -> Ld6
            java.lang.Object r2 = kotlin.collections.CollectionsKt.first(r0)     // Catch: java.util.concurrent.CancellationException -> Ld6
            X.0EdT r2 = (X.C373240EdT) r2     // Catch: java.util.concurrent.CancellationException -> Ld6
            long r0 = r2.LIZ     // Catch: java.util.concurrent.CancellationException -> Ld6
            r5.L$0 = r10     // Catch: java.util.concurrent.CancellationException -> Ld6
            r5.L$1 = r11     // Catch: java.util.concurrent.CancellationException -> Ld6
            r5.L$2 = r2     // Catch: java.util.concurrent.CancellationException -> Ld6
            r5.label = r8     // Catch: java.util.concurrent.CancellationException -> Ld6
            java.lang.Object r9 = androidx.compose.foundation.gestures.DragGestureDetectorKt.LIZIZ(r10, r0, r5)     // Catch: java.util.concurrent.CancellationException -> Ld6
            if (r9 != r6) goto L66
            return r6
        L63:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.util.concurrent.CancellationException -> Ld6
        L66:
            X.0EdT r9 = (X.C373240EdT) r9     // Catch: java.util.concurrent.CancellationException -> Ld6
            if (r9 == 0) goto Ld3
            long r2 = r2.LIZJ     // Catch: java.util.concurrent.CancellationException -> Ld6
            long r0 = r9.LIZJ     // Catch: java.util.concurrent.CancellationException -> Ld6
            long r0 = X.C0EYM.LJI(r2, r0)     // Catch: java.util.concurrent.CancellationException -> Ld6
            float r1 = X.C0EYM.LIZJ(r0)     // Catch: java.util.concurrent.CancellationException -> Ld6
            X.0EaY r0 = r10.getViewConfiguration()     // Catch: java.util.concurrent.CancellationException -> Ld6
            float r0 = r0.LIZJ()     // Catch: java.util.concurrent.CancellationException -> Ld6
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L83
            r8 = 0
        L83:
            if (r8 == 0) goto Ld3
            long r0 = r9.LIZJ     // Catch: java.util.concurrent.CancellationException -> Ld6
            r11.LIZIZ(r0)     // Catch: java.util.concurrent.CancellationException -> Ld6
            long r0 = r9.LIZ     // Catch: java.util.concurrent.CancellationException -> Ld6
            kotlin.jvm.internal.ALambdaS892S0100000_8 r3 = new kotlin.jvm.internal.ALambdaS892S0100000_8     // Catch: java.util.concurrent.CancellationException -> Ld6
            r2 = 45
            r3.<init>(r11, r2)     // Catch: java.util.concurrent.CancellationException -> Ld6
            r5.L$0 = r10     // Catch: java.util.concurrent.CancellationException -> Ld6
            r5.L$1 = r11     // Catch: java.util.concurrent.CancellationException -> Ld6
            r2 = 0
            r5.L$2 = r2     // Catch: java.util.concurrent.CancellationException -> Ld6
            r5.label = r7     // Catch: java.util.concurrent.CancellationException -> Ld6
            java.lang.Object r9 = androidx.compose.foundation.gestures.DragGestureDetectorKt.LIZJ(r10, r0, r3, r5)     // Catch: java.util.concurrent.CancellationException -> Ld6
            if (r9 != r6) goto La6
            return r6
        La3:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.util.concurrent.CancellationException -> Ld6
        La6:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.util.concurrent.CancellationException -> Ld6
            boolean r0 = r9.booleanValue()     // Catch: java.util.concurrent.CancellationException -> Ld6
            if (r0 == 0) goto Ld0
            X.0Edu r0 = r10.LJJLIIIJILLIZJL()     // Catch: java.util.concurrent.CancellationException -> Ld6
            java.util.List<X.0EdT> r3 = r0.LIZ     // Catch: java.util.concurrent.CancellationException -> Ld6
            int r2 = r3.size()     // Catch: java.util.concurrent.CancellationException -> Ld6
        Lb8:
            if (r4 >= r2) goto Lcc
            java.lang.Object r1 = r3.get(r4)     // Catch: java.util.concurrent.CancellationException -> Ld6
            X.0EdT r1 = (X.C373240EdT) r1     // Catch: java.util.concurrent.CancellationException -> Ld6
            boolean r0 = X.C371320EaN.LIZIZ(r1)     // Catch: java.util.concurrent.CancellationException -> Ld6
            if (r0 == 0) goto Lc9
            r1.LIZ()     // Catch: java.util.concurrent.CancellationException -> Ld6
        Lc9:
            int r4 = r4 + 1
            goto Lb8
        Lcc:
            r11.onStop()     // Catch: java.util.concurrent.CancellationException -> Ld6
            goto Ld3
        Ld0:
            r11.onCancel()     // Catch: java.util.concurrent.CancellationException -> Ld6
        Ld3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld6:
            r0 = move-exception
            r11.onCancel()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt.LJ(X.0EaF, X.0EaP, X.0Edu, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(X.InterfaceC371240EaF r12, X.InterfaceC371350EaQ r13, X.C371270EaI r14, X.C373510Edu r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt.LIZJ(X.0EaF, X.0EaQ, X.0EaI, X.0Edu, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
