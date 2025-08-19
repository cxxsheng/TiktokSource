package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class Point implements Serializable {

    @SerializedName("x")
    public final Integer x;

    @SerializedName("y")
    public final Integer y;

    public final Point copy(Integer num, Integer num2) {
        return new Point(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point point = (Point) obj;
        return Intrinsics.areEqual(this.x, point.x) && Intrinsics.areEqual(this.y, point.y);
    }

    public int hashCode() {
        Integer num = this.x;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.y;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Point(x=");
        sb.append(this.x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getX() {
        return this.x;
    }

    public final Integer getY() {
        return this.y;
    }

    public Point() {
        this(null, null);
    }

    public Point(Integer num, Integer num2) {
        this.x = num;
        this.y = num2;
    }
}
