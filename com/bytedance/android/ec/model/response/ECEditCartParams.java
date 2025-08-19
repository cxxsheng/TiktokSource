package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECEditCartParams implements Serializable {

    @SerializedName("edit_req_param")
    public final String editReqParam;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("single_sku_id")
    public final String singleSkuId;

    @SerializedName("track_extra")
    public final String trackExtra;

    public final ECEditCartParams copy(String str, String str2, String str3, String str4) {
        return new ECEditCartParams(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECEditCartParams)) {
            return false;
        }
        ECEditCartParams eCEditCartParams = (ECEditCartParams) obj;
        return Intrinsics.areEqual(this.path, eCEditCartParams.path) && Intrinsics.areEqual(this.editReqParam, eCEditCartParams.editReqParam) && Intrinsics.areEqual(this.singleSkuId, eCEditCartParams.singleSkuId) && Intrinsics.areEqual(this.trackExtra, eCEditCartParams.trackExtra);
    }

    public int hashCode() {
        String str = this.path;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.editReqParam;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.singleSkuId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.trackExtra;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECEditCartParams(path=");
        sb.append(this.path);
        sb.append(", editReqParam=");
        sb.append(this.editReqParam);
        sb.append(", singleSkuId=");
        sb.append(this.singleSkuId);
        sb.append(", trackExtra=");
        sb.append(this.trackExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEditReqParam() {
        return this.editReqParam;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getSingleSkuId() {
        return this.singleSkuId;
    }

    public final String getTrackExtra() {
        return this.trackExtra;
    }

    public ECEditCartParams() {
        this(null, null, null, null);
    }

    public ECEditCartParams(String str, String str2, String str3, String str4) {
        this.path = str;
        this.editReqParam = str2;
        this.singleSkuId = str3;
        this.trackExtra = str4;
    }
}
