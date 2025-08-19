package com.bytedance.android.ec.model.promotion;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECLiveAtmosphere implements Serializable {

    @SerializedName("bg_colors")
    public final List<String> bgColors;

    @SerializedName("border_colors")
    public final List<String> borderColors;

    public final ECLiveAtmosphere copy(List<String> list, List<String> list2) {
        return new ECLiveAtmosphere(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveAtmosphere)) {
            return false;
        }
        ECLiveAtmosphere eCLiveAtmosphere = (ECLiveAtmosphere) obj;
        return Intrinsics.areEqual(this.bgColors, eCLiveAtmosphere.bgColors) && Intrinsics.areEqual(this.borderColors, eCLiveAtmosphere.borderColors);
    }

    public int hashCode() {
        List<String> list = this.bgColors;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.borderColors;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveAtmosphere(bgColors=");
        sb.append(this.bgColors);
        sb.append(", borderColors=");
        sb.append(this.borderColors);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBgColors() {
        return this.bgColors;
    }

    public final List<String> getBorderColors() {
        return this.borderColors;
    }

    public ECLiveAtmosphere() {
        this(null, null);
    }

    public ECLiveAtmosphere(List<String> list, List<String> list2) {
        this.bgColors = list;
        this.borderColors = list2;
    }
}
