package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class StartInteractItemParamModel implements IParamModel {

    @SerializedName("openPlatformInteractInfo")
    public StartInteractItemOpenPlatformInteractInfo LIZ;

    @SerializedName("type")
    public Integer LIZIZ;

    @SerializedName("dataType")
    public Integer LIZJ;

    @SerializedName("playmode")
    public Integer LIZLLL;

    @SerializedName("source")
    public String LJ;

    public static final class StartInteractItemOpenPlatformInteractInfo {

        @SerializedName("interactType")
        public Integer LIZ;

        @SerializedName("appID")
        public String LIZIZ;

        @SerializedName("interactiveScreenCast")
        public Boolean LIZJ;

        public final String getAppID() {
            return this.LIZIZ;
        }

        public final Integer getInteractType() {
            return this.LIZ;
        }

        public final Boolean getInteractiveScreenCast() {
            return this.LIZJ;
        }
    }

    public final Integer getDataType() {
        return this.LIZJ;
    }

    public final StartInteractItemOpenPlatformInteractInfo getOpenPlatformInteractInfo() {
        return this.LIZ;
    }

    public final Integer getPlaymode() {
        return this.LIZLLL;
    }

    public final String getSource() {
        return this.LJ;
    }

    public final Integer getType() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
