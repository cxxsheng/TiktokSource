package com.bytedance.android.live.liveinteract.multianchor.model;

import com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.linkmic.ListBizExtra")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class BizExtra extends FlexModelBase<IBizExtraBridge> implements IBizExtraBridge {

    @SerializedName("open_game")
    public OpenGameInfo openGameInfo;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge
    public IOpenGameInfoBridge getOpenGameInfo() {
        return this.openGameInfo;
    }

    public BizExtra() {
        super(IBizExtraBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge
    public void setOpenGameInfo(IOpenGameInfoBridge iOpenGameInfoBridge) {
        this.openGameInfo = (OpenGameInfo) iOpenGameInfoBridge;
    }
}
