package com.bytedance.android.ec.hybrid.list.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LayoutStyle {
    public Integer bottom;
    public final Integer height;
    public final Integer left;
    public final Integer right;
    public final Integer top;
    public final Integer width;

    public final LayoutStyle copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        return new LayoutStyle(num, num2, num3, num4, num5, num6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutStyle)) {
            return false;
        }
        LayoutStyle layoutStyle = (LayoutStyle) obj;
        return Intrinsics.areEqual(this.top, layoutStyle.top) && Intrinsics.areEqual(this.bottom, layoutStyle.bottom) && Intrinsics.areEqual(this.left, layoutStyle.left) && Intrinsics.areEqual(this.right, layoutStyle.right) && Intrinsics.areEqual(this.width, layoutStyle.width) && Intrinsics.areEqual(this.height, layoutStyle.height);
    }

    public int hashCode() {
        Integer num = this.top;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.bottom;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.left;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.right;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.width;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.height;
        return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutStyle(top=");
        sb.append(this.top);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBottom() {
        return this.bottom;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getLeft() {
        return this.left;
    }

    public final Integer getRight() {
        return this.right;
    }

    public final Integer getTop() {
        return this.top;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public LayoutStyle() {
        this(null, null, null, null, null, null);
    }

    public final void setBottom(Integer num) {
        this.bottom = num;
    }

    public LayoutStyle(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.top = num;
        this.bottom = num2;
        this.left = num3;
        this.right = num4;
        this.width = num5;
        this.height = num6;
    }
}
