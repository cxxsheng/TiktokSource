package com.bytedance.android.ec.model.response.anchorv3;

import X.C0NCF;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommerceGoodCoupon implements Serializable {
    public static final C0NCF Companion = new Object() { // from class: X.0NCF
    };

    @SerializedName("apply_type")
    public String applyType;

    @SerializedName("coupon_meta_id")
    public String couponMetaId;

    @SerializedName("coupon_name")
    public String couponName;

    @SerializedName("coupon_range")
    public String couponRange;

    @SerializedName("credit")
    public int credit;

    @SerializedName("discount")
    public Float discount;

    @SerializedName("discount_limit")
    public Integer discountLimit;

    @SerializedName("expire_time")
    public long expireTime;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("is_autoapply")
    public boolean isAutoApply;

    @SerializedName("period_type")
    public Integer periodType;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("threshold")
    public long threshold;

    @SerializedName("type")
    public int type;

    @SerializedName("valid_period")
    public Integer validPeriod;

    public final CommerceGoodCoupon copy(String str, int i, String str2, String str3, long j, int i2, long j2, long j3, Float f, Integer num, String str4, String str5, Integer num2, Integer num3, boolean z, String str6) {
        return new CommerceGoodCoupon(str, i, str2, str3, j, i2, j2, j3, f, num, str4, str5, num2, num3, z, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceGoodCoupon)) {
            return false;
        }
        CommerceGoodCoupon commerceGoodCoupon = (CommerceGoodCoupon) obj;
        return Intrinsics.areEqual(this.couponMetaId, commerceGoodCoupon.couponMetaId) && this.type == commerceGoodCoupon.type && Intrinsics.areEqual(this.couponName, commerceGoodCoupon.couponName) && Intrinsics.areEqual(this.shopName, commerceGoodCoupon.shopName) && this.threshold == commerceGoodCoupon.threshold && this.credit == commerceGoodCoupon.credit && this.startTime == commerceGoodCoupon.startTime && this.expireTime == commerceGoodCoupon.expireTime && Intrinsics.areEqual((Object) this.discount, (Object) commerceGoodCoupon.discount) && Intrinsics.areEqual(this.discountLimit, commerceGoodCoupon.discountLimit) && Intrinsics.areEqual(this.couponRange, commerceGoodCoupon.couponRange) && Intrinsics.areEqual(this.applyType, commerceGoodCoupon.applyType) && Intrinsics.areEqual(this.periodType, commerceGoodCoupon.periodType) && Intrinsics.areEqual(this.validPeriod, commerceGoodCoupon.validPeriod) && this.isAutoApply == commerceGoodCoupon.isAutoApply && Intrinsics.areEqual(this.extra, commerceGoodCoupon.extra);
    }

    public int hashCode() {
        String str = this.couponMetaId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31;
        String str2 = this.couponName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shopName;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.threshold;
        int i = (((((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.credit) * 31;
        long j2 = this.startTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.expireTime;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Float f = this.discount;
        int iHashCode4 = (i3 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.discountLimit;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.couponRange;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.applyType;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.periodType;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.validPeriod;
        int iHashCode9 = (((iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31) + (this.isAutoApply ? 1231 : 1237)) * 31;
        String str6 = this.extra;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "CommerceGoodCoupon(couponMetaId=" + this.couponMetaId + ", type=" + this.type + ", couponName=" + this.couponName + ", shopName=" + this.shopName + ", threshold=" + this.threshold + ", credit=" + this.credit + ", startTime=" + this.startTime + ", expireTime=" + this.expireTime + ", discount=" + this.discount + ", discountLimit=" + this.discountLimit + ", couponRange=" + this.couponRange + ", applyType=" + this.applyType + ", periodType=" + this.periodType + ", validPeriod=" + this.validPeriod + ", isAutoApply=" + this.isAutoApply + ", extra=" + this.extra + ')';
    }

    public final String getApplyType() {
        return this.applyType;
    }

    public final String getCouponMetaId() {
        return this.couponMetaId;
    }

    public final String getCouponName() {
        return this.couponName;
    }

    public final String getCouponRange() {
        return this.couponRange;
    }

    public final int getCredit() {
        return this.credit;
    }

    public final Float getDiscount() {
        return this.discount;
    }

    public final Integer getDiscountLimit() {
        return this.discountLimit;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Integer getPeriodType() {
        return this.periodType;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final long getThreshold() {
        return this.threshold;
    }

    public final int getType() {
        return this.type;
    }

    public final Integer getValidPeriod() {
        return this.validPeriod;
    }

    public final boolean isAutoApply() {
        return this.isAutoApply;
    }

    public CommerceGoodCoupon() {
        this("", 0, "", "", 0L, 0, 0L, 0L, Float.valueOf(0.0f), 0, "", "", 1, 0, false, "");
    }

    public final void setApplyType(String str) {
        this.applyType = str;
    }

    public final void setAutoApply(boolean z) {
        this.isAutoApply = z;
    }

    public final void setCouponMetaId(String str) {
        this.couponMetaId = str;
    }

    public final void setCouponName(String str) {
        this.couponName = str;
    }

    public final void setCouponRange(String str) {
        this.couponRange = str;
    }

    public final void setCredit(int i) {
        this.credit = i;
    }

    public final void setDiscount(Float f) {
        this.discount = f;
    }

    public final void setDiscountLimit(Integer num) {
        this.discountLimit = num;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setPeriodType(Integer num) {
        this.periodType = num;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setThreshold(long j) {
        this.threshold = j;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setValidPeriod(Integer num) {
        this.validPeriod = num;
    }

    public CommerceGoodCoupon(String str, int i, String str2, String str3, long j, int i2, long j2, long j3, Float f, Integer num, String str4, String str5, Integer num2, Integer num3, boolean z, String str6) {
        this.couponMetaId = str;
        this.type = i;
        this.couponName = str2;
        this.shopName = str3;
        this.threshold = j;
        this.credit = i2;
        this.startTime = j2;
        this.expireTime = j3;
        this.discount = f;
        this.discountLimit = num;
        this.couponRange = str4;
        this.applyType = str5;
        this.periodType = num2;
        this.validPeriod = num3;
        this.isAutoApply = z;
        this.extra = str6;
    }
}
