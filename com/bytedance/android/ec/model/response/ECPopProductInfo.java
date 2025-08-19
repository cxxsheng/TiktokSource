package com.bytedance.android.ec.model.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class ECPopProductInfo {

    @SerializedName("promotion_id")
    public final long LIZ;

    @SerializedName("product_id")
    public final long LIZIZ;

    @SerializedName("explain_time")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECPopProductInfo) {
            return CheckNpe.checkEqual(((ECPopProductInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECPopProductInfo:%s,%s,%s", LIZ());
    }

    public final long getExplainTime() {
        return this.LIZJ;
    }

    public final long getProductId() {
        return this.LIZIZ;
    }

    public final long getPromotionId() {
        return this.LIZ;
    }

    public final String toJsonString() {
        try {
            return new Gson().toJson(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.mo.res4.ecp12", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public ECPopProductInfo(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
