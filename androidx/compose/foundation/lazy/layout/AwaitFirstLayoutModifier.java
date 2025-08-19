package androidx.compose.foundation.lazy.layout;

import X.C0F0A;
import X.C387070Ezm;
import X.InterfaceC387190Ezy;
import X.InterfaceC390450FCm;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public final class AwaitFirstLayoutModifier implements InterfaceC390450FCm {
    public boolean LIZIZ;
    public SafeContinuation LIZJ;

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return C0F0A.LIZ(this, interfaceC387190Ezy);
    }

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ boolean LJIJI(Function1 function1) {
        return C387070Ezm.LIZ(this, function1);
    }

    @Override // X.InterfaceC390450FCm
    public final void LJIILL() {
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            SafeContinuation safeContinuation = this.LIZJ;
            if (safeContinuation != null) {
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                safeContinuation.resumeWith(unit);
            }
            this.LIZJ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier$waitForFirstLayout$1
            if (r0 == 0) goto L5d
            r5 = r7
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier$waitForFirstLayout$1 r5 = (androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier$waitForFirstLayout$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5d
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L63
            java.lang.Object r2 = r5.L$1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            if (r2 == 0) goto L30
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.Result.m1866constructorimpl(r0)
            r2.resumeWith(r0)
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            boolean r0 = r6.LIZIZ
            if (r0 != 0) goto L30
            kotlin.coroutines.SafeContinuation r2 = r6.LIZJ
            r5.L$0 = r6
            r5.L$1 = r2
            r5.label = r1
            kotlin.coroutines.SafeContinuation r1 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r1.<init>(r0)
            r6.LIZJ = r1
            java.lang.Object r1 = r1.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L5a
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L5a:
            if (r1 != r3) goto L26
            return r3
        L5d:
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier$waitForFirstLayout$1 r5 = new androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier$waitForFirstLayout$1
            r5.<init>(r6, r7)
            goto L12
        L63:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier.LJIILJJIL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC387190Ezy
    public final Object LJFF(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }
}
