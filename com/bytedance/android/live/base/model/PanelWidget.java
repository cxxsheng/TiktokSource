package com.bytedance.android.live.base.model;

import android.text.TextUtils;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.PanelWidget")
/* loaded from: classes34.dex */
public class PanelWidget {

    @SerializedName("id")
    public int id;

    @SerializedName("image_fallback_url")
    public String imageFallbackUrl;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("is_gray")
    public int isGray;

    @SerializedName("name")
    public String name;

    @SerializedName("payload")
    public String payload;

    @SerializedName("scheme_url")
    public String scheme;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("display_text")
    public String title;

    @SerializedName("toast")
    public String toast;

    @SerializedName("type")
    public int type;

    public boolean needGray() {
        if (this.isGray == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        if (TextUtils.isEmpty(this.title)) {
            String str = this.name;
            if (str == null) {
                return "";
            }
            return str;
        }
        return this.title;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int i = this.id * 31;
        String str = this.name;
        int iHashCode7 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        String str2 = this.title;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (((i2 + iHashCode2) * 31) + this.type) * 31;
        String str3 = this.scheme;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (i3 + iHashCode3) * 31;
        String str4 = this.imageUrl;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i5 = (i4 + iHashCode4) * 31;
        String str5 = this.imageFallbackUrl;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i6 = (((i5 + iHashCode5) * 31) + this.isGray) * 31;
        String str6 = this.toast;
        if (str6 != null) {
            iHashCode6 = str6.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (((i6 + iHashCode6) * 31) + this.showType) * 31;
        String str7 = this.payload;
        if (str7 != null) {
            iHashCode7 = str7.hashCode();
        }
        return i7 + iHashCode7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PanelWidget panelWidget = (PanelWidget) obj;
        if (this.id != panelWidget.id || this.type != panelWidget.type || this.isGray != panelWidget.isGray || this.showType != panelWidget.showType) {
            return false;
        }
        String str = this.name;
        if (str != null) {
            if (!str.equals(panelWidget.name)) {
                return false;
            }
        } else if (panelWidget.name != null) {
            return false;
        }
        String str2 = this.title;
        if (str2 != null) {
            if (!str2.equals(panelWidget.title)) {
                return false;
            }
        } else if (panelWidget.title != null) {
            return false;
        }
        String str3 = this.scheme;
        if (str3 != null) {
            if (!str3.equals(panelWidget.scheme)) {
                return false;
            }
        } else if (panelWidget.scheme != null) {
            return false;
        }
        String str4 = this.imageUrl;
        if (str4 != null) {
            if (!str4.equals(panelWidget.imageUrl)) {
                return false;
            }
        } else if (panelWidget.imageUrl != null) {
            return false;
        }
        String str5 = this.imageFallbackUrl;
        if (str5 != null) {
            if (!str5.equals(panelWidget.imageFallbackUrl)) {
                return false;
            }
        } else if (panelWidget.imageFallbackUrl != null) {
            return false;
        }
        String str6 = this.toast;
        if (str6 != null) {
            if (!str6.equals(panelWidget.toast)) {
                return false;
            }
        } else if (panelWidget.toast != null) {
            return false;
        }
        String str7 = this.payload;
        String str8 = panelWidget.payload;
        if (str7 != null) {
            return str7.equals(str8);
        }
        if (str8 == null) {
            return true;
        }
        return false;
    }
}
