package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECAtmosphere implements Serializable {

    @SerializedName("atmosphere_items")
    public final List<ECAtmosphereItem> atmosphereItems;

    public final ECAtmosphere copy(List<ECAtmosphereItem> list) {
        return new ECAtmosphere(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECAtmosphere) && Intrinsics.areEqual(this.atmosphereItems, ((ECAtmosphere) obj).atmosphereItems);
    }

    public int hashCode() {
        List<ECAtmosphereItem> list = this.atmosphereItems;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAtmosphere(atmosphereItems=");
        sb.append(this.atmosphereItems);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECAtmosphereItem> getAtmosphereItems() {
        return this.atmosphereItems;
    }

    public ECAtmosphere() {
        this(null);
    }

    public ECAtmosphere(List<ECAtmosphereItem> list) {
        this.atmosphereItems = list;
    }
}
