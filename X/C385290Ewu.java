package X;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: X.0Ewu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385290Ewu {
    public static final C385320Ewx LIZ = new Object() { // from class: X.0Ewx
    };

    public static final CoroutineScope LJFF(EmptyCoroutineContext emptyCoroutineContext, C0F5S c0f5s) {
        Job.Key key = Job.Key;
        if (emptyCoroutineContext.get(key) == null) {
            CoroutineContext coroutineContextLJJIIZI = c0f5s.LJJIIZI();
            return CoroutineScopeKt.CoroutineScope(coroutineContextLJJIIZI.plus(JobKt.Job((Job) coroutineContextLJJIIZI.get(key))).plus(emptyCoroutineContext));
        }
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        completableJobJob$default.completeExceptionally(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return CoroutineScopeKt.CoroutineScope(completableJobJob$default);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(java.lang.Object r1, kotlin.jvm.functions.Function1 r2, X.C0F5S r3) {
        /*
            r0 = -1371986847(0xffffffffae392461, float:-4.209644E-11)
            r3.LJIILJJIL(r0)
            r0 = 1157296644(0x44faf204, float:2007.563)
            r3.LJIILJJIL(r0)
            boolean r0 = r3.LJIIJJI(r1)
            java.lang.Object r1 = r3.LJII()
            if (r0 != 0) goto L1f
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L27
        L1f:
            X.0Ewv r0 = new X.0Ewv
            r0.<init>(r2)
            r3.LJIILIIL(r0)
        L27:
            r3.LJJIJIIJI()
            r3.LJJIJIIJI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C385290Ewu.LIZIZ(java.lang.Object, kotlin.jvm.functions.Function1, X.0F5S):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(java.lang.Object r3, kotlin.jvm.functions.Function2 r4, X.C0F5S r5) {
        /*
            r0 = 1179185413(0x4648f105, float:12860.255)
            r5.LJIILJJIL(r0)
            kotlin.coroutines.CoroutineContext r2 = r5.LJJIIZI()
            r0 = 1157296644(0x44faf204, float:2007.563)
            r5.LJIILJJIL(r0)
            boolean r0 = r5.LJIIJJI(r3)
            java.lang.Object r1 = r5.LJII()
            if (r0 != 0) goto L23
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L2b
        L23:
            X.0EdW r0 = new X.0EdW
            r0.<init>(r2, r4)
            r5.LJIILIIL(r0)
        L2b:
            r5.LJJIJIIJI()
            r5.LJJIJIIJI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C385290Ewu.LIZLLL(java.lang.Object, kotlin.jvm.functions.Function2, X.0F5S):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJ(java.lang.Object[] r6, kotlin.jvm.functions.Function2 r7, X.C0F5S r8) {
        /*
            r0 = -139560008(0xfffffffff7ae7bb8, float:-7.0778826E33)
            r8.LJIILJJIL(r0)
            kotlin.coroutines.CoroutineContext r5 = r8.LJJIIZI()
            int r0 = r6.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r6, r0)
            r0 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r8.LJIILJJIL(r0)
            int r3 = r4.length
            r1 = 0
            r2 = 0
        L18:
            if (r1 >= r3) goto L24
            r0 = r4[r1]
            boolean r0 = r8.LJIIJJI(r0)
            r2 = r2 | r0
            int r1 = r1 + 1
            goto L18
        L24:
            java.lang.Object r1 = r8.LJII()
            if (r2 != 0) goto L33
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L3b
        L33:
            X.0EdW r0 = new X.0EdW
            r0.<init>(r5, r7)
            r8.LJIILIIL(r0)
        L3b:
            r8.LJJIJIIJI()
            r8.LJJIJIIJI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C385290Ewu.LJ(java.lang.Object[], kotlin.jvm.functions.Function2, X.0F5S):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.lang.Object r2, java.lang.Object r3, kotlin.jvm.functions.Function1 r4, X.C0F5S r5) {
        /*
            r0 = 1429097729(0x552e4d01, float:1.19778595E13)
            r5.LJIILJJIL(r0)
            r0 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r5.LJIILJJIL(r0)
            boolean r2 = r5.LJIIJJI(r2)
            boolean r0 = r5.LJIIJJI(r3)
            r2 = r2 | r0
            java.lang.Object r1 = r5.LJII()
            if (r2 != 0) goto L24
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L2c
        L24:
            X.0Ewv r0 = new X.0Ewv
            r0.<init>(r4)
            r5.LJIILIIL(r0)
        L2c:
            r5.LJJIJIIJI()
            r5.LJJIJIIJI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C385290Ewu.LIZ(java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function1, X.0F5S):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(java.lang.Object r4, java.lang.Object r5, kotlin.jvm.functions.Function2 r6, X.C0F5S r7) {
        /*
            r0 = 590241125(0x232e5d65, float:9.452336E-18)
            r7.LJIILJJIL(r0)
            kotlin.coroutines.CoroutineContext r3 = r7.LJJIIZI()
            r0 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r7.LJIILJJIL(r0)
            boolean r2 = r7.LJIIJJI(r4)
            boolean r0 = r7.LJIIJJI(r5)
            r2 = r2 | r0
            java.lang.Object r1 = r7.LJII()
            if (r2 != 0) goto L28
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L30
        L28:
            X.0EdW r0 = new X.0EdW
            r0.<init>(r3, r6)
            r7.LJIILIIL(r0)
        L30:
            r7.LJJIJIIJI()
            r7.LJJIJIIJI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C385290Ewu.LIZJ(java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function2, X.0F5S):void");
    }
}
