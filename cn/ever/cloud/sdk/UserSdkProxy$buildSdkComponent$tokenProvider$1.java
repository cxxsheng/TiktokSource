package cn.ever.cloud.sdk;

import cn.ever.cloud.network.auth.DependToken;
import cn.ever.cloud.sdk.entity.EpUserInfo;
import cn.ever.cloud.sdk.mapper.MapperKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes5.dex */
public final class UserSdkProxy$buildSdkComponent$tokenProvider$1 implements DependToken {
    public final /* synthetic */ UserSdkProxy this$0;

    @Override // cn.ever.cloud.network.auth.DependToken
    public DependToken.SessionToken getNewToken() {
        EpUserInfo epUserInfo = (EpUserInfo) BuildersKt__BuildersKt.runBlocking$default(null, new UserSdkProxy$buildSdkComponent$tokenProvider$1$getNewToken$userInfo$1(this, null), 1, null);
        return new DependToken.SessionToken(MapperKt.toUserId(epUserInfo.getUser()), epUserInfo.getToken());
    }

    public UserSdkProxy$buildSdkComponent$tokenProvider$1(UserSdkProxy userSdkProxy) {
        this.this$0 = userSdkProxy;
    }
}
