package com.bytedance.android.livesdk.live.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes52.dex */
public class LiveDrawerUrl {

    @SerializedName("key")
    public String LIZ;

    @SerializedName("url")
    public String LIZIZ;

    @SerializedName("inner_url")
    public String LIZJ;

    @SerializedName("req_from")
    public String LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJ;

    @SerializedName("enable_replace_recommend")
    public boolean LJFF;

    @SerializedName("enable_multi_tab")
    public boolean LJI;

    public String getInnerUrl() {
        return this.LIZJ;
    }

    public String getKey() {
        return this.LIZ;
    }

    public String getReqFrom() {
        return this.LIZLLL;
    }

    public String getTitle() {
        return this.LJ;
    }

    public String getUrl() {
        return this.LIZIZ;
    }

    public boolean isEnableMultiTab() {
        return this.LJI;
    }

    public boolean isEnableReplaceRecommend() {
        return this.LJFF;
    }

    public void setInnerUrl(String str) {
        this.LIZJ = str;
    }

    public void setUrl(String str) {
        this.LIZIZ = str;
    }

    public void setEnableReplaceRecommend(Boolean bool) {
        this.LJFF = bool.booleanValue();
    }
}
