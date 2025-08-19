package com.bytedance.android.live.base.model.message;

import com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage;
import com.bytedance.android.livesdk.message.model.IProjectDModifyH5Message;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import java.util.HashMap;

/* loaded from: classes51.dex */
public final class LiveMessageInject {
    public static final LiveMessageInject INSTANCE = new LiveMessageInject();
    public static final HashMap<String, Class<? extends ILiveMessage>> LIZ;

    public final HashMap<String, Class<? extends ILiveMessage>> getExternalMessage() {
        return LIZ;
    }

    static {
        HashMap<String, Class<? extends ILiveMessage>> map = new HashMap<>();
        LIZ = map;
        map.put("WebcastCarnivalMessage", ICarnivalDanmakuMessage.class);
        map.put("WebcastRoomAppConfigMessage", IRoomAppConfigMessage.class);
        map.put("WebcastHotChatMessage", IHotGatherMessage.class);
        map.put("WebcastMatchHotMessage", IMatchHotMessage.class);
        map.put("WebcastTrayEffectMessage", ITrayEffectMessage.class);
        map.put("WebcastActivityEmojiGroupsMessage", IActivityEmojiGroupsMessage.class);
        map.put("WebcastDslMockMessage", IDslMockMessage.class);
        map.put("WebcastAIBootMessage", IAIBootMessage.class);
        map.put("WebcastTogetherLiveChangeMemberMessage", ITogetherLiveAnchorChangeMessage.class);
        map.put("WebcastCloudCollaborateMemberMessage", ICloudCollaborateMemberMessage.class);
        map.put("WebcastLinkmicAnnounceMessage", ILinkmicAnnounceMessage.class);
        map.put("WebcastOpenLinkmicAnnounceMessage", ILinkmicAnnounceMessage.class);
        map.put("WebcastCommonCardAreaMessage", ICommonCardAreaMessage.class);
        map.put("WebcastTrafficSceneMessage", ITrafficSceneMessage.class);
        map.put("WebcastDouplusIndicatorMessage", IDouplusIndicatorMessage.class);
        map.put("WebcastFreshmanSupportMessage", IFreshmanSupportMessage.class);
        map.put("WebcastRoomStatsMessage", RoomStatsMessage.class);
        map.put("WebcastRoomRankMessage", RoomRankMessage.class);
        map.put("WebcastProjectDModifyH5", IProjectDModifyH5Message.class);
        map.put("WebcastInteractionPluginGamePlusContainerMessage", IInteractPluginContainerMessage.class);
    }
}
