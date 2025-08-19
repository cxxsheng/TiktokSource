package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes48.dex */
public final class IconItem implements Serializable {
    public transient boolean a;

    @SerializedName("animated_icon")
    public String animatedIcon;
    public transient LocalIconState b;

    @SerializedName("business_key")
    public String businessKey;
    public transient Map<String, String> c;

    @SerializedName("icon_key")
    public String iconKey;

    @SerializedName("show_strategy")
    public IconShowStrategy showStrategy;

    public final String getAnimatedIcon() {
        return this.animatedIcon;
    }

    public final String getBusinessKey() {
        return this.businessKey;
    }

    public final String getIconKey() {
        return this.iconKey;
    }

    public final LocalIconState getLocalIconState() {
        return this.b;
    }

    public final Map<String, String> getReportParams() {
        return this.c;
    }

    public final IconShowStrategy getShowStrategy() {
        return this.showStrategy;
    }

    public final boolean getSkip() {
        return this.a;
    }

    public final void setAnimatedIcon(String str) {
        this.animatedIcon = str;
    }

    public final void setBusinessKey(String str) {
        this.businessKey = str;
    }

    public final void setIconKey(String str) {
        this.iconKey = str;
    }

    public final void setLocalIconState(LocalIconState localIconState) {
        this.b = localIconState;
    }

    public final void setReportParams(Map<String, String> map) {
        this.c = map;
    }

    public final void setShowStrategy(IconShowStrategy iconShowStrategy) {
        this.showStrategy = iconShowStrategy;
    }

    public final void setSkip(boolean z) {
        this.a = z;
    }
}
