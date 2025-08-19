package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes52.dex */
public final class PaidLinkMicApplyParamModel implements IParamModel {

    @SerializedName("mode")
    public Integer LIZ;

    @SerializedName("position")
    public Integer LIZIZ;

    @SerializedName("after_follow")
    public Boolean LIZJ;

    @SerializedName("source_page")
    public String LIZLLL;

    @SerializedName("apply_source")
    public Integer LJ;

    @SerializedName("click_source")
    public String LJFF;

    @SerializedName("paid_count")
    public Integer LJI;

    @SerializedName("limit_time")
    public Integer LJII;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String LJIIIIZZ;

    @SerializedName("anonymous")
    public Boolean LJIIIZ;

    @SerializedName("current_mode")
    public Integer LJIIJ;

    @SerializedName("use_member_benefits")
    public Boolean LJIIJJI;

    @SerializedName("member_discount_amount")
    public Integer LJIIL;

    @SerializedName("paid_linkmic_discount_info")
    public PaidLinkMicApplyPaidLinkmicDiscountInfo LJIILIIL;

    public static final class PaidLinkMicApplyPaidLinkmicDiscountInfo {

        @SerializedName("discount_mode")
        public Integer LIZ;

        @SerializedName("discount_amount")
        public Integer LIZIZ;

        @SerializedName("discount_text")
        public String LIZJ;

        public final Integer getDiscount_amount() {
            return this.LIZIZ;
        }

        public final Integer getDiscount_mode() {
            return this.LIZ;
        }
    }

    public final Boolean getAnonymous() {
        return this.LJIIIZ;
    }

    public final Integer getCurrent_mode() {
        return this.LJIIJ;
    }

    public final Integer getLimit_time() {
        return this.LJII;
    }

    public final Integer getMember_discount_amount() {
        return this.LJIIL;
    }

    public final Integer getPaid_count() {
        return this.LJI;
    }

    public final PaidLinkMicApplyPaidLinkmicDiscountInfo getPaid_linkmic_discount_info() {
        return this.LJIILIIL;
    }

    public final String getReason() {
        return this.LJIIIIZZ;
    }

    public final Boolean getUse_member_benefits() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
