package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0EdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373110EdG {
    public final Function0<C370530EXw> LIZ;
    public final CancellableContinuation<Unit> LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r4 = this;
            kotlinx.coroutines.CancellableContinuation<kotlin.Unit> r0 = r4.LIZIZ
            kotlin.coroutines.CoroutineContext r1 = r0.getContext()
            kotlinx.coroutines.CoroutineName$Key r0 = kotlinx.coroutines.CoroutineName.Key
            kotlin.coroutines.CoroutineContext$Element r0 = r1.get(r0)
            kotlinx.coroutines.CoroutineName r0 = (kotlinx.coroutines.CoroutineName) r0
            if (r0 == 0) goto L70
            java.lang.String r3 = r0.getName()
        L14:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Request@"
            r2.<init>(r0)
            int r1 = r4.hashCode()
            r0 = 16
            kotlin.text.CharsKt.checkRadix(r0)
            java.lang.String r1 = java.lang.Integer.toString(r1, r0)
            java.lang.String r0 = "toString(this, checkRadix(radix))"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.append(r1)
            if (r3 == 0) goto L49
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 91
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "]("
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L4b
        L49:
            java.lang.String r0 = "("
        L4b:
            r2.append(r0)
            java.lang.String r0 = "currentBounds()="
            r2.append(r0)
            kotlin.jvm.functions.Function0<X.0EXw> r0 = r4.LIZ
            java.lang.Object r0 = r0.invoke()
            r2.append(r0)
            java.lang.String r0 = ", continuation="
            r2.append(r0)
            kotlinx.coroutines.CancellableContinuation<kotlin.Unit> r0 = r4.LIZIZ
            r2.append(r0)
            r0 = 41
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
        L70:
            r3 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C373110EdG.toString():java.lang.String");
    }

    public C373110EdG(Function0 function0, CancellableContinuationImpl cancellableContinuationImpl) {
        this.LIZ = function0;
        this.LIZIZ = cancellableContinuationImpl;
    }
}
