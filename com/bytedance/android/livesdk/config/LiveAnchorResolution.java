package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class LiveAnchorResolution {
    public final int live_anchor_clarity_alert_duration;
    public final int live_anchor_clarity_frozen_duration;
    public final boolean live_anchor_clarity_open;
    public final boolean live_anchor_guide_clarity_open;
    public final boolean live_anchor_support_media;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.live_anchor_clarity_open), Boolean.valueOf(this.live_anchor_guide_clarity_open), Integer.valueOf(this.live_anchor_clarity_frozen_duration), Integer.valueOf(this.live_anchor_clarity_alert_duration), Boolean.valueOf(this.live_anchor_support_media)};
    }

    public final LiveAnchorResolution copy(boolean z, boolean z2, int i, int i2, boolean z3) {
        return new LiveAnchorResolution(z, z2, i, i2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveAnchorResolution) {
            return CheckNpe.checkEqual(((LiveAnchorResolution) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveAnchorResolution:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getLive_anchor_clarity_alert_duration() {
        return this.live_anchor_clarity_alert_duration;
    }

    public final int getLive_anchor_clarity_frozen_duration() {
        return this.live_anchor_clarity_frozen_duration;
    }

    public final boolean getLive_anchor_clarity_open() {
        return this.live_anchor_clarity_open;
    }

    public final boolean getLive_anchor_guide_clarity_open() {
        return this.live_anchor_guide_clarity_open;
    }

    public final boolean getLive_anchor_support_media() {
        return this.live_anchor_support_media;
    }

    public LiveAnchorResolution() {
        this(true, true, 15, 5, true);
    }

    public LiveAnchorResolution(boolean z, boolean z2, int i, int i2, boolean z3) {
        this.live_anchor_clarity_open = z;
        this.live_anchor_guide_clarity_open = z2;
        this.live_anchor_clarity_frozen_duration = i;
        this.live_anchor_clarity_alert_duration = i2;
        this.live_anchor_support_media = z3;
    }
}
