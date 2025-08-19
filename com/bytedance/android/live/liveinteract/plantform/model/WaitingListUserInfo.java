package com.bytedance.android.live.liveinteract.plantform.model;

import android.text.TextUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class WaitingListUserInfo extends FlexModelBase<IWaitingListUserInfo> implements IWaitingListUserInfo {

    @SerializedName("application_reason")
    public String applyReason;

    @SerializedName("apply_time_sec")
    public Long applyTimeSec;

    @SerializedName("fuzzy_fan_ticket_str")
    public String fuzzyFanTicketStr;

    @SerializedName("application_has_expired")
    public boolean hasExpired;

    @SerializedName("is_mutual_following")
    public boolean isMutualFollow;

    @SerializedName("last_7_days_gift_count_text")
    public String last7DaysGiftCountTxt;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public String getApplyReason() {
        return this.applyReason;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public Long getApplyTimeSec() {
        return this.applyTimeSec;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public String getFuzzyFanTicketStr() {
        return this.fuzzyFanTicketStr;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public String getLast7DaysGiftCountTxt() {
        return this.last7DaysGiftCountTxt;
    }

    public boolean hasExpired() {
        return this.hasExpired;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public boolean isHasExpired() {
        return this.hasExpired;
    }

    public boolean isIsMutualFollow() {
        return this.isMutualFollow;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public boolean isMutualFollow() {
        return this.isMutualFollow;
    }

    public WaitingListUserInfo() {
        super(IWaitingListUserInfo.class);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = (((this.hasExpired ? 1 : 0) * 37) + (this.isMutualFollow ? 1 : 0)) * 37;
        String str = this.applyReason;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 37;
        String str2 = this.last7DaysGiftCountTxt;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 37;
        String str3 = this.fuzzyFanTicketStr;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (i3 + iHashCode3) * 37;
        Long l = this.applyTimeSec;
        if (l != null) {
            iHashCode4 = l.hashCode();
        }
        return i4 + iHashCode4;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public void setApplyReason(String str) {
        this.applyReason = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public void setApplyTimeSec(Long l) {
        this.applyTimeSec = l;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public void setFuzzyFanTicketStr(String str) {
        this.fuzzyFanTicketStr = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public void setHasExpired(boolean z) {
        this.hasExpired = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public void setLast7DaysGiftCountTxt(String str) {
        this.last7DaysGiftCountTxt = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo
    public void setMutualFollow(boolean z) {
        this.isMutualFollow = z;
    }

    public boolean isEqual(WaitingListUserInfo waitingListUserInfo) {
        if (waitingListUserInfo == null || this.hasExpired != waitingListUserInfo.hasExpired || this.isMutualFollow != waitingListUserInfo.isMutualFollow || !TextUtils.equals(this.applyReason, waitingListUserInfo.applyReason) || !TextUtils.equals(this.last7DaysGiftCountTxt, waitingListUserInfo.last7DaysGiftCountTxt) || !TextUtils.equals(this.fuzzyFanTicketStr, waitingListUserInfo.fuzzyFanTicketStr) || !Objects.equals(this.applyTimeSec, waitingListUserInfo.applyTimeSec)) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WaitingListUserInfo waitingListUserInfo = (WaitingListUserInfo) obj;
        if (this.hasExpired == waitingListUserInfo.hasExpired && this.isMutualFollow == waitingListUserInfo.isMutualFollow && TextUtils.equals(this.applyReason, waitingListUserInfo.applyReason) && TextUtils.equals(this.last7DaysGiftCountTxt, waitingListUserInfo.last7DaysGiftCountTxt) && TextUtils.equals(this.fuzzyFanTicketStr, waitingListUserInfo.fuzzyFanTicketStr) && Objects.equals(this.applyTimeSec, waitingListUserInfo.applyTimeSec)) {
            return true;
        }
        return false;
    }
}
