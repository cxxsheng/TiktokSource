package com.bytedance.android.ec.model.live;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class ECInteractionCheckParam {

    @SerializedName("product_id")
    public final long LIZ;

    @SerializedName("product_index")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECInteractionCheckParam) {
            return CheckNpe.checkEqual(((ECInteractionCheckParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECInteractionCheckParam:%s,%s", LIZ());
    }

    public final int getIndex() {
        return this.LIZIZ;
    }

    public final long getProductId() {
        return this.LIZ;
    }

    public ECInteractionCheckParam() {
        this(0L, 0);
    }

    public ECInteractionCheckParam(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
