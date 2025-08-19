package com.bytedance.android.live.liveinteract.plantform.model;

import android.text.TextUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class InviteListUserInfo extends FlexModelBase<IInviteListUserInfo> implements IInviteListUserInfo {

    @SerializedName("fuzzy_fan_ticket")
    public String fuzzyFanTicket;

    @SerializedName("is_active")
    public boolean isActive;

    @SerializedName("last_7_days_gift_count_text")
    public String last7DaysGiftCountTxt;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IInviteListUserInfo
    public String getFuzzyFanTicket() {
        return this.fuzzyFanTicket;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IInviteListUserInfo
    public String getLast7DaysGiftCountTxt() {
        return this.last7DaysGiftCountTxt;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IInviteListUserInfo
    public boolean isIsActive() {
        return this.isActive;
    }

    public InviteListUserInfo() {
        super(IInviteListUserInfo.class);
    }

    public int hashCode() {
        return Objects.hash(this.last7DaysGiftCountTxt, this.fuzzyFanTicket, Boolean.valueOf(this.isActive));
    }

    public boolean isEqual(InviteListUserInfo inviteListUserInfo) {
        if (inviteListUserInfo == null || !TextUtils.equals(this.last7DaysGiftCountTxt, inviteListUserInfo.last7DaysGiftCountTxt) || !TextUtils.equals(this.fuzzyFanTicket, inviteListUserInfo.fuzzyFanTicket) || this.isActive != inviteListUserInfo.isActive) {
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
        InviteListUserInfo inviteListUserInfo = (InviteListUserInfo) obj;
        if (TextUtils.equals(this.last7DaysGiftCountTxt, inviteListUserInfo.last7DaysGiftCountTxt) && TextUtils.equals(this.fuzzyFanTicket, inviteListUserInfo.fuzzyFanTicket) && this.isActive == inviteListUserInfo.isActive) {
            return true;
        }
        return false;
    }
}
