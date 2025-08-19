package cn.ever.cloud.android.config;

import cn.ever.cloud.android.entity.UserInfo;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface AuthDepend {
    Object getUserInfo(Continuation<? super UserInfo> continuation);
}
