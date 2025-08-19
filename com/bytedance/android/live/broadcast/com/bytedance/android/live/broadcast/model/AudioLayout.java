package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AudioLayout {
    public final long view_id;
    public final float volume;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.view_id), Float.valueOf(this.volume)};
    }

    public final AudioLayout copy(long j, float f) {
        return new AudioLayout(j, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AudioLayout) {
            return CheckNpe.checkEqual(((AudioLayout) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AudioLayout:%s,%s", getObjects());
    }

    public final long getView_id() {
        return this.view_id;
    }

    public final float getVolume() {
        return this.volume;
    }

    public AudioLayout(long j, float f) {
        this.view_id = j;
        this.volume = f;
    }
}
