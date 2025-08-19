package com.bytedance.android.ad.sheo.components;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GradientInfo {
    public final int angle;
    public final String[] colors;
    public final float[] locations;

    public final GradientInfo copy(int i, String[] colors, float[] locations) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(locations, "locations");
        return new GradientInfo(i, colors, locations);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GradientInfo)) {
            return false;
        }
        GradientInfo gradientInfo = (GradientInfo) obj;
        return this.angle == gradientInfo.angle && Intrinsics.areEqual(this.colors, gradientInfo.colors) && Intrinsics.areEqual(this.locations, gradientInfo.locations);
    }

    public int hashCode() {
        return (((this.angle * 31) + Arrays.hashCode(this.colors)) * 31) + Arrays.hashCode(this.locations);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GradientInfo(angle=");
        sb.append(this.angle);
        sb.append(", colors=");
        sb.append(Arrays.toString(this.colors));
        sb.append(", locations=");
        sb.append(Arrays.toString(this.locations));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAngle() {
        return this.angle;
    }

    public final String[] getColors() {
        return this.colors;
    }

    public final float[] getLocations() {
        return this.locations;
    }

    public GradientInfo(int i, String[] colors, float[] locations) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(locations, "locations");
        this.angle = i;
        this.colors = colors;
        this.locations = locations;
    }
}
