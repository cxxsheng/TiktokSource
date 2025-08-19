package X;

import com.GlobalProxyLancet;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: X.09FG, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C09FG<P, R> {
    public final CoroutineDispatcher LIZ;

    public abstract Object LIZ(P p, Continuation<? super R> continuation);

    public C09FG() {
        CoroutineDispatcher coroutineDispatcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.LIZ = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C2383509Fm r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.bytedance.ies.ugc.aha.util.coroutines.UseCase$invoke$1
            if (r0 == 0) goto L20
            r5 = r8
            com.bytedance.ies.ugc.aha.util.coroutines.UseCase$invoke$1 r5 = (com.bytedance.ies.ugc.aha.util.coroutines.UseCase$invoke$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L2e
            if (r0 != r3) goto L26
            goto L42
        L20:
            com.bytedance.ies.ugc.aha.util.coroutines.UseCase$invoke$1 r5 = new com.bytedance.ies.ugc.aha.util.coroutines.UseCase$invoke$1
            r5.<init>(r6, r8)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = r6.LIZ     // Catch: java.lang.Throwable -> L48
            com.bytedance.ies.ugc.aha.util.coroutines.UseCase$invoke$2 r1 = new com.bytedance.ies.ugc.aha.util.coroutines.UseCase$invoke$2     // Catch: java.lang.Throwable -> L48
            r0 = 0
            r1.<init>(r6, r7, r0)     // Catch: java.lang.Throwable -> L48
            r5.label = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)     // Catch: java.lang.Throwable -> L48
            if (r1 != r4) goto L45
            return r4
        L42:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L48
        L45:
            X.09I5 r1 = (X.C09I5) r1     // Catch: java.lang.Throwable -> L48
            return r1
        L48:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.ah.uti.coroutines.use39"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            boolean r0 = r4 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto L62
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>(r4)
            X.09IA r1 = X.C09IB.LIZ(r0)
            return r1
        L62:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09FG.LIZIZ(X.09Fm, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
