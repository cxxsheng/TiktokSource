package com.bytedance.android.ad.rewarded.draw;

import X.C21435318ns;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.IPromise;
import com.ss.android.excitingvideo.exception.RequestException;
import java.util.Map;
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
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ad.rewarded.draw.InnerDrawCompleteListenerImpl$onReward$rewardRequestTask$1", f = "InnerDrawCompleteListenerImpl.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes35.dex */
public final class InnerDrawCompleteListenerImpl$onReward$rewardRequestTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IPromise $promise;
    public final /* synthetic */ Map<String, Object> $requestParams;
    public final /* synthetic */ String $type;
    public int label;
    public final /* synthetic */ InnerDrawCompleteListenerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerDrawCompleteListenerImpl$onReward$rewardRequestTask$1(String str, InnerDrawCompleteListenerImpl innerDrawCompleteListenerImpl, Map<String, ? extends Object> map, IPromise iPromise, Continuation<? super InnerDrawCompleteListenerImpl$onReward$rewardRequestTask$1> continuation) {
        super(2, continuation);
        this.$type = str;
        this.this$0 = innerDrawCompleteListenerImpl;
        this.$requestParams = map;
        this.$promise = iPromise;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InnerDrawCompleteListenerImpl$onReward$rewardRequestTask$1(this.$type, this.this$0, this.$requestParams, this.$promise, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.$type, "main")) {
                    this.this$0.LIZLLL = ProfileManager.VERSION;
                }
                JSONObject jSONObjectLIZ = this.this$0.LIZ(this.$requestParams);
                this.label = 1;
                obj = C21435318ns.LIZIZ(jSONObjectLIZ, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (Intrinsics.areEqual(this.$type, "main")) {
                this.this$0.LJ = jSONObject;
            }
            this.$promise.resolve(jSONObject);
        } catch (RequestException.FetchException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.rewarded.dra3.InnerDrawCompleteListenerImpl$onReward$rewardRequestTask$1", "invokeSuspend", "com/ss/android/excitingvideo/exception/RequestException$FetchException", ProfileManager.VERSION);
            this.$promise.reject(e.getCodeString(), e.getErrorMsg());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ad.rewarded.dra3.InnerDrawCompleteListenerImpl$onReward$rewardRequestTask$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.$promise.reject(GeckoXAdapter.INVALID_BUCKET_ID, e2.getMessage());
        }
        return Unit.INSTANCE;
    }
}
