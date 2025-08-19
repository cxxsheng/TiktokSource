package com.bytedance.android.gamecp.business.download.ai;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public final class AiIntroStatus {

    @SerializedName("game")
    public final int gameStatus;

    @SerializedName("prop")
    public final int propStatus;

    @SerializedName("reserve")
    public final int reserveStatus;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.gameStatus), Integer.valueOf(this.propStatus), Integer.valueOf(this.reserveStatus)};
    }

    public final AiIntroStatus copy(int i, int i2, int i3) {
        return new AiIntroStatus(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AiIntroStatus) {
            return CheckNpe.checkEqual(((AiIntroStatus) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AiIntroStatus:%s,%s,%s", getObjects());
    }

    public final int getGameStatus() {
        return this.gameStatus;
    }

    public final int getPropStatus() {
        return this.propStatus;
    }

    public final int getReserveStatus() {
        return this.reserveStatus;
    }

    public AiIntroStatus() {
        this(0, 0, 0);
    }

    public AiIntroStatus(int i, int i2, int i3) {
        this.gameStatus = i;
        this.propStatus = i2;
        this.reserveStatus = i3;
    }
}
