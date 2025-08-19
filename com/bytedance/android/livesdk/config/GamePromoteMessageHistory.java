package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes25.dex */
public final class GamePromoteMessageHistory {

    @SerializedName("show_count")
    public final int LIZ;

    @SerializedName("show_timestamp")
    public final long LIZIZ;

    @SerializedName("dismiss_count")
    public final int LIZJ;

    @SerializedName("last_dismiss_timestamp")
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GamePromoteMessageHistory) {
            return CheckNpe.checkEqual(((GamePromoteMessageHistory) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GamePromoteMessageHistory:%s,%s,%s,%s", LIZ());
    }

    public final int getDismissCount() {
        return this.LIZJ;
    }

    public final long getLastDismissTimestamp() {
        return this.LIZLLL;
    }

    public final int getShowCount() {
        return this.LIZ;
    }

    public final long getShowTimestamp() {
        return this.LIZIZ;
    }

    public GamePromoteMessageHistory() {
        this(0, 0L, 0, 0L);
    }

    public GamePromoteMessageHistory(int i, long j, int i2, long j2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = j2;
    }

    public static GamePromoteMessageHistory copy$default(GamePromoteMessageHistory gamePromoteMessageHistory, int i, long j, int i2, long j2, int i3, Object obj) {
        long j3 = j2;
        int i4 = i2;
        long j4 = j;
        int i5 = i;
        if ((i3 & 1) != 0) {
            i5 = gamePromoteMessageHistory.LIZ;
        }
        if ((i3 & 2) != 0) {
            j4 = gamePromoteMessageHistory.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i4 = gamePromoteMessageHistory.LIZJ;
        }
        if ((i3 & 8) != 0) {
            j3 = gamePromoteMessageHistory.LIZLLL;
        }
        gamePromoteMessageHistory.getClass();
        return new GamePromoteMessageHistory(i5, j4, i4, j3);
    }
}
