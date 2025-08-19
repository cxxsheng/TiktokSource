package com.bytedance.android.ecom.arch.slice.render;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class SlcRadius {

    @SerializedName("bottom_left")
    public final float bottomLeft;

    @SerializedName("bottom_right")
    public final float bottomRight;

    @SerializedName("top_left")
    public final float topLeft;

    @SerializedName("top_right")
    public final float topRight;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.topLeft), Float.valueOf(this.topRight), Float.valueOf(this.bottomRight), Float.valueOf(this.bottomLeft)};
    }

    public final SlcRadius copy(float f, float f2, float f3, float f4) {
        return new SlcRadius(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlcRadius) {
            return CheckNpe.checkEqual(((SlcRadius) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SlcRadius:%s,%s,%s,%s", getObjects());
    }

    public final float getBottomLeft() {
        return this.bottomLeft;
    }

    public final float getBottomRight() {
        return this.bottomRight;
    }

    public final float getTopLeft() {
        return this.topLeft;
    }

    public final float getTopRight() {
        return this.topRight;
    }

    public SlcRadius() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public SlcRadius(float f, float f2, float f3, float f4) {
        this.topLeft = f;
        this.topRight = f2;
        this.bottomRight = f3;
        this.bottomLeft = f4;
    }
}
