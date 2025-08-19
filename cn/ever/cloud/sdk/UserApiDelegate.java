package cn.ever.cloud.sdk;

import cn.ever.cloud.network.auth.UserInconsistentEvent;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public interface UserApiDelegate {
    Flow<UserInconsistentEvent> userInconsistent();
}
