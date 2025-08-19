package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuBottomButtons implements Serializable {

    @SerializedName("button_type")
    public final int buttonType;

    @SerializedName("click_ui_param")
    public final ButtonUIParam clickStatus;

    @SerializedName("display_ui_param")
    public final ButtonUIParam displayStatus;

    @SerializedName("hide_count_down")
    public final boolean hideCountDown;

    @SerializedName("icon")
    public final ImageObject icon;

    @SerializedName("is_gray")
    public final boolean isGray;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("label")
    public final String text;

    public final SkuBottomButtons copy(int i, String str, String str2, boolean z, ButtonUIParam buttonUIParam, ButtonUIParam buttonUIParam2, boolean z2, ImageObject imageObject) {
        return new SkuBottomButtons(i, str, str2, z, buttonUIParam, buttonUIParam2, z2, imageObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuBottomButtons)) {
            return false;
        }
        SkuBottomButtons skuBottomButtons = (SkuBottomButtons) obj;
        return this.buttonType == skuBottomButtons.buttonType && Intrinsics.areEqual(this.jumpUrl, skuBottomButtons.jumpUrl) && Intrinsics.areEqual(this.text, skuBottomButtons.text) && this.isGray == skuBottomButtons.isGray && Intrinsics.areEqual(this.displayStatus, skuBottomButtons.displayStatus) && Intrinsics.areEqual(this.clickStatus, skuBottomButtons.clickStatus) && this.hideCountDown == skuBottomButtons.hideCountDown && Intrinsics.areEqual(this.icon, skuBottomButtons.icon);
    }

    public int hashCode() {
        int i = this.buttonType * 31;
        String str = this.jumpUrl;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isGray ? 1231 : 1237)) * 31;
        ButtonUIParam buttonUIParam = this.displayStatus;
        int iHashCode3 = (iHashCode2 + (buttonUIParam == null ? 0 : buttonUIParam.hashCode())) * 31;
        ButtonUIParam buttonUIParam2 = this.clickStatus;
        int iHashCode4 = (((iHashCode3 + (buttonUIParam2 == null ? 0 : buttonUIParam2.hashCode())) * 31) + (this.hideCountDown ? 1231 : 1237)) * 31;
        ImageObject imageObject = this.icon;
        return iHashCode4 + (imageObject != null ? imageObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuBottomButtons(buttonType=");
        sb.append(this.buttonType);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", isGray=");
        sb.append(this.isGray);
        sb.append(", displayStatus=");
        sb.append(this.displayStatus);
        sb.append(", clickStatus=");
        sb.append(this.clickStatus);
        sb.append(", hideCountDown=");
        sb.append(this.hideCountDown);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getButtonType() {
        return this.buttonType;
    }

    public final ButtonUIParam getClickStatus() {
        return this.clickStatus;
    }

    public final ButtonUIParam getDisplayStatus() {
        return this.displayStatus;
    }

    public final boolean getHideCountDown() {
        return this.hideCountDown;
    }

    public final ImageObject getIcon() {
        return this.icon;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isGray() {
        return this.isGray;
    }

    public SkuBottomButtons() {
        this(0, null, null, false, null, null, false, null);
    }

    public SkuBottomButtons(int i, String str, String str2, boolean z, ButtonUIParam buttonUIParam, ButtonUIParam buttonUIParam2, boolean z2, ImageObject imageObject) {
        this.buttonType = i;
        this.jumpUrl = str;
        this.text = str2;
        this.isGray = z;
        this.displayStatus = buttonUIParam;
        this.clickStatus = buttonUIParam2;
        this.hideCountDown = z2;
        this.icon = imageObject;
    }
}
