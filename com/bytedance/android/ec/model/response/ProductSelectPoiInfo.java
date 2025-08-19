package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductSelectPoiInfo implements Serializable {

    @SerializedName("address")
    public String address;

    @SerializedName("distance")
    public Double distance;

    @SerializedName("distance_desc")
    public String distanceDesc;
    public transient Map<String, ? extends Object> paramsObj;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("poi_phone")
    public String poiPhone;

    public final String getAddress() {
        return this.address;
    }

    public final Double getDistance() {
        return this.distance;
    }

    public final String getDistanceDesc() {
        return this.distanceDesc;
    }

    public final Map<String, Object> getParamsObj() {
        return this.paramsObj;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPoiPhone() {
        return this.poiPhone;
    }

    public final void setAddress(String str) {
        this.address = str;
    }

    public final void setDistance(Double d) {
        this.distance = d;
    }

    public final void setDistanceDesc(String str) {
        this.distanceDesc = str;
    }

    public final void setParamsObj(Map<String, ? extends Object> map) {
        this.paramsObj = map;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setPoiPhone(String str) {
        this.poiPhone = str;
    }

    public final boolean equals(ProductSelectPoiInfo productSelectPoiInfo) {
        String str;
        String str2;
        String str3 = this.poiId;
        String str4 = null;
        if (productSelectPoiInfo != null) {
            str = productSelectPoiInfo.poiId;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str3, str)) {
            String str5 = this.poiName;
            if (productSelectPoiInfo != null) {
                str2 = productSelectPoiInfo.poiName;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str5, str2)) {
                String str6 = this.distanceDesc;
                if (productSelectPoiInfo != null) {
                    str4 = productSelectPoiInfo.distanceDesc;
                }
                if (Intrinsics.areEqual(str6, str4)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
