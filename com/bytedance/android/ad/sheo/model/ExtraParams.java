package com.bytedance.android.ad.sheo.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class ExtraParams {
    public boolean useSystemImage;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.useSystemImage)};
    }

    public final ExtraParams copy(boolean z) {
        return new ExtraParams(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExtraParams) {
            return CheckNpe.checkEqual(((ExtraParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ExtraParams:%s", getObjects());
    }

    public final boolean getUseSystemImage() {
        return this.useSystemImage;
    }

    public ExtraParams() {
        this(false);
    }

    public final void setUseSystemImage(boolean z) {
        this.useSystemImage = z;
    }

    public ExtraParams(boolean z) {
        this.useSystemImage = z;
    }
}
