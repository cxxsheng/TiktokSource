package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PopStyle implements Serializable {

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("right_icon")
    public final String rightIcon;

    public final PopStyle copy(String str, String str2) {
        return new PopStyle(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopStyle)) {
            return false;
        }
        PopStyle popStyle = (PopStyle) obj;
        return Intrinsics.areEqual(this.backgroundColor, popStyle.backgroundColor) && Intrinsics.areEqual(this.rightIcon, popStyle.rightIcon);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rightIcon;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopStyle(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", rightIcon=");
        sb.append(this.rightIcon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getRightIcon() {
        return this.rightIcon;
    }

    public PopStyle() {
        this(null, null);
    }

    public PopStyle(String str, String str2) {
        this.backgroundColor = str;
        this.rightIcon = str2;
    }
}
