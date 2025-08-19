package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerGame;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.JoinChannelResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class JoinChannelResult extends FlexModelBase<IJoinChannelResultBridge> implements IJoinChannelResultBridge {

    @SerializedName("city_effect")
    public CityEffect cityEffect;

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName("delegate_setting")
    public DelegateSetting delegateSetting;

    @SerializedName("link_game_info")
    public LinkerGame gameInfo;

    @SerializedName("live_core_settings")
    public String liveCoreSettings;

    @SerializedName("apply_type")
    public int mApplyType;

    @SerializedName("linked_users")
    public List<AnchorLinkUser> mLinkedUsers;

    @SerializedName("version")
    public long mVersion;

    @SerializedName("match_effect")
    public MatchEffect matchEffect;

    @SerializedName("is_paid_linkmic")
    public boolean paidLinkmic;

    @SerializedName("pay_count")
    public long payCount;

    @SerializedName("prompt")
    public String prompt;

    @SerializedName("prompt_with_earphone")
    public String promptWithEarphone;

    @SerializedName("token")
    public String token;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public int getApplyType() {
        return this.mApplyType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public ClientUIInfo getClientUIInfo() {
        return this.clientUIInfo;
    }

    public LinkerGame getGameInfo() {
        return this.gameInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public CityEffect getICityEffect() {
        return this.cityEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public MatchEffect getIMatchEffect() {
        return this.matchEffect;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge, X.C0CA8
    public String getToken() {
        return this.token;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public long getVersion() {
        return this.mVersion;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public boolean isPaidLinkmic() {
        return this.paidLinkmic;
    }

    public JoinChannelResult() {
        super(IJoinChannelResultBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public List<IAnchorLinkUserBridge> getLinkedUsers() {
        return KotlinTypeUtilsKt.LIZ(this.mLinkedUsers);
    }

    public void setGameInfo(LinkerGame linkerGame) {
        this.gameInfo = linkerGame;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public void setToken(String str) {
        this.token = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge
    public void setLinkedUsers(List<? extends IAnchorLinkUserBridge> list) {
        if (list != null) {
            this.mLinkedUsers = ModelXCastToKt.castToRealModelList(list);
        } else {
            this.mLinkedUsers = null;
        }
    }
}
