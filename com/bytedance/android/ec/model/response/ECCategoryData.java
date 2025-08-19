package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class ECCategoryData implements Serializable {

    @SerializedName("first_cid")
    public final long firstCid;

    @SerializedName("fourth_cid")
    public final long fourthCid;

    @SerializedName("second_cid")
    public final long secondCid;

    @SerializedName("third_cid")
    public final long thirdCid;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.firstCid), Long.valueOf(this.secondCid), Long.valueOf(this.thirdCid), Long.valueOf(this.fourthCid)};
    }

    public final ECCategoryData copy(long j, long j2, long j3, long j4) {
        return new ECCategoryData(j, j2, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECCategoryData) {
            return CheckNpe.checkEqual(((ECCategoryData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECCategoryData:%s,%s,%s,%s", getObjects());
    }

    public final long getFirstCid() {
        return this.firstCid;
    }

    public final long getFourthCid() {
        return this.fourthCid;
    }

    public final long getSecondCid() {
        return this.secondCid;
    }

    public final long getThirdCid() {
        return this.thirdCid;
    }

    public ECCategoryData() {
        this(0L, 0L, 0L, 0L);
    }

    public ECCategoryData(long j, long j2, long j3, long j4) {
        this.firstCid = j;
        this.secondCid = j2;
        this.thirdCid = j3;
        this.fourthCid = j4;
    }
}
