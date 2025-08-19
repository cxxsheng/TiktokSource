package com.bytedance.android.live.base.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public final class LiveActivitiesPriority {

    @SerializedName("poke")
    public int LIZ;

    @SerializedName("pk")
    public int LIZIZ;

    @SerializedName("fansLuckyMoney")
    public int LIZJ;

    @SerializedName("luckyBag")
    public int LIZLLL;

    @SerializedName("luckyMoney")
    public int LJ;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public int LJFF;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveActivitiesPriority) {
            return CheckNpe.checkEqual(((LiveActivitiesPriority) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveActivitiesPriority:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public LiveActivitiesPriority() {
        this(450, 400, 350, 300, CameraPositionSearchWaitTime.DEFAULT, 100);
    }

    public LiveActivitiesPriority(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
