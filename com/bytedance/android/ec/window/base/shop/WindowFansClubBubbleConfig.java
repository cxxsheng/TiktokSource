package com.bytedance.android.ec.window.base.shop;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowFansClubBubbleConfig implements Serializable {

    @SerializedName("bubble_color")
    public final String bubbleColor;

    @SerializedName("jump_text")
    public final String jumpText;

    @SerializedName("jump_text_color")
    public final String jumpTextColor;

    @SerializedName("prompt_text")
    public final String promptText;

    @SerializedName("prompt_text_color")
    public final String promptTextColor;

    @SerializedName("seperator_color")
    public final String seperatorColor;

    @SerializedName("show_limit")
    public final Integer showLimit;

    public final WindowFansClubBubbleConfig copy(String str, String str2, String str3, String str4, String str5, String str6, Integer num) {
        return new WindowFansClubBubbleConfig(str, str2, str3, str4, str5, str6, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowFansClubBubbleConfig)) {
            return false;
        }
        WindowFansClubBubbleConfig windowFansClubBubbleConfig = (WindowFansClubBubbleConfig) obj;
        return Intrinsics.areEqual(this.bubbleColor, windowFansClubBubbleConfig.bubbleColor) && Intrinsics.areEqual(this.promptTextColor, windowFansClubBubbleConfig.promptTextColor) && Intrinsics.areEqual(this.promptText, windowFansClubBubbleConfig.promptText) && Intrinsics.areEqual(this.jumpTextColor, windowFansClubBubbleConfig.jumpTextColor) && Intrinsics.areEqual(this.jumpText, windowFansClubBubbleConfig.jumpText) && Intrinsics.areEqual(this.seperatorColor, windowFansClubBubbleConfig.seperatorColor) && Intrinsics.areEqual(this.showLimit, windowFansClubBubbleConfig.showLimit);
    }

    public int hashCode() {
        String str = this.bubbleColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promptTextColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.promptText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.jumpTextColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.jumpText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.seperatorColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.showLimit;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowFansClubBubbleConfig(bubbleColor=");
        sb.append(this.bubbleColor);
        sb.append(", promptTextColor=");
        sb.append(this.promptTextColor);
        sb.append(", promptText=");
        sb.append(this.promptText);
        sb.append(", jumpTextColor=");
        sb.append(this.jumpTextColor);
        sb.append(", jumpText=");
        sb.append(this.jumpText);
        sb.append(", seperatorColor=");
        sb.append(this.seperatorColor);
        sb.append(", showLimit=");
        sb.append(this.showLimit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBubbleColor() {
        return this.bubbleColor;
    }

    public final String getJumpText() {
        return this.jumpText;
    }

    public final String getJumpTextColor() {
        return this.jumpTextColor;
    }

    public final String getPromptText() {
        return this.promptText;
    }

    public final String getPromptTextColor() {
        return this.promptTextColor;
    }

    public final String getSeperatorColor() {
        return this.seperatorColor;
    }

    public final Integer getShowLimit() {
        return this.showLimit;
    }

    public WindowFansClubBubbleConfig() {
        this(null, null, null, null, null, null, null);
    }

    public WindowFansClubBubbleConfig(String str, String str2, String str3, String str4, String str5, String str6, Integer num) {
        this.bubbleColor = str;
        this.promptTextColor = str2;
        this.promptText = str3;
        this.jumpTextColor = str4;
        this.jumpText = str5;
        this.seperatorColor = str6;
        this.showLimit = num;
    }
}
