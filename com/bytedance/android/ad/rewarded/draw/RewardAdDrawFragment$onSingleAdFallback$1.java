package com.bytedance.android.ad.rewarded.draw;

import X.AbstractC21459318rk;
import X.C21458518rc;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ad.rewarded.draw.RewardAdDrawFragment$onSingleAdFallback$1", f = "RewardAdDrawFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class RewardAdDrawFragment$onSingleAdFallback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $position;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ RewardAdDrawFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardAdDrawFragment$onSingleAdFallback$1(RewardAdDrawFragment rewardAdDrawFragment, int i, Continuation<? super RewardAdDrawFragment$onSingleAdFallback$1> continuation) {
        super(2, continuation);
        this.this$0 = rewardAdDrawFragment;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RewardAdDrawFragment$onSingleAdFallback$1 rewardAdDrawFragment$onSingleAdFallback$1 = new RewardAdDrawFragment$onSingleAdFallback$1(this.this$0, this.$position, continuation);
        rewardAdDrawFragment$onSingleAdFallback$1.L$0 = obj;
        return rewardAdDrawFragment$onSingleAdFallback$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.ad.rewarded.draw.RewardAdDrawFragment$onSingleAdFallback$1$2", f = "RewardAdDrawFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.rewarded.draw.RewardAdDrawFragment$onSingleAdFallback$1$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ RewardAdDrawFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RewardAdDrawFragment rewardAdDrawFragment, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = rewardAdDrawFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                RecyclerView.Adapter adapter = this.this$0.xV().getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final int adIndex;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            VideoCacheModel videoCacheModel = this.this$0.c;
            if (videoCacheModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                videoCacheModel = null;
            }
            VideoAd videoAdRemoveVideoAd = videoCacheModel.removeVideoAd(this.$position);
            if (videoAdRemoveVideoAd != null) {
                RewardAdDrawFragment rewardAdDrawFragment = this.this$0;
                rewardAdDrawFragment.f5256m.remove(videoAdRemoveVideoAd);
                DrawAdLoadMoreDispatcher drawAdLoadMoreDispatcher = rewardAdDrawFragment.f;
                if (drawAdLoadMoreDispatcher == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreDispatcher");
                    drawAdLoadMoreDispatcher = null;
                }
                BaseAd baseAd = (BaseAd) CollectionsKt___CollectionsKt.lastOrNull((List) drawAdLoadMoreDispatcher.c.getVideoAdList());
                if (baseAd != null) {
                    adIndex = baseAd.getAdIndex();
                } else {
                    adIndex = 0;
                }
                if (!drawAdLoadMoreDispatcher.e.get() && drawAdLoadMoreDispatcher.f.get() != adIndex) {
                    C21458518rc.LIZ.onReceiveEvent(new AbstractC21459318rk(adIndex) { // from class: X.18qt
                        public final int LIZIZ;

                        @Override // X.AbstractC21459318rk
                        public final JSONObject LIZ() {
                            JSONObject jSONObject = new JSONObject();
                            ExtensionsKt.safePut(jSONObject, "last_ad_index", Integer.valueOf(this.LIZIZ));
                            return jSONObject;
                        }

                        {
                            super("onLastAdIndexChange");
                            this.LIZIZ = adIndex;
                        }
                    });
                }
                C21458518rc c21458518rc = C21458518rc.LIZ;
                final int adIndex2 = videoAdRemoveVideoAd.getAdIndex();
                c21458518rc.onReceiveEvent(new AbstractC21459318rk(adIndex2) { // from class: X.18qv
                    public final int LIZIZ;

                    @Override // X.AbstractC21459318rk
                    public final JSONObject LIZ() {
                        JSONObject jSONObject = new JSONObject();
                        ExtensionsKt.safePut(jSONObject, "removed_ad_index", Integer.valueOf(this.LIZIZ));
                        return jSONObject;
                    }

                    {
                        super("onAdRemoved");
                        this.LIZIZ = adIndex2;
                    }
                });
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.this$0, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
