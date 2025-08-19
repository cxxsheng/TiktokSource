package com.bytedance.android.live.effect.avadjust;

import X.C1434470nK6;
import X.InterfaceC1434860nKj;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.effect.avadjust.LiveColorAdjustHelper$loadAvAdjustData$listener$1$onSyncStickersSuccess$1", f = "LiveColorAdjustHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes25.dex */
public final class LiveColorAdjustHelper$loadAvAdjustData$listener$1$onSyncStickersSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1434860nKj $callback;
    public final /* synthetic */ EffectChannelResponse $effectCategoryResponseList;
    public int label;
    public final /* synthetic */ C1434470nK6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveColorAdjustHelper$loadAvAdjustData$listener$1$onSyncStickersSuccess$1(C1434470nK6 c1434470nK6, EffectChannelResponse effectChannelResponse, InterfaceC1434860nKj interfaceC1434860nKj, Continuation<? super LiveColorAdjustHelper$loadAvAdjustData$listener$1$onSyncStickersSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = c1434470nK6;
        this.$effectCategoryResponseList = effectChannelResponse;
        this.$callback = interfaceC1434860nKj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveColorAdjustHelper$loadAvAdjustData$listener$1$onSyncStickersSuccess$1(this.this$0, this.$effectCategoryResponseList, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fa A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.avadjust.LiveColorAdjustHelper$loadAvAdjustData$listener$1$onSyncStickersSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
