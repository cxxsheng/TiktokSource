package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BenefitComponent implements Serializable {

    @SerializedName("data")
    public final Map<String, String> data;

    @SerializedName("height")
    public final Long height;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("tracker")
    public final Map<String, String> tracker;

    public final BenefitComponent copy(Map<String, String> map, String str, Map<String, String> map2, Long l) {
        return new BenefitComponent(map, str, map2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BenefitComponent)) {
            return false;
        }
        BenefitComponent benefitComponent = (BenefitComponent) obj;
        return Intrinsics.areEqual(this.data, benefitComponent.data) && Intrinsics.areEqual(this.schema, benefitComponent.schema) && Intrinsics.areEqual(this.tracker, benefitComponent.tracker) && Intrinsics.areEqual(this.height, benefitComponent.height);
    }

    public int hashCode() {
        Map<String, String> map = this.data;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.schema;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map2 = this.tracker;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Long l = this.height;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BenefitComponent(data=");
        sb.append(this.data);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", tracker=");
        sb.append(this.tracker);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getData() {
        return this.data;
    }

    public final Long getHeight() {
        return this.height;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Map<String, String> getTracker() {
        return this.tracker;
    }

    public BenefitComponent() {
        this(null, null, null, null);
    }

    public BenefitComponent(Map<String, String> map, String str, Map<String, String> map2, Long l) {
        this.data = map;
        this.schema = str;
        this.tracker = map2;
        this.height = l;
    }
}
