package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECApiData;
import kotlin.jvm.JvmStatic;

/* loaded from: classes53.dex */
public final class ECCheckPayNotificationVO extends ECApiData {
    public static final Companion Companion = new Companion();
    public long countDownMinute;
    public int hasStock;
    public String msgTemplate = "";
    public long nextReleaseTime;
    public int nextTick;
    public String promotionId;

    @JvmStatic
    public static final ECCheckPayNotificationVO convertCheckPayNotification(ECCheckPayNotification eCCheckPayNotification) {
        return Companion.convertCheckPayNotification(eCCheckPayNotification);
    }

    public final long getCountDownMinute() {
        return this.countDownMinute;
    }

    public final int getHasStock() {
        return this.hasStock;
    }

    public final String getMsgTemplate() {
        return this.msgTemplate;
    }

    public final long getNextReleaseTime() {
        return this.nextReleaseTime;
    }

    public final int getNextTick() {
        return this.nextTick;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final long getLeftNextReleaseTime() {
        return (this.nextReleaseTime * 1000) - System.currentTimeMillis();
    }

    public final boolean isSoldOut() {
        if (this.hasStock == 0 && this.nextReleaseTime == 0 && this.countDownMinute == 0) {
            return true;
        }
        return false;
    }

    public final void setCountDownMinute(long j) {
        this.countDownMinute = j;
    }

    public final void setHasStock(int i) {
        this.hasStock = i;
    }

    public final void setMsgTemplate(String str) {
        this.msgTemplate = str;
    }

    public final void setNextReleaseTime(long j) {
        this.nextReleaseTime = j;
    }

    public final void setNextTick(int i) {
        this.nextTick = i;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public static final class Companion {
        @JvmStatic
        public final ECCheckPayNotificationVO convertCheckPayNotification(ECCheckPayNotification eCCheckPayNotification) {
            if (eCCheckPayNotification == null) {
                return null;
            }
            ECCheckPayNotificationVO eCCheckPayNotificationVO = new ECCheckPayNotificationVO();
            eCCheckPayNotificationVO.setPromotionId(eCCheckPayNotification.getPromotionId());
            eCCheckPayNotificationVO.setMsgTemplate(eCCheckPayNotification.getMsgTemplate());
            eCCheckPayNotificationVO.setNextTick(eCCheckPayNotification.getNextTick());
            eCCheckPayNotificationVO.setNextReleaseTime(eCCheckPayNotification.getNextReleaseTime());
            eCCheckPayNotificationVO.setCountDownMinute(eCCheckPayNotification.getCountDownMinute());
            eCCheckPayNotificationVO.setHasStock(eCCheckPayNotification.getHasStock());
            return eCCheckPayNotificationVO;
        }
    }
}
