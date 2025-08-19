package com.bytedance.android.livesdk.livecommerce.actionrecord.consumer;

import X.C1878950yt0;
import X.C1878960yt1;
import X.C625110OXa;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.actionrecord.consumer.TrackerConsumer$receive$1", f = "TrackerConsumer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class TrackerConsumer$receive$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1878960yt1 $event;
    public int label;
    public final /* synthetic */ TrackerConsumer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackerConsumer$receive$1(TrackerConsumer trackerConsumer, C1878960yt1 c1878960yt1, Continuation<? super TrackerConsumer$receive$1> continuation) {
        super(2, continuation);
        this.this$0 = trackerConsumer;
        this.$event = c1878960yt1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrackerConsumer$receive$1(this.this$0, this.$event, continuation);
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
            try {
                TrackerConsumer trackerConsumer = this.this$0;
                C1878960yt1 c1878960yt1 = this.$event;
                trackerConsumer.getClass();
                Map mapLIZ = C1878950yt0.LIZ(c1878960yt1);
                Map<String, String> map = this.this$0.LIZ;
                if (map != null) {
                    mapLIZ.putAll(map);
                }
                mapLIZ.putAll(this.$event.LJFF);
                if (ECLiveABUtils.INSTANCE.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
                    C625110OXa.LIZLLL(this.$event.LIZ, "c0.d0", PageFinder.via(ControllerCenter.LIZLLL(null, null).LJJIJL()), mapLIZ);
                } else {
                    C625110OXa.LJ(this.$event.LIZ, mapLIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.act5.con37.TrackerConsumer$receive$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
