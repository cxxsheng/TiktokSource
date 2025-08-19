package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HotArea implements Serializable {

    @SerializedName("detail_area")
    public final DetailArea detailArea;

    @SerializedName("point")
    public final Point point;

    public final HotArea copy(Point point, DetailArea detailArea) {
        return new HotArea(point, detailArea);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotArea)) {
            return false;
        }
        HotArea hotArea = (HotArea) obj;
        return Intrinsics.areEqual(this.point, hotArea.point) && Intrinsics.areEqual(this.detailArea, hotArea.detailArea);
    }

    public int hashCode() {
        Point point = this.point;
        int iHashCode = (point == null ? 0 : point.hashCode()) * 31;
        DetailArea detailArea = this.detailArea;
        return iHashCode + (detailArea != null ? detailArea.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotArea(point=");
        sb.append(this.point);
        sb.append(", detailArea=");
        sb.append(this.detailArea);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DetailArea getDetailArea() {
        return this.detailArea;
    }

    public final Point getPoint() {
        return this.point;
    }

    public HotArea() {
        this(null, null);
    }

    public HotArea(Point point, DetailArea detailArea) {
        this.point = point;
        this.detailArea = detailArea;
    }
}
