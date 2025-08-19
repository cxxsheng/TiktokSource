package com.bytedance.android.ec.model.response;

import X.C0NCD;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECFloatWindowInfo implements Serializable {
    public static final C0NCD Companion = new Object() { // from class: X.0NCD
    };
    public static final long serialVersionUID = 1;

    @SerializedName("detail_info")
    public ECFloatWindowDetailInfo detailInfo;

    @SerializedName("keep_time")
    public Long keepTime;

    @SerializedName("status")
    public Integer status;

    @SerializedName("type")
    public Integer type;

    public final ECFloatWindowDetailInfo getDetailInfo() {
        return this.detailInfo;
    }

    public final Long getKeepTime() {
        return this.keepTime;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getInfoType() {
        Integer num = this.type;
        if (num != null) {
            if (num.intValue() == 1) {
                return "size";
            }
            if (num.intValue() == 2) {
                return "attribute";
            }
            return "";
        }
        return "";
    }

    public final void setDetailInfo(ECFloatWindowDetailInfo eCFloatWindowDetailInfo) {
        this.detailInfo = eCFloatWindowDetailInfo;
    }

    public final void setKeepTime(Long l) {
        this.keepTime = l;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
