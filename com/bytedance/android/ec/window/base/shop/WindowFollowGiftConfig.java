package com.bytedance.android.ec.window.base.shop;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class WindowFollowGiftConfig implements Serializable {

    @SerializedName("bubble_color")
    public String bubbleColor;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public String textColor;

    public final WindowFollowGiftConfig copy(String str, String str2, String str3) {
        return new WindowFollowGiftConfig(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowFollowGiftConfig)) {
            return false;
        }
        WindowFollowGiftConfig windowFollowGiftConfig = (WindowFollowGiftConfig) obj;
        return Intrinsics.areEqual(this.bubbleColor, windowFollowGiftConfig.bubbleColor) && Intrinsics.areEqual(this.textColor, windowFollowGiftConfig.textColor) && Intrinsics.areEqual(this.text, windowFollowGiftConfig.text);
    }

    public int hashCode() {
        String str = this.bubbleColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowFollowGiftConfig(bubbleColor=");
        sb.append(this.bubbleColor);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBubbleColor() {
        return this.bubbleColor;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public WindowFollowGiftConfig() {
        this(null, null, null);
    }

    public final void setBubbleColor(String str) {
        this.bubbleColor = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public WindowFollowGiftConfig(String str, String str2, String str3) {
        this.bubbleColor = str;
        this.textColor = str2;
        this.text = str3;
    }
}
