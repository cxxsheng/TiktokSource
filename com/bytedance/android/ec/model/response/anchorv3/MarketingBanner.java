package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class MarketingBanner implements Serializable {

    @SerializedName("bg_img_url")
    public String bgImgUrl;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("left_content")
    public List<ElementBlock> leftContent;

    @SerializedName("right_content")
    public List<ElementBlock> rightContent;

    @SerializedName("type")
    public Integer type;

    public final String getBgImgUrl() {
        return this.bgImgUrl;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final List<ElementBlock> getLeftContent() {
        return this.leftContent;
    }

    public final List<ElementBlock> getRightContent() {
        return this.rightContent;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setBgImgUrl(String str) {
        this.bgImgUrl = str;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setLeftContent(List<ElementBlock> list) {
        this.leftContent = list;
    }

    public final void setRightContent(List<ElementBlock> list) {
        this.rightContent = list;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
