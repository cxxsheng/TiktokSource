package X;

import android.content.Context;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* renamed from: X.09H0, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09H0<T> implements FlowCollector {
    public final /* synthetic */ Context a;

    public C09H0(Context context) {
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$3$emit$1
            if (r0 == 0) goto L23
            r6 = r8
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$3$emit$1 r6 = (com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$3$emit$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L23
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L36
            if (r0 == r2) goto L31
            if (r0 != r3) goto L29
            goto L5f
        L23:
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$3$emit$1 r6 = new com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$3$emit$1
            r6.<init>(r7, r8)
            goto L12
        L29:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L31:
            java.lang.Object r1 = r6.L$0
            android.content.Context r1 = (android.content.Context) r1
            goto L4b
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            android.content.Context r1 = r7.a
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper.LIZ     // Catch: java.lang.Throwable -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L70
            r6.L$0 = r1     // Catch: java.lang.Throwable -> L70
            r6.label = r2     // Catch: java.lang.Throwable -> L70
            java.lang.Object r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper.LIZJ(r1, r6)     // Catch: java.lang.Throwable -> L70
            if (r0 != r4) goto L4e
            return r4
        L4b:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L70
        L4e:
            com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper.LIZ     // Catch: java.lang.Throwable -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L70
            r0 = 0
            r6.L$0 = r0     // Catch: java.lang.Throwable -> L70
            r6.label = r3     // Catch: java.lang.Throwable -> L70
            java.lang.Object r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper.LIZLLL(r1, r6)     // Catch: java.lang.Throwable -> L70
            if (r0 != r4) goto L62
            return r4
        L5f:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L70
        L62:
            X.0KsT r0 = new X.0KsT     // Catch: java.lang.Throwable -> L70
            r0.<init>()     // Catch: java.lang.Throwable -> L70
            X.C535420KsT.LIZ(r0)     // Catch: java.lang.Throwable -> L70
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L70
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L70
            goto L83
        L70:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.mem1.dat.pas.agg.ILAPreAggregateHelper$runExtraTaskIfNeed$1$3"
            java.lang.String r2 = "emit"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L83:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L8c
            X.C1387700m6f.LJFF(r0)
        L8c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09H0.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return LIZ(continuation);
    }
}
