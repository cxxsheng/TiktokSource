package com.bytedance.android.live.liveinteract.multianchor.model;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

@ProtoMessage("webcast.data.OpenGameConfig")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class OpenGameConfig extends FlexModelBase<IOpenGameConfigBridge> implements IOpenGameConfigBridge {

    @SerializedName("app_extra")
    public String appExtra;

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("game_title")
    public String gameTitle;

    @SerializedName("icon_image")
    public ImageModel iconImage;

    public String getAppExtra() {
        return this.appExtra;
    }

    public String getAppId() {
        return this.appId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge
    public String getGameAppId() {
        return this.appId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge
    public String getGameExtra() {
        return this.appExtra;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge
    public String getGameTitle() {
        return this.gameTitle;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge
    public IImageModel getIconImage() {
        return this.iconImage;
    }

    public OpenGameConfig() {
        super(IOpenGameConfigBridge.class);
    }

    public void setAppExtra(String str) {
        this.appExtra = str;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setGameTitle(String str) {
        this.gameTitle = str;
    }

    public void setIconImage(ImageModel imageModel) {
        this.iconImage = imageModel;
    }
}
