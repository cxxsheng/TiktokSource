package com.bytedance.android.ec.host.api.location;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes38.dex */
public final class ECLocation {
    public final double LIZ;
    public final double LIZIZ;

    public final double getLatitude() {
        return this.LIZ;
    }

    public final double getLongitude() {
        return this.LIZIZ;
    }

    public ECLocation() {
        this(0.0d, 0.0d);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lat=");
        sb.append(this.LIZ);
        sb.append(",long=");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public ECLocation(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
