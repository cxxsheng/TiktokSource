package androidx.compose.ui.input.nestedscroll;

import X.InterfaceC372140Ebh;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class NestedScrollDispatcher {
    public InterfaceC372140Ebh LIZ;
    public Function0<? extends CoroutineScope> LIZIZ = new ALambdaS839S0100000_8(this, 41);
    public CoroutineScope LIZJ;

    public final NestedScrollNode LIZJ() {
        InterfaceC372140Ebh interfaceC372140Ebh = this.LIZ;
        if (interfaceC372140Ebh != null) {
            return (NestedScrollNode) interfaceC372140Ebh.LJLJJLL(NestedScrollNodeKt.LIZ);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(long r6, kotlin.coroutines.Continuation<? super X.C371510Eag> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1
            if (r0 == 0) goto L41
            r4 = r8
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1 r4 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L41
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2c
            if (r0 != r1) goto L47
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.0Eag r3 = (X.C371510Eag) r3
            long r1 = r3.LIZ
        L26:
            X.0Eag r0 = new X.0Eag
            r0.<init>(r1)
            return r0
        L2c:
            kotlin.ResultKt.throwOnFailure(r3)
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r0 = r5.LIZJ()
            if (r0 == 0) goto L3e
            r4.label = r1
            java.lang.Object r3 = r0.LJLIL(r6, r4)
            if (r3 != r2) goto L22
            return r2
        L3e:
            long r1 = X.C371510Eag.LIZIZ
            goto L26
        L41:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1 r4 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1
            r4.<init>(r5, r8)
            goto L12
        L47:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.LIZIZ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(long r10, long r12, kotlin.coroutines.Continuation<? super X.C371510Eag> r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1
            if (r0 == 0) goto L43
            r8 = r14
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1 r8 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L43
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r3 = r8.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r0 = 1
            if (r1 == 0) goto L2c
            if (r1 != r0) goto L49
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.0Eag r3 = (X.C371510Eag) r3
            long r1 = r3.LIZ
        L26:
            X.0Eag r0 = new X.0Eag
            r0.<init>(r1)
            return r0
        L2c:
            kotlin.ResultKt.throwOnFailure(r3)
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r3 = r9.LIZJ()
            if (r3 == 0) goto L40
            r8.label = r0
            r6 = r12
            r4 = r10
            java.lang.Object r3 = r3.LJLJJL(r4, r6, r8)
            if (r3 != r2) goto L22
            return r2
        L40:
            long r1 = X.C371510Eag.LIZIZ
            goto L26
        L43:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1 r8 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1
            r8.<init>(r9, r14)
            goto L12
        L49:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.LIZ(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
