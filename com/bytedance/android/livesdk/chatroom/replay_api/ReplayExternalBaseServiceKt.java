package com.bytedance.android.livesdk.chatroom.replay_api;

import com.bytedance.android.livesdk.chatroom.replay_api.model.IReplayExternalBaseDataContext;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalBaseCommonService;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalBaseLoggerService;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes34.dex */
public final class ReplayExternalBaseServiceKt {
    public static final IReplayExternalBaseLoggerService replayExternalBaseLoggerService() {
        return (IReplayExternalBaseLoggerService) VSScopeUtil.INSTANCE.provideService(IReplayExternalBaseLoggerService.class);
    }

    public static final IReplayExternalBaseDataContext replayExternalBaseDataContext(DataCenter dataCenter) {
        IReplayExternalBaseCommonService iReplayExternalBaseCommonService = (IReplayExternalBaseCommonService) VSScopeUtil.INSTANCE.provideService(IReplayExternalBaseCommonService.class);
        if (iReplayExternalBaseCommonService != null) {
            return iReplayExternalBaseCommonService.replayBaseDataContext(dataCenter);
        }
        return null;
    }
}
