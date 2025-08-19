package com.bytedance.android.livesdk.config;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes25.dex */
public final class PreviewVideoBWTestConfig {
    public final boolean LIZ;

    public PreviewVideoBWTestConfig() {
        this(false, false, 3, null);
    }

    public final boolean getInfinite() {
        return this.LIZ;
    }

    public PreviewVideoBWTestConfig(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this.LIZ = (i & 1) != 0 ? false : z;
    }
}
