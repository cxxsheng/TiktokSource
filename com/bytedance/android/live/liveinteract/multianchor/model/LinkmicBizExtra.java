package com.bytedance.android.live.liveinteract.multianchor.model;

import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkMicBizExtra")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkmicBizExtra extends FlexModelBase<ILinkMicBizExtraBridge> implements ILinkMicBizExtraBridge {

    @SerializedName("open_game_config")
    public OpenGameConfig openGameInfo;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge
    public IOpenGameConfigBridge getOpenGameConfig() {
        return this.openGameInfo;
    }

    public OpenGameConfig getOpenGameInfo() {
        return this.openGameInfo;
    }

    public LinkmicBizExtra() {
        super(ILinkMicBizExtraBridge.class);
    }

    public void setOpenGameInfo(OpenGameConfig openGameConfig) {
        this.openGameInfo = openGameConfig;
    }
}
