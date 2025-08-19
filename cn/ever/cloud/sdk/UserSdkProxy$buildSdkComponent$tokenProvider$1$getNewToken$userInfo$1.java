package cn.ever.cloud.sdk;

import cn.ever.cloud.sdk.depend.AuthDelegate;
import cn.ever.cloud.sdk.entity.EpUserInfo;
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

@DebugMetadata(c = "cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$tokenProvider$1$getNewToken$userInfo$1", f = "UserSdkProxy.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class UserSdkProxy$buildSdkComponent$tokenProvider$1$getNewToken$userInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EpUserInfo>, Object> {
    public int label;
    public final /* synthetic */ UserSdkProxy$buildSdkComponent$tokenProvider$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSdkProxy$buildSdkComponent$tokenProvider$1$getNewToken$userInfo$1(UserSdkProxy$buildSdkComponent$tokenProvider$1 userSdkProxy$buildSdkComponent$tokenProvider$1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userSdkProxy$buildSdkComponent$tokenProvider$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new UserSdkProxy$buildSdkComponent$tokenProvider$1$getNewToken$userInfo$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EpUserInfo> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            AuthDelegate authDelegate = this.this$0.this$0.dependConfig.getAuthDelegate();
            this.label = 1;
            obj = authDelegate.refreshUserInfo(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
