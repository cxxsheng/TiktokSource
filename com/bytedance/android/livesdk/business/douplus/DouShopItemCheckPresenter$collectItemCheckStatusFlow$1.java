package com.bytedance.android.livesdk.business.douplus;

import X.C0EYQ;
import android.net.Uri;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.bytedance.android.livesdk.business.douplus.DouShopItemCheckPresenter$collectItemCheckStatusFlow$1", f = "DouShopItemCheckPresenter.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DouShopItemCheckPresenter$collectItemCheckStatusFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<String, Unit> $callback;
    public final /* synthetic */ boolean $isAnchor;
    public final /* synthetic */ Room $room;
    public final /* synthetic */ String $secAnchorId;
    public int label;
    public final /* synthetic */ DouShopItemCheckPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DouShopItemCheckPresenter$collectItemCheckStatusFlow$1(DouShopItemCheckPresenter douShopItemCheckPresenter, Room room, boolean z, Function1<? super String, Unit> function1, String str, Continuation<? super DouShopItemCheckPresenter$collectItemCheckStatusFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = douShopItemCheckPresenter;
        this.$room = room;
        this.$isAnchor = z;
        this.$callback = function1;
        this.$secAnchorId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DouShopItemCheckPresenter$collectItemCheckStatusFlow$1(this.this$0, this.$room, this.$isAnchor, this.$callback, this.$secAnchorId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final DouShopItemCheckPresenter douShopItemCheckPresenter = this.this$0;
            MutableStateFlow<C0EYQ> mutableStateFlow = douShopItemCheckPresenter.LIZ;
            final Room room = this.$room;
            final boolean z = this.$isAnchor;
            final Function1<String, Unit> function1 = this.$callback;
            final String str = this.$secAnchorId;
            FlowCollector<? super C0EYQ> flowCollector = new FlowCollector() { // from class: X.0Edi
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String idStr;
                    String str2;
                    C0EYQ c0eyq = (C0EYQ) obj2;
                    if (c0eyq instanceof C0EYP) {
                        Uri.Builder builderBuildUpon = Uri.parse(((C0EYP) c0eyq).LIZ).buildUpon();
                        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("utm_source", "qianchuan-origin-entrance").appendQueryParameter("utm_medium", "douyin").appendQueryParameter("utm_campaign", "dou-live-more");
                        Room room2 = room;
                        if (room2 != null) {
                            idStr = room2.getIdStr();
                        } else {
                            idStr = null;
                        }
                        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("room_id", idStr);
                        if (z) {
                            str2 = "tool_panel";
                        } else {
                            str2 = "share_panel";
                        }
                        builderAppendQueryParameter2.appendQueryParameter("entrance_type", str2);
                        if (z) {
                            builderBuildUpon.appendQueryParameter("utm_term", "dou-live-more-zhubo");
                        }
                        Function1<String, Unit> function12 = function1;
                        String string = builderBuildUpon.build().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        function12.invoke(string);
                    } else if (c0eyq instanceof C0EYO) {
                        douShopItemCheckPresenter.LIZIZ(str);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
