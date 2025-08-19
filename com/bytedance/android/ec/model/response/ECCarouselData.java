package com.bytedance.android.ec.model.response;

import X.C0NCA;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECCarouselData implements Serializable {
    public static final C0NCA Companion = new Object() { // from class: X.0NCA
    };

    @SerializedName("before")
    public final String before;

    @SerializedName("color")
    public final String color;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("event_param")
    public final Map<String, String> eventParam;

    @SerializedName("type")
    public final int type;

    public final ECCarouselData copy(String str, int i, String str2, String str3, Map<String, String> map) {
        return new ECCarouselData(str, i, str2, str3, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECCarouselData)) {
            return false;
        }
        ECCarouselData eCCarouselData = (ECCarouselData) obj;
        return Intrinsics.areEqual(this.before, eCCarouselData.before) && this.type == eCCarouselData.type && Intrinsics.areEqual(this.content, eCCarouselData.content) && Intrinsics.areEqual(this.color, eCCarouselData.color) && Intrinsics.areEqual(this.eventParam, eCCarouselData.eventParam);
    }

    public int hashCode() {
        String str = this.before;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.eventParam;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCarouselData(before=");
        sb.append(this.before);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", eventParam=");
        sb.append(this.eventParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBefore() {
        return this.before;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getContent() {
        return this.content;
    }

    public final Map<String, String> getEventParam() {
        return this.eventParam;
    }

    public final int getType() {
        return this.type;
    }

    public ECCarouselData() {
        this(null, 0, null, null, null);
    }

    public ECCarouselData(String str, int i, String str2, String str3, Map<String, String> map) {
        this.before = str;
        this.type = i;
        this.content = str2;
        this.color = str3;
        this.eventParam = map;
    }
}
