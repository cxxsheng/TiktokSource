package com.alibaba.gaiax.template;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes46.dex */
public final class GXMeasureSize {
    public Float height;
    public Float width;

    private Object[] getObjects() {
        return new Object[]{this.width, this.height};
    }

    public final GXMeasureSize copy(Float f, Float f2) {
        return new GXMeasureSize(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXMeasureSize) {
            return CheckNpe.checkEqual(((GXMeasureSize) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXMeasureSize:%s,%s", getObjects());
    }

    public final Float getHeight() {
        return this.height;
    }

    public final Float getWidth() {
        return this.width;
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }

    public GXMeasureSize(Float f, Float f2) {
        this.width = f;
        this.height = f2;
    }
}
