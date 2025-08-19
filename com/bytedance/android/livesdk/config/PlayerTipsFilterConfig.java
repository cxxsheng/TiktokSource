package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class PlayerTipsFilterConfig {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final PlayerTipsFilterConfig copy(int i, int i2, long j) {
        return new PlayerTipsFilterConfig(j, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayerTipsFilterConfig) {
            return CheckNpe.checkEqual(((PlayerTipsFilterConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayerTipsFilterConfig:%s,%s,%s", getObjects());
    }

    public final int getCloseTimes() {
        return this.LIZJ;
    }

    public final int getShowTimes() {
        return this.LIZIZ;
    }

    public final long getShowTimestamp() {
        return this.LIZ;
    }

    public PlayerTipsFilterConfig() {
        this(0L, 0, 0);
    }

    public PlayerTipsFilterConfig(long j, int i, int i2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
