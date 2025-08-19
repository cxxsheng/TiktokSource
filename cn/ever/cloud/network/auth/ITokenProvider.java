package cn.ever.cloud.network.auth;

import java.util.Map;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public interface ITokenProvider {
    Map<String, String> getTokenMap();

    UserId getUserId();

    void onTokenExceeded();

    Flow<UserInconsistentEvent> onUserInconsistentEvent();
}
