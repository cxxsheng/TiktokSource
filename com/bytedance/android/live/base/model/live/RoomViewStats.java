package com.bytedance.android.live.base.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class RoomViewStats {

    @SerializedName("display_long")
    public String displayLong;

    @SerializedName("display_middle")
    public String displayMiddle;

    @SerializedName("display_short")
    public String displayShort;

    @SerializedName("display_type")
    public int displayType;

    @SerializedName("display_value")
    public long displayValue;

    @SerializedName("display_version")
    public long displayVersion;

    @SerializedName("incremental")
    public boolean incremental;

    @SerializedName("is_hidden")
    public boolean isHidden;

    public static class DisplayType {
        public static int DisplayTypePCU = 1;
    }

    public String getDisplayLong() {
        return this.displayLong;
    }

    public String getDisplayMiddle() {
        return this.displayMiddle;
    }

    public String getDisplayShort() {
        return this.displayShort;
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public long getDisplayValue() {
        return this.displayValue;
    }

    public long getDisplayVersion() {
        return this.displayVersion;
    }

    public boolean isHidden() {
        return this.isHidden;
    }

    public boolean isIncremental() {
        return this.incremental;
    }

    public boolean isPCU() {
        if (this.displayType == DisplayType.DisplayTypePCU) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomViewStats{isHidden=");
        sb.append(this.isHidden);
        sb.append(", displayShort='");
        sb.append(this.displayShort);
        sb.append('\'');
        sb.append(", displayMiddle='");
        sb.append(this.displayMiddle);
        sb.append('\'');
        sb.append(", displayLong='");
        sb.append(this.displayLong);
        sb.append('\'');
        sb.append(", displayValue=");
        sb.append(this.displayValue);
        sb.append(", displayVersion=");
        sb.append(this.displayVersion);
        sb.append(", incremental=");
        sb.append(this.incremental);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDisplayLong(String str) {
        this.displayLong = str;
    }

    public void setDisplayMiddle(String str) {
        this.displayMiddle = str;
    }

    public void setDisplayShort(String str) {
        this.displayShort = str;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }

    public void setDisplayValue(long j) {
        this.displayValue = j;
    }

    public void setDisplayVersion(long j) {
        this.displayVersion = j;
    }

    public void setHidden(boolean z) {
        this.isHidden = z;
    }

    public void setIncremental(boolean z) {
        this.incremental = z;
    }
}
