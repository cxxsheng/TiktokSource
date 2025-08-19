package com.bytedance.android.livesdk.gift.grouplive.component.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes39.dex */
public final class Layout {

    @SerializedName("bottom")
    public float bottom;

    @SerializedName("height")
    public float heightPercent;
    public transient float heightRadio;

    @SerializedName("left")
    public float left;

    @SerializedName("right")
    public float right;
    public transient long timestamp;

    @SerializedName("top")
    public float top;

    @SerializedName("width")
    public float widthPercent;

    public final Layout copy(float f, float f2, float f3, float f4, float f5, float f6) {
        return new Layout(f, f2, f3, f4, f5, f6);
    }

    public int hashCode() {
        return (((((((((Float.floatToIntBits(this.top) * 31) + Float.floatToIntBits(this.left)) * 31) + Float.floatToIntBits(this.right)) * 31) + Float.floatToIntBits(this.bottom)) * 31) + Float.floatToIntBits(this.widthPercent)) * 31) + Float.floatToIntBits(this.heightPercent);
    }

    public final float getBottom() {
        return this.bottom;
    }

    public final float getHeightPercent() {
        return this.heightPercent;
    }

    public final float getHeightRadio() {
        return this.heightRadio;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getRight() {
        return this.right;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final float getTop() {
        return this.top;
    }

    public final float getWidthPercent() {
        return this.widthPercent;
    }

    public Layout() {
        this(0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{top:(");
        sb.append(this.top);
        sb.append("), left:(");
        sb.append(this.left);
        sb.append("), right:(");
        sb.append(this.right);
        sb.append("), bottom:(");
        sb.append(this.bottom);
        sb.append("), widthPercent:(");
        sb.append(this.widthPercent);
        sb.append("), heightPercent:(");
        sb.append(this.heightPercent);
        sb.append(")}");
        return StringBuilderCache.release(sb);
    }

    public final void setBottom(float f) {
        this.bottom = f;
    }

    public final void setHeightPercent(float f) {
        this.heightPercent = f;
    }

    public final void setHeightRadio(float f) {
        this.heightRadio = f;
    }

    public final void setLeft(float f) {
        this.left = f;
    }

    public final void setRight(float f) {
        this.right = f;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setTop(float f) {
        this.top = f;
    }

    public final void setWidthPercent(float f) {
        this.widthPercent = f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Layout)) {
            return false;
        }
        float f = this.top;
        Layout layout = (Layout) obj;
        float f2 = layout.top;
        if (f != f2 || this.left != layout.left || this.right != layout.right || f != f2 || this.bottom != layout.bottom || this.widthPercent != layout.widthPercent || this.heightPercent != layout.heightPercent || this.timestamp != layout.timestamp) {
            return false;
        }
        return true;
    }

    public Layout(float f, float f2, float f3, float f4, float f5, float f6) {
        this.top = f;
        this.left = f2;
        this.right = f3;
        this.bottom = f4;
        this.widthPercent = f5;
        this.heightPercent = f6;
        this.heightRadio = f6 / f5;
    }
}
