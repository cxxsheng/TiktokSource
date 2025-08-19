package com.bytedance.android.ec.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DivLinePattern implements Serializable {

    @SerializedName("div_line_color")
    public final String divLineColor;

    @SerializedName("div_line_height")
    public final int divLineHeight;

    @SerializedName("div_line_style")
    public final int style;

    public final DivLinePattern copy(String str, int i, int i2) {
        return new DivLinePattern(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DivLinePattern)) {
            return false;
        }
        DivLinePattern divLinePattern = (DivLinePattern) obj;
        return Intrinsics.areEqual(this.divLineColor, divLinePattern.divLineColor) && this.style == divLinePattern.style && this.divLineHeight == divLinePattern.divLineHeight;
    }

    public int hashCode() {
        String str = this.divLineColor;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.style) * 31) + this.divLineHeight;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DivLinePattern(divLineColor=");
        sb.append(this.divLineColor);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(", divLineHeight=");
        sb.append(this.divLineHeight);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDivLineColor() {
        return this.divLineColor;
    }

    public final int getDivLineHeight() {
        return this.divLineHeight;
    }

    public final int getStyle() {
        return this.style;
    }

    public DivLinePattern() {
        this(null, 1, 16);
    }

    public DivLinePattern(String str, int i, int i2) {
        this.divLineColor = str;
        this.style = i;
        this.divLineHeight = i2;
    }
}
