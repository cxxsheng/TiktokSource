package cn.everphoto.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class ReframeBoundingBox implements Serializable {

    @SerializedName("center_x")
    public final float centerX;

    @SerializedName("center_y")
    public final float centerY;

    @SerializedName("height")
    public final float height;

    @SerializedName("rotate_angle")
    public final float rotateAngle;

    @SerializedName("width")
    public final float width;

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getRotateAngle() {
        return this.rotateAngle;
    }

    public final float getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReframeBoundingBox(centerX=");
        sb.append(this.centerX);
        sb.append(", centerY=");
        sb.append(this.centerY);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", rotateAngle=");
        sb.append(this.rotateAngle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ReframeBoundingBox(float f, float f2, float f3, float f4, float f5) {
        this.centerX = f;
        this.centerY = f2;
        this.width = f3;
        this.height = f4;
        this.rotateAngle = f5;
    }
}
