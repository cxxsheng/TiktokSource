package androidx.compose.foundation.relocation;

import X.C372180Ebl;
import X.C392820FLp;
import X.InterfaceC372200Ebn;

/* loaded from: classes54.dex */
public final class BringIntoViewRequesterImpl implements InterfaceC372200Ebn {
    public final C392820FLp<C372180Ebl> LIZ = new C392820FLp<>(new C372180Ebl[16]);

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r10 < r6) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002e, code lost:
    
        if (kotlin.Unit.INSTANCE == r9) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C370530EXw r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            if (r0 == 0) goto L7a
            r8 = r13
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r8 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7a
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r1 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 1
            if (r0 == 0) goto L35
            if (r0 != r7) goto L80
            int r10 = r8.I$1
            int r6 = r8.I$0
            java.lang.Object r5 = r8.L$1
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            java.lang.Object r12 = r8.L$0
            X.0EXw r12 = (X.C370530EXw) r12
            kotlin.ResultKt.throwOnFailure(r1)
        L2e:
            int r10 = r10 + 1
            if (r10 < r6) goto L41
        L32:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L35:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0FLp<X.0Ebl> r0 = r11.LIZ
            int r6 = r0.c
            if (r6 <= 0) goto L32
            T[] r5 = r0.a
            r10 = 0
        L41:
            r4 = r5[r10]
            X.0Ebl r4 = (X.C372180Ebl) r4
            r8.L$0 = r12
            r8.L$1 = r5
            r8.I$0 = r6
            r8.I$1 = r10
            r8.label = r7
            r4.getClass()
            X.0Eba<X.0EbQ> r0 = androidx.compose.foundation.relocation.BringIntoViewKt.LIZ
            java.lang.Object r3 = X.C390070FBa.LIZ(r4, r0)
            X.0EbQ r3 = (X.InterfaceC371970EbQ) r3
            if (r3 != 0) goto L5e
            X.0EbS r3 = r4.n
        L5e:
            X.0Ebo r2 = r4.LLFF()
            if (r2 == 0) goto L77
            kotlin.jvm.internal.ALambdaS533S0200000_8 r1 = new kotlin.jvm.internal.ALambdaS533S0200000_8
            r0 = 4
            r1.<init>(r12, r4, r0)
            java.lang.Object r1 = r3.LJJLIIIIJ(r2, r1, r8)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L77
        L74:
            if (r1 != r9) goto L2e
            return r9
        L77:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L74
        L7a:
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r8 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            r8.<init>(r11, r13)
            goto L12
        L80:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.LIZ(X.0EXw, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
