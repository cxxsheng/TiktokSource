package com.bytedance.android.live.base.model.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public class LiveCouponMeta {

    @SerializedName("avatar")
    public String avatar;

    @SerializedName("can_continue_apply")
    public boolean canContinueApply;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("coupon_meta_id")
    public String couponMetaId;

    @SerializedName("coupon_name")
    public String couponName;

    @SerializedName("coupon_reset")
    public boolean couponReset;

    @SerializedName("coupon_source")
    public int couponSource;

    @SerializedName("coupon_status")
    public boolean couponStatus;

    @SerializedName("coupon_string")
    public String couponString;

    @SerializedName("credit")
    public long credit;

    @SerializedName("discount")
    public double discount;

    @SerializedName("end_apply_time")
    public String endApplyTime;

    @SerializedName("expire_time")
    public String expireTime;

    @SerializedName("expire_time_timestamp")
    public long expireTimeStamp;

    @SerializedName("has_applied")
    public long hasApplied;

    @SerializedName("has_available_goods")
    public boolean hasAvailableGoods;

    @SerializedName("is_show")
    public long isShow;

    @SerializedName("kol_uid")
    public long kolUid;

    @SerializedName("left_amount")
    public long leftAmount;

    @SerializedName("live_coupon_status")
    public int liveCouponStatus;

    @SerializedName("max_apply_times")
    public long maxApplyTimes;

    @SerializedName("max_discount_limit")
    public long maxDiscountLimit;

    @SerializedName("pay_type")
    public long payType;

    @SerializedName("period_type")
    public long periodType;

    @SerializedName("platform_sub_type")
    public long platformSubType;

    @SerializedName("product_ids")
    public List<Long> productIds;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shop_logo")
    public String shopLogo;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("start_apply_time")
    public String startApplyTime;

    @SerializedName("start_time")
    public String startTime;

    @SerializedName("start_time_timestamp")
    public long startTimeStamp;

    @SerializedName("status")
    public long status;

    @SerializedName("threshold")
    public long threshold;

    @SerializedName("total_amount")
    public long totalAmount;

    @SerializedName("type")
    public long type;

    @SerializedName("type_detail")
    public String typeDetail;

    @SerializedName("type_string")
    public String typeString;

    @SerializedName("type_title")
    public String typeTitle;

    @SerializedName("url")
    public String url;

    @SerializedName("user_apply_times")
    public long userApplyTimes;

    @SerializedName("valid_period")
    public long validPeriod;

    @SerializedName("what_coupon")
    public String whatCoupon;

    public String getAvatar() {
        return this.avatar;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public String getCouponMetaId() {
        return this.couponMetaId;
    }

    public String getCouponName() {
        return this.couponName;
    }

    public int getCouponSource() {
        return this.couponSource;
    }

    public String getCouponString() {
        return this.couponString;
    }

    public long getCredit() {
        return this.credit;
    }

    public double getDiscount() {
        return this.discount;
    }

    public String getEndApplyTime() {
        return this.endApplyTime;
    }

    public String getExpireTime() {
        return this.expireTime;
    }

    public long getExpireTimeStamp() {
        return this.expireTimeStamp;
    }

    public long getHasApplied() {
        return this.hasApplied;
    }

    public long getIsShow() {
        return this.isShow;
    }

    public long getKolUid() {
        return this.kolUid;
    }

    public long getLeftAmount() {
        return this.leftAmount;
    }

    public int getLiveCouponStatus() {
        return this.liveCouponStatus;
    }

    public long getMaxApplyTimes() {
        return this.maxApplyTimes;
    }

    public long getMaxDiscountLimit() {
        return this.maxDiscountLimit;
    }

    public long getPayType() {
        return this.payType;
    }

    public long getPeriodType() {
        return this.periodType;
    }

    public long getPlatformSubType() {
        return this.platformSubType;
    }

    public List<Long> getProductIds() {
        return this.productIds;
    }

    public String getShopId() {
        return this.shopId;
    }

    public String getShopLogo() {
        return this.shopLogo;
    }

    public String getShopName() {
        return this.shopName;
    }

    public String getStartApplyTime() {
        return this.startApplyTime;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public long getStartTimeStamp() {
        return this.startTimeStamp;
    }

    public long getStatus() {
        return this.status;
    }

    public long getThreshold() {
        return this.threshold;
    }

    public long getTotalAmount() {
        return this.totalAmount;
    }

    public long getType() {
        return this.type;
    }

    public String getTypeDetail() {
        return this.typeDetail;
    }

    public String getTypeString() {
        return this.typeString;
    }

    public String getTypeTitle() {
        return this.typeTitle;
    }

    public String getUrl() {
        return this.url;
    }

    public long getUserApplyTimes() {
        return this.userApplyTimes;
    }

    public long getValidPeriod() {
        return this.validPeriod;
    }

    public String getWhatCoupon() {
        return this.whatCoupon;
    }

    public boolean isCanContinueApply() {
        return this.canContinueApply;
    }

    public boolean isCouponReset() {
        return this.couponReset;
    }

    public boolean isCouponStatus() {
        return this.couponStatus;
    }

    public boolean isHasAvailableGoods() {
        return this.hasAvailableGoods;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setCanContinueApply(boolean z) {
        this.canContinueApply = z;
    }

    public void setChannelId(long j) {
        this.channelId = j;
    }

    public void setCouponMetaId(String str) {
        this.couponMetaId = str;
    }

    public void setCouponName(String str) {
        this.couponName = str;
    }

    public void setCouponReset(boolean z) {
        this.couponReset = z;
    }

    public void setCouponSource(int i) {
        this.couponSource = i;
    }

    public void setCouponStatus(boolean z) {
        this.couponStatus = z;
    }

    public void setCouponString(String str) {
        this.couponString = str;
    }

    public void setCredit(long j) {
        this.credit = j;
    }

    public void setDiscount(double d) {
        this.discount = d;
    }

    public void setEndApplyTime(String str) {
        this.endApplyTime = str;
    }

    public void setExpireTime(String str) {
        this.expireTime = str;
    }

    public void setExpireTimeStamp(long j) {
        this.expireTimeStamp = j;
    }

    public void setHasApplied(long j) {
        this.hasApplied = j;
    }

    public void setHasAvailableGoods(boolean z) {
        this.hasAvailableGoods = z;
    }

    public void setIsShow(long j) {
        this.isShow = j;
    }

    public void setKolUid(long j) {
        this.kolUid = j;
    }

    public void setLeftAmount(long j) {
        this.leftAmount = j;
    }

    public void setLiveCouponStatus(int i) {
        this.liveCouponStatus = i;
    }

    public void setMaxApplyTimes(long j) {
        this.maxApplyTimes = j;
    }

    public void setMaxDiscountLimit(long j) {
        this.maxDiscountLimit = j;
    }

    public void setPayType(long j) {
        this.payType = j;
    }

    public void setPeriodType(long j) {
        this.periodType = j;
    }

    public void setPlatformSubType(long j) {
        this.platformSubType = j;
    }

    public void setProductIds(List<Long> list) {
        this.productIds = list;
    }

    public void setShopId(String str) {
        this.shopId = str;
    }

    public void setShopLogo(String str) {
        this.shopLogo = str;
    }

    public void setShopName(String str) {
        this.shopName = str;
    }

    public void setStartApplyTime(String str) {
        this.startApplyTime = str;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public void setStartTimeStamp(long j) {
        this.startTimeStamp = j;
    }

    public void setStatus(long j) {
        this.status = j;
    }

    public void setThreshold(long j) {
        this.threshold = j;
    }

    public void setTotalAmount(long j) {
        this.totalAmount = j;
    }

    public void setType(long j) {
        this.type = j;
    }

    public void setTypeDetail(String str) {
        this.typeDetail = str;
    }

    public void setTypeString(String str) {
        this.typeString = str;
    }

    public void setTypeTitle(String str) {
        this.typeTitle = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUserApplyTimes(long j) {
        this.userApplyTimes = j;
    }

    public void setValidPeriod(long j) {
        this.validPeriod = j;
    }

    public void setWhatCoupon(String str) {
        this.whatCoupon = str;
    }
}
