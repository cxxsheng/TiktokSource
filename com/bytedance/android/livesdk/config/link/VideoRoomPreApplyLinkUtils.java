package com.bytedance.android.livesdk.config.link;

import X.C289910BHu;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyListData;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyUser;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_ENABLE_VIDEO_TALK_ROOM;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoRoomPreApplyLinkUtils {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static PrepareApplyListData LIZLLL;
    public static final VideoRoomPreApplyLinkUtils INSTANCE = new VideoRoomPreApplyLinkUtils();
    public static String LJ = "";

    public final boolean getAudienceTalkRoomCommentAreaMatchScreen() {
        return false;
    }

    public final void setPreApplyGuestCountFromApplyPanel(int i) {
    }

    public final boolean getAudienceRoomOpenFromPreApply() {
        return LIZ;
    }

    public final String getPreMessageNumberDotCount() {
        return LJ;
    }

    public final boolean getRecoveryDynamicVideoTalkAfterFinishPK() {
        return LIZJ;
    }

    public final PrepareApplyListData loadPrepareApplyListData() {
        return LIZLLL;
    }

    public final int getPreLinkCount() {
        List<PrepareApplyUser> listLIZ;
        PrepareApplyListData prepareApplyListData = LIZLLL;
        if (prepareApplyListData != null && (listLIZ = prepareApplyListData.LIZ()) != null) {
            return listLIZ.size();
        }
        return 0;
    }

    public final void setAudienceRoomOpenFromPreApply(boolean z) {
        LIZ = z;
    }

    public final void setRecoveryDynamicVideoTalkAfterFinishPK(boolean z) {
        LIZJ = z;
    }

    public final void updatePrepareApplyListData(PrepareApplyListData prepareApplyListData) {
        LIZLLL = prepareApplyListData;
    }

    public final void setPreMessageNumberDotCount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LJ = str;
    }

    public final boolean audienceMultiEntrance(IRoom iRoom) {
        if (!labGroupOne(iRoom)) {
            return false;
        }
        return true;
    }

    public final void resetDynamicTalkRoomCommentAreaMatchScreen(DataCenter dataCenter) {
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_audience_talk_room_match_screen", Boolean.TRUE);
        }
    }

    public final boolean labGroupOneSubTwo(IRoom iRoom) {
        String anchorAbValue;
        if (LIZIZ) {
            return false;
        }
        if (iRoom == null || (anchorAbValue = iRoom.getAnchorAbValue("live_audience_linkmic_pre_apply_v2")) == null) {
            anchorAbValue = "";
        }
        return TextUtils.equals("2", anchorAbValue);
    }

    public final void updateForceAudienceOldEntrance(boolean z) {
        if (new SSettingKey<Boolean>() { // from class: X.0C0D
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            LIZIZ = z;
        } else {
            LIZIZ = false;
        }
    }

    public final boolean labGroupOne(IRoom iRoom) {
        String anchorAbValue;
        if (LIZIZ) {
            return false;
        }
        if (iRoom == null || (anchorAbValue = iRoom.getAnchorAbValue("live_audience_linkmic_pre_apply_v2")) == null) {
            anchorAbValue = "";
        }
        if (!TextUtils.equals(ProfileManager.VERSION, anchorAbValue) && !new SSettingKey<Boolean>() { // from class: X.0C0E
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && !labGroupOneSubTwo(iRoom)) {
            return false;
        }
        return true;
    }

    public final void updateAnchorPreApplyLink(IRoom iRoom, boolean z) {
        ILinkerDetail linkerDetail;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAnchorPreApplyLink ");
        sb.append(z);
        ALogger.d("VideoRoomPreApplyLinkUtils", StringBuilderCache.release(sb));
        if (iRoom != null && (linkerDetail = iRoom.getLinkerDetail()) != null) {
            linkerDetail.setAnchorAcceptAudiencePreApply(z);
        }
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.VIDEO_TALK_ROOM_PRE_LINKMIC;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public final boolean videoRoomHidePreApplyEntrance(DataCenter dataCenter, IRoom iRoom, boolean z) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return !videoRoomCanPreApplyEntrance(dataCenter, iRoom, z);
    }

    public final void updateAudiencePreApplyLink(DataCenter dataCenter, IRoom iRoom, boolean z) {
        ILinkerDetail linkerDetail;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (iRoom != null && (linkerDetail = iRoom.getLinkerDetail()) != null) {
            linkerDetail.setAnchorAcceptAudiencePreApply(z);
        }
        dataCenter.lambda$put$1("data_room_video_talk_integration_accept_audience_prepare_apply", Boolean.valueOf(z));
    }

    public final boolean videoRoomCanPreApplyEntrance(DataCenter dataCenter, IRoom iRoom, boolean z) {
        ILinkerDetail linkerDetail;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (iRoom != null) {
            if (iRoom.isPaidRoom() && !LIVE_PAID_LIVE_ENABLE_VIDEO_TALK_ROOM.INSTANCE.getValue().booleanValue()) {
                return false;
            }
            if (iRoom != null && iRoom.getLinkerDetail() != null && (linkerDetail = iRoom.getLinkerDetail()) != null && Boolean.valueOf(linkerDetail.getAnchorAcceptAudiencePreApply()) != null) {
                ILinkerDetail linkerDetail2 = iRoom.getLinkerDetail();
                if (linkerDetail2 == null) {
                    return false;
                }
                return linkerDetail2.getAnchorAcceptAudiencePreApply();
            }
        }
        if (z) {
            Boolean boolLIZ = LiveInfraPluginProperties.VIDEO_TALK_ROOM_PRE_LINKMIC.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            return boolLIZ.booleanValue();
        }
        Object obj = dataCenter.get("data_room_video_talk_integration_accept_audience_prepare_apply", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }
}
