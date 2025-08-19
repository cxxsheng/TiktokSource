package com.bytedance.android.livesdk.livecommerce.actionrecord.consumer;

import X.C1878950yt0;
import X.C1878960yt1;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.actionrecord.event.EventType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.actionrecord.consumer.LoggerConsumer$receive$1", f = "LoggerConsumer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class LoggerConsumer$receive$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1878960yt1 $event;
    public int label;
    public final /* synthetic */ LoggerConsumer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggerConsumer$receive$1(LoggerConsumer loggerConsumer, C1878960yt1 c1878960yt1, Continuation<? super LoggerConsumer$receive$1> continuation) {
        super(2, continuation);
        this.this$0 = loggerConsumer;
        this.$event = c1878960yt1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoggerConsumer$receive$1(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LoggerConsumer loggerConsumer = this.this$0;
            C1878960yt1 c1878960yt1 = this.$event;
            loggerConsumer.getClass();
            Map mapLIZ = C1878950yt0.LIZ(c1878960yt1);
            Map<String, String> map = this.this$0.LIZ;
            if (map != null) {
                mapLIZ.putAll(map);
            }
            mapLIZ.putAll(this.$event.LJFF);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EventName: ");
            sb.append(this.$event.LIZ);
            sb.append(", Type: ");
            sb.append(this.$event.LIZIZ);
            sb.append(", Params: ");
            sb.append(mapLIZ);
            String strRelease = StringBuilderCache.release(sb);
            if (this.$event.LIZIZ == EventType.RATE_FAILURE) {
                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ActionRecordServiceImpl"), strRelease, null, 2, null);
            } else {
                ECLogService.INSTANCE.tag("ActionRecordServiceImpl").i(strRelease);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
