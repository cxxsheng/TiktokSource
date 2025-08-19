package com.bytedance.android.live.ai.impl.services.losspredict;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class LossStrategy {

    @SerializedName("quit_room")
    public final int quitRoom;

    @SerializedName("range_sec")
    public final int rangeSecond;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), Integer.valueOf(this.quitRoom), Integer.valueOf(this.rangeSecond)};
    }

    public final LossStrategy copy(int i, int i2, int i3) {
        return new LossStrategy(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LossStrategy) {
            return CheckNpe.checkEqual(((LossStrategy) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LossStrategy:%s,%s,%s", getObjects());
    }

    public final int getQuitRoom() {
        return this.quitRoom;
    }

    public final int getRangeSecond() {
        return this.rangeSecond;
    }

    public final int getType() {
        return this.type;
    }

    public LossStrategy() {
        this(0, 0, 0);
    }

    public LossStrategy(int i, int i2, int i3) {
        this.type = i;
        this.quitRoom = i2;
        this.rangeSecond = i3;
    }
}
