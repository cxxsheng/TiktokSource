package com.bytedance.android.livesdk.chatroom.replay_api.service.out;

import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;

/* loaded from: classes34.dex */
public interface IReplayExternalBaseLoggerService {
    void sendLog(DataCenter dataCenter, String str, Map<String, String> map, Object... objArr);
}
