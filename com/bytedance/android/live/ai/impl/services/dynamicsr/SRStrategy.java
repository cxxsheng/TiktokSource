package com.bytedance.android.live.ai.impl.services.dynamicsr;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class SRStrategy {

    @SerializedName("cache_count")
    public final int cacheCount;

    @SerializedName("super_resolution")
    public final int superResolution;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.superResolution), Integer.valueOf(this.type), Integer.valueOf(this.cacheCount)};
    }

    public final SRStrategy copy(int i, int i2, int i3) {
        return new SRStrategy(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SRStrategy) {
            return CheckNpe.checkEqual(((SRStrategy) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SRStrategy:%s,%s,%s", getObjects());
    }

    public final int getCacheCount() {
        return this.cacheCount;
    }

    public final int getSuperResolution() {
        return this.superResolution;
    }

    public final int getType() {
        return this.type;
    }

    public SRStrategy() {
        this(0, 0, -1);
    }

    public SRStrategy(int i, int i2, int i3) {
        this.superResolution = i;
        this.type = i2;
        this.cacheCount = i3;
    }
}
