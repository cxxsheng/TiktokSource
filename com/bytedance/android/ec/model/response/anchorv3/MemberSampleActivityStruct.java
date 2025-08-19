package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class MemberSampleActivityStruct implements Serializable, IPromotionActivityStruct {

    @SerializedName("begin_time")
    public final Long beginTime;

    @SerializedName("current_time")
    public final Long currentTime;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("id")
    public final Long id;

    @SerializedName("pre_begin_time")
    public final Long preBeginTime;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String reason;

    @SerializedName("reason_type")
    public final Long reasonType;

    @Override // com.bytedance.android.ec.model.response.anchorv3.IPromotionActivityStruct
    public Long getActivityBeginTime() {
        return this.beginTime;
    }

    @Override // com.bytedance.android.ec.model.response.anchorv3.IPromotionActivityStruct
    public Long getActivityCurrentTime() {
        return this.currentTime;
    }

    @Override // com.bytedance.android.ec.model.response.anchorv3.IPromotionActivityStruct
    public Long getActivityEndTime() {
        return this.endTime;
    }

    @Override // com.bytedance.android.ec.model.response.anchorv3.IPromotionActivityStruct
    public Long getActivityId() {
        return this.id;
    }

    @Override // com.bytedance.android.ec.model.response.anchorv3.IPromotionActivityStruct
    public Long getActivityPreBeginTime() {
        return this.preBeginTime;
    }

    public final Long getBeginTime() {
        return this.beginTime;
    }

    public final Long getCurrentTime() {
        return this.currentTime;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getId() {
        return this.id;
    }

    public final Long getPreBeginTime() {
        return this.preBeginTime;
    }

    public final String getReason() {
        return this.reason;
    }

    public final Long getReasonType() {
        return this.reasonType;
    }
}
