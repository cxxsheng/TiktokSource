package cn.ever.cloud.sdk.depend;

import cn.ever.cloud.sdk.entity.EpUserInfo;
import kotlin.coroutines.Continuation;

/* loaded from: classes5.dex */
public interface AuthDelegate {
    Object refreshUserInfo(Continuation<? super EpUserInfo> continuation);
}
