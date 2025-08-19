package com.bytedance.android.formatimpl.feed;

import X.C0LPT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.formatimpl.feed.FormatLiveCloudPlayComponent$handleRefreshResult$1", f = "FormatLiveCloudPlayComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FormatLiveCloudPlayComponent$handleRefreshResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $list;
    public int label;
    public final /* synthetic */ FormatLiveCloudPlayComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FormatLiveCloudPlayComponent$handleRefreshResult$1(FormatLiveCloudPlayComponent formatLiveCloudPlayComponent, List<? extends Aweme> list, Continuation<? super FormatLiveCloudPlayComponent$handleRefreshResult$1> continuation) {
        super(2, continuation);
        this.this$0 = formatLiveCloudPlayComponent;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormatLiveCloudPlayComponent$handleRefreshResult$1(this.this$0, this.$list, continuation);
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
            FeedParam feedParamP = this.this$0.a.getFeedParamP();
            if (Intrinsics.areEqual(feedParamP.getEventType(), "homepage_hot") && feedParamP.getPageType() == 0) {
                FormatLiveCloudPlayComponent formatLiveCloudPlayComponent = this.this$0;
                if (!formatLiveCloudPlayComponent.l) {
                    formatLiveCloudPlayComponent.f5366m.clear();
                    this.this$0.f5366m.addAll(this.$list);
                    return Unit.INSTANCE;
                }
                C0LPT c0lpt = formatLiveCloudPlayComponent.k;
                if (c0lpt != null) {
                    c0lpt.LJJIIZ();
                }
                this.this$0.LJLIL(this.$list);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
