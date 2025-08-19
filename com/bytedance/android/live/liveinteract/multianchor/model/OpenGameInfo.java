package com.bytedance.android.live.liveinteract.multianchor.model;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;

@ProtoMessage("webcast.api.linkmic.OpenGameInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class OpenGameInfo extends FlexModelBase<IOpenGameInfoBridge> implements IOpenGameInfoBridge {

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("game_extra")
    public String gameExtra;

    @SerializedName("game_type")
    public long gameType;

    @SerializedName("game_id")
    public long game_id;

    @SerializedName("linker_extra")
    public String linkExtra;

    @SerializedName("link_game_id")
    public long link_game_id;

    @SerializedName("anchor_open_game_role_infos")
    public Map<String, AnchorLinkerGameRole> roleInfos;

    @SerializedName("stream_url")
    public StreamUrl streamUrl;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public String getAppId() {
        return this.appId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public String getGameExtra() {
        return this.gameExtra;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public long getGameId() {
        return this.game_id;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public long getGameType() {
        return this.gameType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public String getLinkExtra() {
        return this.linkExtra;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public long getLinkGameId() {
        return this.link_game_id;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public IBaseStreamUrl getStreamUrl() {
        return this.streamUrl;
    }

    public OpenGameInfo() {
        super(IOpenGameInfoBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public Map<String, IAnchorGameRoleBridge> getRoleInfos() {
        return KotlinTypeUtilsKt.LIZIZ(this.roleInfos);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public void setAppId(String str) {
        this.appId = str;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public void setGameId(long j) {
        this.game_id = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge
    public void setLinkGameId(long j) {
        this.link_game_id = j;
    }
}
