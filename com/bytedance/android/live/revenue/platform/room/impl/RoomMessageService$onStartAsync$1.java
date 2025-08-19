package com.bytedance.android.live.revenue.platform.room.impl;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService", f = "RoomMessageService.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "onStartAsync", n = {"this"}, s = {"L$0"})
/* loaded from: classes27.dex */
public final class RoomMessageService$onStartAsync$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RoomMessageService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomMessageService$onStartAsync$1(RoomMessageService roomMessageService, Continuation<? super RoomMessageService$onStartAsync$1> continuation) {
        super(continuation);
        this.this$0 = roomMessageService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
