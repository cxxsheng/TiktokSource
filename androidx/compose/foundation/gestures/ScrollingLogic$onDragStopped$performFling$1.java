package androidx.compose.foundation.gestures;

import X.C371510Eag;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, l = {804, 807, 810}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
/* loaded from: classes54.dex */
public final class ScrollingLogic$onDragStopped$performFling$1 extends SuspendLambda implements Function2<C371510Eag, Continuation<? super C371510Eag>, Object> {
    public /* synthetic */ long J$0;
    public long J$1;
    public int label;
    public final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$onDragStopped$performFling$1(ScrollingLogic scrollingLogic, Continuation<? super ScrollingLogic$onDragStopped$performFling$1> continuation) {
        super(2, continuation);
        this.this$0 = scrollingLogic;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r5 = 3
            r7 = 2
            r1 = 1
            if (r0 == 0) goto L2a
            if (r0 == r1) goto L3e
            if (r0 == r7) goto L5a
            if (r0 != r5) goto L7a
            long r10 = r12.J$1
            long r2 = r12.J$0
            kotlin.ResultKt.throwOnFailure(r13)
        L18:
            X.0Eag r13 = (X.C371510Eag) r13
            long r0 = r13.LIZ
            long r0 = X.C371510Eag.LIZLLL(r10, r0)
            long r1 = X.C371510Eag.LIZLLL(r2, r0)
            X.0Eag r0 = new X.0Eag
            r0.<init>(r1)
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r13)
            long r2 = r12.J$0
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r12.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r0.LJFF
            r12.J$0 = r2
            r12.label = r1
            java.lang.Object r13 = r0.LIZIZ(r2, r12)
            if (r13 != r6) goto L43
            return r6
        L3e:
            long r2 = r12.J$0
            kotlin.ResultKt.throwOnFailure(r13)
        L43:
            X.0Eag r13 = (X.C371510Eag) r13
            long r0 = r13.LIZ
            long r0 = X.C371510Eag.LIZLLL(r2, r0)
            androidx.compose.foundation.gestures.ScrollingLogic r4 = r12.this$0
            r12.J$0 = r2
            r12.J$1 = r0
            r12.label = r7
            java.lang.Object r13 = r4.LIZIZ(r0, r12)
            if (r13 != r6) goto L61
            return r6
        L5a:
            long r0 = r12.J$1
            long r2 = r12.J$0
            kotlin.ResultKt.throwOnFailure(r13)
        L61:
            X.0Eag r13 = (X.C371510Eag) r13
            long r10 = r13.LIZ
            androidx.compose.foundation.gestures.ScrollingLogic r4 = r12.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r7 = r4.LJFF
            long r8 = X.C371510Eag.LIZLLL(r0, r10)
            r12.J$0 = r2
            r12.J$1 = r10
            r12.label = r5
            java.lang.Object r13 = r7.LIZ(r8, r10, r12)
            if (r13 != r6) goto L18
            return r6
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this.this$0, continuation);
        scrollingLogic$onDragStopped$performFling$1.J$0 = ((C371510Eag) obj).LIZ;
        return scrollingLogic$onDragStopped$performFling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(C371510Eag c371510Eag, Continuation<? super C371510Eag> continuation) {
        return m65invokesFctU(c371510Eag.LIZ, continuation);
    }

    /* renamed from: invoke-sF-c-tU, reason: not valid java name */
    public final Object m65invokesFctU(long j, Continuation<? super C371510Eag> continuation) {
        return ((BaseContinuationImpl) create(new C371510Eag(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
