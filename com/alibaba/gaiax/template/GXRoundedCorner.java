package com.alibaba.gaiax.template;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GXRoundedCorner {
    public GXSize bottomLeft;
    public GXSize bottomRight;
    public GXSize topLeft;
    public GXSize topRight;

    public final GXSize getBottomLeft() {
        return this.bottomLeft;
    }

    public final GXSize getBottomRight() {
        return this.bottomRight;
    }

    public final GXSize getTopLeft() {
        return this.topLeft;
    }

    public final GXSize getTopRight() {
        return this.topRight;
    }

    public final float[] getValue() {
        return toFloatArray();
    }

    private final float[] toFloatArray() {
        float valueFloat;
        float valueFloat2;
        float valueFloat3;
        float[] fArr = new float[8];
        GXSize gXSize = this.topLeft;
        float valueFloat4 = 0.0f;
        if (gXSize != null) {
            valueFloat = gXSize.getValueFloat();
        } else {
            valueFloat = 0.0f;
        }
        GXSize gXSize2 = this.topRight;
        if (gXSize2 != null) {
            valueFloat2 = gXSize2.getValueFloat();
        } else {
            valueFloat2 = 0.0f;
        }
        GXSize gXSize3 = this.bottomLeft;
        if (gXSize3 != null) {
            valueFloat3 = gXSize3.getValueFloat();
        } else {
            valueFloat3 = 0.0f;
        }
        GXSize gXSize4 = this.bottomRight;
        if (gXSize4 != null) {
            valueFloat4 = gXSize4.getValueFloat();
        }
        fArr[0] = valueFloat;
        fArr[1] = valueFloat;
        fArr[2] = valueFloat2;
        fArr[3] = valueFloat2;
        fArr[4] = valueFloat4;
        fArr[5] = valueFloat4;
        fArr[6] = valueFloat3;
        fArr[7] = valueFloat3;
        return fArr;
    }

    public final boolean isSameRadius() {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        Float fValueOf5;
        GXSize gXSize = this.topLeft;
        Float fValueOf6 = null;
        if (gXSize != null) {
            fValueOf = Float.valueOf(gXSize.getValueFloat());
        } else {
            fValueOf = null;
        }
        GXSize gXSize2 = this.topRight;
        if (gXSize2 != null) {
            fValueOf2 = Float.valueOf(gXSize2.getValueFloat());
        } else {
            fValueOf2 = null;
        }
        if (Intrinsics.areEqual(fValueOf, fValueOf2)) {
            GXSize gXSize3 = this.topRight;
            if (gXSize3 != null) {
                fValueOf3 = Float.valueOf(gXSize3.getValueFloat());
            } else {
                fValueOf3 = null;
            }
            GXSize gXSize4 = this.bottomLeft;
            if (gXSize4 != null) {
                fValueOf4 = Float.valueOf(gXSize4.getValueFloat());
            } else {
                fValueOf4 = null;
            }
            if (Intrinsics.areEqual(fValueOf3, fValueOf4)) {
                GXSize gXSize5 = this.bottomLeft;
                if (gXSize5 != null) {
                    fValueOf5 = Float.valueOf(gXSize5.getValueFloat());
                } else {
                    fValueOf5 = null;
                }
                GXSize gXSize6 = this.bottomRight;
                if (gXSize6 != null) {
                    fValueOf6 = Float.valueOf(gXSize6.getValueFloat());
                }
                if (Intrinsics.areEqual(fValueOf5, fValueOf6)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void setBottomLeft(GXSize gXSize) {
        this.bottomLeft = gXSize;
    }

    public final void setBottomRight(GXSize gXSize) {
        this.bottomRight = gXSize;
    }

    public final void setTopLeft(GXSize gXSize) {
        this.topLeft = gXSize;
    }

    public final void setTopRight(GXSize gXSize) {
        this.topRight = gXSize;
    }

    public GXRoundedCorner(GXSize gXSize, GXSize gXSize2, GXSize gXSize3, GXSize gXSize4) {
        this.topLeft = gXSize;
        this.topRight = gXSize2;
        this.bottomLeft = gXSize3;
        this.bottomRight = gXSize4;
    }
}
