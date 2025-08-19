package com.bytedance.android.ec.model.live.ligo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DynamicRegion {

    @SerializedName("region_name")
    public final String LIZ;

    @SerializedName("dynamic_type")
    public final int LIZIZ;

    @SerializedName("template_url")
    public final String LIZJ;

    @SerializedName("region_param")
    public final String LIZLLL;

    @SerializedName("region_type")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicRegion)) {
            return false;
        }
        DynamicRegion dynamicRegion = (DynamicRegion) obj;
        return Intrinsics.areEqual(this.LIZ, dynamicRegion.LIZ) && this.LIZIZ == dynamicRegion.LIZIZ && Intrinsics.areEqual(this.LIZJ, dynamicRegion.LIZJ) && Intrinsics.areEqual(this.LIZLLL, dynamicRegion.LIZLLL) && this.LJ == dynamicRegion.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicRegion(regionName=");
        sb.append(this.LIZ);
        sb.append(", dynamicType=");
        sb.append(this.LIZIZ);
        sb.append(", templateUrl=");
        sb.append(this.LIZJ);
        sb.append(", regionParams=");
        sb.append(this.LIZLLL);
        sb.append(", regionType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDynamicType() {
        return this.LIZIZ;
    }

    public final String getRegionName() {
        return this.LIZ;
    }

    public final String getRegionParams() {
        return this.LIZLLL;
    }

    public final int getRegionType() {
        return this.LJ;
    }

    public final String getTemplateUrl() {
        return this.LIZJ;
    }

    public DynamicRegion() {
        this(null, DynamicType.UNKNOWN.getValue(), null, null, 0);
    }

    public DynamicRegion(String str, int i, String str2, String str3, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i2;
    }
}
