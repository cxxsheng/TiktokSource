package com.bytedance.android.ecom.arch.slice.render.widget.css.gradient;

import X.C1759000vlX;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class BgGradientInputInfo {
    public final float LIZ;
    public final List<C1759000vlX> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BgGradientInputInfo) {
            return CheckNpe.checkEqual(((BgGradientInputInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BgGradientInputInfo:%s,%s", LIZ());
    }

    public BgGradientInputInfo(float f, List<C1759000vlX> list) {
        this.LIZ = f;
        this.LIZIZ = list;
    }
}
