package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECAtmosphereItem implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<ECCustomizedElement> content;

    @SerializedName("display_type")
    public final int displayType;

    @SerializedName("event_param")
    public final Map<String, String> eventParam;

    @SerializedName("show_duration")
    public final long showDuration;

    @SerializedName("type")
    public final int type;

    public final ECAtmosphereItem copy(int i, int i2, List<ECCustomizedElement> list, long j, Map<String, String> map) {
        return new ECAtmosphereItem(i, i2, list, j, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAtmosphereItem)) {
            return false;
        }
        ECAtmosphereItem eCAtmosphereItem = (ECAtmosphereItem) obj;
        return this.type == eCAtmosphereItem.type && this.displayType == eCAtmosphereItem.displayType && Intrinsics.areEqual(this.content, eCAtmosphereItem.content) && this.showDuration == eCAtmosphereItem.showDuration && Intrinsics.areEqual(this.eventParam, eCAtmosphereItem.eventParam);
    }

    public int hashCode() {
        int i = ((this.type * 31) + this.displayType) * 31;
        List<ECCustomizedElement> list = this.content;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.showDuration;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, String> map = this.eventParam;
        return i2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAtmosphereItem(type=");
        sb.append(this.type);
        sb.append(", displayType=");
        sb.append(this.displayType);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", showDuration=");
        sb.append(this.showDuration);
        sb.append(", eventParam=");
        sb.append(this.eventParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECCustomizedElement> getContent() {
        return this.content;
    }

    public final int getDisplayType() {
        return this.displayType;
    }

    public final Map<String, String> getEventParam() {
        return this.eventParam;
    }

    public final long getShowDuration() {
        return this.showDuration;
    }

    public final int getType() {
        return this.type;
    }

    public ECAtmosphereItem(int i, int i2, List<ECCustomizedElement> list, long j, Map<String, String> map) {
        this.type = i;
        this.displayType = i2;
        this.content = list;
        this.showDuration = j;
        this.eventParam = map;
    }
}
