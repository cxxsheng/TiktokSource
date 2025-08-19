package com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video;

import X.C1878740ysf;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI$onViewCreated$2$2", f = "FormatLiveVideoContentPlayerUI.kt", i = {0, 1}, l = {317, NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes32.dex */
public final class FormatLiveVideoContentPlayerUI$onViewCreated$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1878740ysf $state;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ FormatLiveVideoContentPlayerUI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveVideoContentPlayerUI$onViewCreated$2$2(FormatLiveVideoContentPlayerUI formatLiveVideoContentPlayerUI, C1878740ysf c1878740ysf, Continuation<? super FormatLiveVideoContentPlayerUI$onViewCreated$2$2> continuation) {
        super(2, continuation);
        this.this$0 = formatLiveVideoContentPlayerUI;
        this.$state = c1878740ysf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormatLiveVideoContentPlayerUI$onViewCreated$2$2(this.this$0, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075 A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:16:0x0061, B:17:0x0064, B:19:0x0075, B:21:0x007c), top: B:29:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #0 {all -> 0x008a, blocks: (B:16:0x0061, B:17:0x0064, B:19:0x0075, B:21:0x007c), top: B:29:0x0061 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r0 = 1
            r5 = 0
            if (r1 == 0) goto L34
            if (r1 == r0) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r3 = r8.L$2
            X.0ysf r3 = (X.C1878740ysf) r3
            java.lang.Object r6 = r8.L$1
            com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI r6 = (com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI) r6
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            goto L61
        L1c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L24:
            java.lang.Object r3 = r8.L$2
            X.0ysf r3 = (X.C1878740ysf) r3
            java.lang.Object r6 = r8.L$1
            com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI r6 = (com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI) r6
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4c
        L34:
            kotlin.ResultKt.throwOnFailure(r9)
            com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI r6 = r8.this$0
            kotlinx.coroutines.sync.Mutex r4 = r6.mutex
            X.0ysf r3 = r8.$state
            r8.L$0 = r4
            r8.L$1 = r6
            r8.L$2 = r3
            r8.label = r0
            java.lang.Object r0 = r4.lock(r5, r8)
            if (r0 != r7) goto L4c
            return r7
        L4c:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = com.bytedance.android.format.utils.FormatUtil.LIZ     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.live.core.widget.HSImageView r1 = r6.bottomImageView     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = r3.b     // Catch: java.lang.Throwable -> L8c
            r8.L$0 = r4     // Catch: java.lang.Throwable -> L8c
            r8.L$1 = r6     // Catch: java.lang.Throwable -> L8c
            r8.L$2 = r3     // Catch: java.lang.Throwable -> L8c
            r8.label = r2     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r9 = com.bytedance.android.format.utils.FormatUtil.LJIILJJIL(r1, r0, r8)     // Catch: java.lang.Throwable -> L8c
            if (r9 != r7) goto L64
            return r7
        L61:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L8a
        L64:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L8a
            boolean r2 = r9.booleanValue()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = r3.b     // Catch: java.lang.Throwable -> L8a
            r6.mobBackgroundShow(r0)     // Catch: java.lang.Throwable -> L8a
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveErrorLogic r1 = r6.getErrorLogic()     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto L7a
            com.bytedance.android.format.live.model.FormatLiveErrorStatus r0 = com.bytedance.android.format.live.model.FormatLiveErrorStatus.NORMAL     // Catch: java.lang.Throwable -> L8a
            r1.LJIJ(r0)     // Catch: java.lang.Throwable -> L8a
        L7a:
            if (r2 != 0) goto L84
            com.bytedance.android.live.core.widget.HSImageView r1 = r6.bottomImageView     // Catch: java.lang.Throwable -> L8a
            r0 = 2131239042(0x7f082082, float:1.809438E38)
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIIJJI(r1, r0)     // Catch: java.lang.Throwable -> L8a
        L84:
            r4.unlock(r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8a:
            r0 = move-exception
            goto L8d
        L8c:
            r0 = move-exception
        L8d:
            r4.unlock(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI$onViewCreated$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
