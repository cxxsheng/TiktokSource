package com.bytedance.android.livesdk.config.link;

import X.C289910BHu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoTalkIntegrationUtils {
    public static final VideoTalkIntegrationUtils INSTANCE = new VideoTalkIntegrationUtils();

    public final boolean isAnchorIntegrationV2(IRoom iRoom) {
        return false;
    }

    public final boolean isAnchorIntegrationBoth(IRoom iRoom) {
        isAnchorIntegrationV2(iRoom);
        return true;
    }

    public final boolean isAudienceHasPrepareApplyed(DataCenter dataCenter) {
        if (dataCenter != null) {
            return Intrinsics.areEqual(dataCenter.get("data_room_video_talk_integration_audience_has_send_prepare_apply_flag", (String) Boolean.FALSE), Boolean.TRUE);
        }
        return false;
    }

    public final boolean uiIsAnchorNeedShowIntegrationGuidDailog(IRoom iRoom) {
        ILinkInitResult linkInitResult;
        if (iRoom == null || (linkInitResult = iRoom.getLinkInitResult()) == null || !linkInitResult.isFirstInit()) {
            return false;
        }
        return true;
    }

    public final void updateAudiencePrepareApplyFlag(DataCenter dataCenter, boolean z) {
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_video_talk_integration_audience_has_send_prepare_apply_flag", Boolean.valueOf(z));
        }
    }

    public final boolean isAnchorEnableIntegrationLink(IRoom iRoom, boolean z) {
        ILinkerDetail linkerDetail;
        if (z) {
            Boolean boolLIZ = LiveInfraPluginProperties.VIDEO_TALK_ANCHOR_ENABLE_INTEGRATION_LINK.LIZ();
            Intrinsics.checkNotNull(boolLIZ);
            return boolLIZ.booleanValue();
        }
        if (iRoom != null && (linkerDetail = iRoom.getLinkerDetail()) != null && linkerDetail.getIntegrationAnchorEnableAudienceLinkmic() == 1) {
            return true;
        }
        return false;
    }

    public final void updateAnchorEnableIntegrationLink(IRoom iRoom, DataCenter dataCenter, int i) {
        ILinkerDetail linkerDetail;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAnchorEnableIntegrationLink ");
        sb.append(i);
        ALogger.d("VideoTalkIntegrationUtils", StringBuilderCache.release(sb));
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.VIDEO_TALK_ANCHOR_ENABLE_INTEGRATION_LINK;
        Boolean boolValueOf = Boolean.valueOf(ILinkmicSetting.CC.isOpen(i));
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        if (iRoom != null && (linkerDetail = iRoom.getLinkerDetail()) != null) {
            linkerDetail.setIntegrationAnchorEnableAudienceLinkmic(ILinkmicSetting.CC.isOpen(i) ? 1 : 0);
        }
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_video_talk_integration_anchor_enable_link", Integer.valueOf(i));
        }
    }
}
