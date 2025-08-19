package cn.ever.cloud.sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$extDepend$1", f = "UserSdkProxy.kt", i = {}, l = {154}, m = "getThumbnailInfo", n = {}, s = {})
/* loaded from: classes5.dex */
public final class UserSdkProxy$buildSdkComponent$extDepend$1$getThumbnailInfo$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UserSdkProxy$buildSdkComponent$extDepend$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSdkProxy$buildSdkComponent$extDepend$1$getThumbnailInfo$1(UserSdkProxy$buildSdkComponent$extDepend$1 userSdkProxy$buildSdkComponent$extDepend$1, Continuation continuation) {
        super(continuation);
        this.this$0 = userSdkProxy$buildSdkComponent$extDepend$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getThumbnailInfo(null, 0, this);
    }
}
