package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GradientInfo implements Serializable {

    @SerializedName("colors")
    public final List<String> colors;

    @SerializedName("end_position")
    public final Position endPosition;

    @SerializedName("locations")
    public final List<Integer> locations;

    @SerializedName("start_position")
    public final Position startPosition;

    public final GradientInfo copy(List<String> list, Position position, Position position2, List<Integer> list2) {
        return new GradientInfo(list, position, position2, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GradientInfo)) {
            return false;
        }
        GradientInfo gradientInfo = (GradientInfo) obj;
        return Intrinsics.areEqual(this.colors, gradientInfo.colors) && Intrinsics.areEqual(this.startPosition, gradientInfo.startPosition) && Intrinsics.areEqual(this.endPosition, gradientInfo.endPosition) && Intrinsics.areEqual(this.locations, gradientInfo.locations);
    }

    public int hashCode() {
        List<String> list = this.colors;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Position position = this.startPosition;
        int iHashCode2 = (iHashCode + (position == null ? 0 : position.hashCode())) * 31;
        Position position2 = this.endPosition;
        int iHashCode3 = (iHashCode2 + (position2 == null ? 0 : position2.hashCode())) * 31;
        List<Integer> list2 = this.locations;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GradientInfo(colors=");
        sb.append(this.colors);
        sb.append(", startPosition=");
        sb.append(this.startPosition);
        sb.append(", endPosition=");
        sb.append(this.endPosition);
        sb.append(", locations=");
        sb.append(this.locations);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getColors() {
        return this.colors;
    }

    public final Position getEndPosition() {
        return this.endPosition;
    }

    public final List<Integer> getLocations() {
        return this.locations;
    }

    public final Position getStartPosition() {
        return this.startPosition;
    }

    public GradientInfo() {
        this(null, null, null, null);
    }

    public GradientInfo(List<String> list, Position position, Position position2, List<Integer> list2) {
        this.colors = list;
        this.startPosition = position;
        this.endPosition = position2;
        this.locations = list2;
    }
}
