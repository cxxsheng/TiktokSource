package com.bytedance.android.ec.model.response.anchorv3;

import X.C338770D9s;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionCustomButtonStruct implements Serializable {
    public static final C338770D9s Companion = new Object() { // from class: X.0D9s
    };

    @SerializedName("background")
    public final String background;

    @SerializedName("icon")
    public final String icon;
    public boolean isShowCommentCounts;

    @SerializedName("links")
    public final PromotionProductLink links;

    @SerializedName("style")
    public final Integer style;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("type")
    public final Integer type;

    public final String getBackground() {
        return this.background;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final PromotionProductLink getLinks() {
        return this.links;
    }

    public final Integer getStyle() {
        return this.style;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Integer getType() {
        return this.type;
    }

    public final boolean isShowCommentCounts() {
        return this.isShowCommentCounts;
    }

    public final void setShowCommentCounts(boolean z) {
        this.isShowCommentCounts = z;
    }
}
