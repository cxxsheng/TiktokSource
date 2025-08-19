package com.bytedance.android.live.broadcast.model;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class RoomCreateBlockExtra extends Extra {

    @SerializedName("is_phone_binded")
    public Boolean isPhoneBinded;

    @SerializedName("live_agreement")
    public Boolean liveAgreement;

    @SerializedName("live_answer")
    public Boolean liveAnswer;

    @SerializedName("ticket")
    public String ticket;

    @SerializedName("unique_id")
    public String uniqueId;

    @SerializedName("verify_risklevel")
    public Integer verifyRiskLevel;

    @SerializedName("block_dialog_info")
    public String blockDialogInfo = "";

    @SerializedName("create_block_detail")
    public String createBlockDetail = "";

    @SerializedName("realname_verify")
    public Integer realNameVerify = 0;

    public final String getBlockDialogInfo() {
        return this.blockDialogInfo;
    }

    public final String getCreateBlockDetail() {
        return this.createBlockDetail;
    }

    public final Boolean getLiveAgreement() {
        return this.liveAgreement;
    }

    public final Boolean getLiveAnswer() {
        return this.liveAnswer;
    }

    public final Integer getRealNameVerify() {
        return this.realNameVerify;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final Integer getVerifyRiskLevel() {
        return this.verifyRiskLevel;
    }

    public final Boolean isPhoneBinded() {
        return this.isPhoneBinded;
    }

    public RoomCreateBlockExtra() {
        Boolean bool = Boolean.FALSE;
        this.isPhoneBinded = bool;
        this.liveAgreement = bool;
        this.liveAnswer = Boolean.TRUE;
        this.uniqueId = "";
        this.ticket = "";
        this.verifyRiskLevel = 0;
    }

    public final void setBlockDialogInfo(String str) {
        this.blockDialogInfo = str;
    }

    public final void setCreateBlockDetail(String str) {
        this.createBlockDetail = str;
    }

    public final void setLiveAgreement(Boolean bool) {
        this.liveAgreement = bool;
    }

    public final void setLiveAnswer(Boolean bool) {
        this.liveAnswer = bool;
    }

    public final void setPhoneBinded(Boolean bool) {
        this.isPhoneBinded = bool;
    }

    public final void setRealNameVerify(Integer num) {
        this.realNameVerify = num;
    }

    public final void setTicket(String str) {
        this.ticket = str;
    }

    public final void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public final void setVerifyRiskLevel(Integer num) {
        this.verifyRiskLevel = num;
    }
}
