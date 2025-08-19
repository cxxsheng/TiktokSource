package com.bytedance.android.livesdk.chatroom.interact.model;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

@ProtoMessage("webcast.data.RivalExtraInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RivalExtraInfo extends FlexModelBase<IRivalExtraInfo> implements IRivalExtraInfo {

    @SerializedName("anchor_layer")
    public int anchorLayer;

    @IgnoreProtoFieldCheck
    @SerializedName("linkmic_user_settings")
    public AnchorLinkmicUserSettings anchorLinkmicUserSettings;

    @SerializedName("game_info")
    public GameInfo gameInfo;

    @SerializedName("label")
    public String label;

    @IgnoreProtoFieldCheck
    @SerializedName("linker_info")
    public LinkerInfo linkerInfo;

    @SerializedName("recommend_info")
    public String recommendInfo;

    @SerializedName("from_server_invite_type")
    public int serverInviteType;

    @SerializedName("text")
    public String text;

    @SerializedName("text_type")
    public int text_type;

    /* loaded from: classes39.dex */
    public enum TextType {
        TextTypeUnknown,
        CurRoomFanTicket,
        TotalDiamondCount,
        Distance,
        DistanceCity
    }

    @ProtoMessage("webcast.data.RivalExtraInfo.GameInfo")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class GameInfo extends FlexModelBase<IGameInfo> implements IGameInfo {

        @SerializedName("game_name")
        public String gameName;

        @SerializedName("game_text")
        public String gameText;

        @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGameInfo
        public String getGameName() {
            return this.gameName;
        }

        @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGameInfo
        public String getGameText() {
            return this.gameText;
        }

        public GameInfo() {
            super(IGameInfo.class);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo
    public int getAnchorLayer() {
        return this.anchorLayer;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo
    public IAnchorLinkmicUserSettings getAnchorLinkmicUserSettings() {
        return this.anchorLinkmicUserSettings;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo
    public IGameInfo getGameInfo() {
        return this.gameInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo
    public String getLabel() {
        return this.label;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo
    public ILinkerInfo getLinkerInfo() {
        return this.linkerInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo
    public String getRecommendInfo() {
        return this.recommendInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo
    public int getServerInviteType() {
        return this.serverInviteType;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo
    public String getText() {
        return this.text;
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRivalExtraInfo
    public int getText_type() {
        return this.text_type;
    }

    public RivalExtraInfo() {
        super(IRivalExtraInfo.class);
    }

    public boolean anchorFolding() {
        String str = this.recommendInfo;
        if (str == null) {
            return false;
        }
        try {
            return new JSONObject(str).optBoolean("anchor_folding", false);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.int3.mo.riv", "ancfol4", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }
}
