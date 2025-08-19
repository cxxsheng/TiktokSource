package com.bytedance.android.live.ai.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RechargeCurrentCacheData {
    public String actionTypeCode;
    public String anchorTypeCode;
    public String chargeReasonCode;
    public String chargeSceneCode;
    public int curMoneyPaid;
    public int curRankDuration;
    public int curSentGiftCnt;
    public int curSentGiftMoney;
    public int curWatchDuration;
    public String enterFromMergeCode;
    public String enterMethodCode;
    public String eventModuleCode;
    public String interactFunctionCode;
    public boolean isFollowed;
    public String liveTypeCode;
    public int livesdkAudienceLiveMessage;
    public int livesdkCommentScreenMessageMonitor;
    public int livesdkGiftEffectShow;
    public int livesdkLike;
    public int livesdkRechargeBannerClick;
    public int livesdkRechargeClick;
    public int livesdkRechargeCustomizedNext;
    public int livesdkRechargeShow;
    public int livesdkRechargeSuccess;
    public int livesdkRedPackageShow;
    public int livesdkSendGift;
    public String payMethodCode;
    public String requestPageCode;
    public String roomLayoutCode;
    public String streamingTypeCode;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isFollowed), Integer.valueOf(this.curMoneyPaid), this.eventModuleCode, this.liveTypeCode, this.payMethodCode, this.anchorTypeCode, this.chargeSceneCode, this.chargeReasonCode, this.interactFunctionCode, this.requestPageCode, this.roomLayoutCode, this.streamingTypeCode, this.enterFromMergeCode, this.enterMethodCode, this.actionTypeCode, Integer.valueOf(this.livesdkCommentScreenMessageMonitor), Integer.valueOf(this.livesdkGiftEffectShow), Integer.valueOf(this.livesdkRedPackageShow), Integer.valueOf(this.livesdkAudienceLiveMessage), Integer.valueOf(this.livesdkSendGift), Integer.valueOf(this.livesdkRechargeClick), Integer.valueOf(this.livesdkRechargeShow), Integer.valueOf(this.livesdkRechargeSuccess), Integer.valueOf(this.livesdkRechargeCustomizedNext), Integer.valueOf(this.livesdkLike), Integer.valueOf(this.livesdkRechargeBannerClick), Integer.valueOf(this.curWatchDuration), Integer.valueOf(this.curRankDuration), Integer.valueOf(this.curSentGiftMoney), Integer.valueOf(this.curSentGiftCnt)};
    }

    public final RechargeCurrentCacheData copy(boolean z, int i, String eventModuleCode, String liveTypeCode, String payMethodCode, String anchorTypeCode, String chargeSceneCode, String chargeReasonCode, String interactFunctionCode, String requestPageCode, String roomLayoutCode, String streamingTypeCode, String enterFromMergeCode, String enterMethodCode, String actionTypeCode, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(eventModuleCode, "eventModuleCode");
        Intrinsics.checkNotNullParameter(liveTypeCode, "liveTypeCode");
        Intrinsics.checkNotNullParameter(payMethodCode, "payMethodCode");
        Intrinsics.checkNotNullParameter(anchorTypeCode, "anchorTypeCode");
        Intrinsics.checkNotNullParameter(chargeSceneCode, "chargeSceneCode");
        Intrinsics.checkNotNullParameter(chargeReasonCode, "chargeReasonCode");
        Intrinsics.checkNotNullParameter(interactFunctionCode, "interactFunctionCode");
        Intrinsics.checkNotNullParameter(requestPageCode, "requestPageCode");
        Intrinsics.checkNotNullParameter(roomLayoutCode, "roomLayoutCode");
        Intrinsics.checkNotNullParameter(streamingTypeCode, "streamingTypeCode");
        Intrinsics.checkNotNullParameter(enterFromMergeCode, "enterFromMergeCode");
        Intrinsics.checkNotNullParameter(enterMethodCode, "enterMethodCode");
        Intrinsics.checkNotNullParameter(actionTypeCode, "actionTypeCode");
        return new RechargeCurrentCacheData(z, i, eventModuleCode, liveTypeCode, payMethodCode, anchorTypeCode, chargeSceneCode, chargeReasonCode, interactFunctionCode, requestPageCode, roomLayoutCode, streamingTypeCode, enterFromMergeCode, enterMethodCode, actionTypeCode, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RechargeCurrentCacheData) {
            return CheckNpe.checkEqual(((RechargeCurrentCacheData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RechargeCurrentCacheData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getActionTypeCode() {
        return this.actionTypeCode;
    }

    public final String getAnchorTypeCode() {
        return this.anchorTypeCode;
    }

    public final String getChargeReasonCode() {
        return this.chargeReasonCode;
    }

    public final String getChargeSceneCode() {
        return this.chargeSceneCode;
    }

    public final int getCurMoneyPaid() {
        return this.curMoneyPaid;
    }

    public final int getCurRankDuration() {
        return this.curRankDuration;
    }

    public final int getCurSentGiftCnt() {
        return this.curSentGiftCnt;
    }

    public final int getCurSentGiftMoney() {
        return this.curSentGiftMoney;
    }

    public final int getCurWatchDuration() {
        return this.curWatchDuration;
    }

    public final String getEnterFromMergeCode() {
        return this.enterFromMergeCode;
    }

    public final String getEnterMethodCode() {
        return this.enterMethodCode;
    }

    public final String getEventModuleCode() {
        return this.eventModuleCode;
    }

    public final String getInteractFunctionCode() {
        return this.interactFunctionCode;
    }

    public final String getLiveTypeCode() {
        return this.liveTypeCode;
    }

    public final int getLivesdkAudienceLiveMessage() {
        return this.livesdkAudienceLiveMessage;
    }

    public final int getLivesdkCommentScreenMessageMonitor() {
        return this.livesdkCommentScreenMessageMonitor;
    }

    public final int getLivesdkGiftEffectShow() {
        return this.livesdkGiftEffectShow;
    }

    public final int getLivesdkLike() {
        return this.livesdkLike;
    }

    public final int getLivesdkRechargeBannerClick() {
        return this.livesdkRechargeBannerClick;
    }

    public final int getLivesdkRechargeClick() {
        return this.livesdkRechargeClick;
    }

    public final int getLivesdkRechargeCustomizedNext() {
        return this.livesdkRechargeCustomizedNext;
    }

    public final int getLivesdkRechargeShow() {
        return this.livesdkRechargeShow;
    }

    public final int getLivesdkRechargeSuccess() {
        return this.livesdkRechargeSuccess;
    }

    public final int getLivesdkRedPackageShow() {
        return this.livesdkRedPackageShow;
    }

    public final int getLivesdkSendGift() {
        return this.livesdkSendGift;
    }

    public final String getPayMethodCode() {
        return this.payMethodCode;
    }

    public final String getRequestPageCode() {
        return this.requestPageCode;
    }

    public final String getRoomLayoutCode() {
        return this.roomLayoutCode;
    }

    public final String getStreamingTypeCode() {
        return this.streamingTypeCode;
    }

    public final boolean isFollowed() {
        return this.isFollowed;
    }

    public RechargeCurrentCacheData() {
        this(false, 0, "", "", "", "", "", "", "", "", "", "", "", "", "", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    public final void setCurMoneyPaid(int i) {
        this.curMoneyPaid = i;
    }

    public final void setCurRankDuration(int i) {
        this.curRankDuration = i;
    }

    public final void setCurSentGiftCnt(int i) {
        this.curSentGiftCnt = i;
    }

    public final void setCurSentGiftMoney(int i) {
        this.curSentGiftMoney = i;
    }

    public final void setCurWatchDuration(int i) {
        this.curWatchDuration = i;
    }

    public final void setFollowed(boolean z) {
        this.isFollowed = z;
    }

    public final void setLivesdkAudienceLiveMessage(int i) {
        this.livesdkAudienceLiveMessage = i;
    }

    public final void setLivesdkCommentScreenMessageMonitor(int i) {
        this.livesdkCommentScreenMessageMonitor = i;
    }

    public final void setLivesdkGiftEffectShow(int i) {
        this.livesdkGiftEffectShow = i;
    }

    public final void setLivesdkLike(int i) {
        this.livesdkLike = i;
    }

    public final void setLivesdkRechargeBannerClick(int i) {
        this.livesdkRechargeBannerClick = i;
    }

    public final void setLivesdkRechargeClick(int i) {
        this.livesdkRechargeClick = i;
    }

    public final void setLivesdkRechargeCustomizedNext(int i) {
        this.livesdkRechargeCustomizedNext = i;
    }

    public final void setLivesdkRechargeShow(int i) {
        this.livesdkRechargeShow = i;
    }

    public final void setLivesdkRechargeSuccess(int i) {
        this.livesdkRechargeSuccess = i;
    }

    public final void setLivesdkRedPackageShow(int i) {
        this.livesdkRedPackageShow = i;
    }

    public final void setLivesdkSendGift(int i) {
        this.livesdkSendGift = i;
    }

    public final void setActionTypeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionTypeCode = str;
    }

    public final void setAnchorTypeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorTypeCode = str;
    }

    public final void setChargeReasonCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chargeReasonCode = str;
    }

    public final void setChargeSceneCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chargeSceneCode = str;
    }

    public final void setEnterFromMergeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFromMergeCode = str;
    }

    public final void setEnterMethodCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethodCode = str;
    }

    public final void setEventModuleCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventModuleCode = str;
    }

    public final void setInteractFunctionCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.interactFunctionCode = str;
    }

    public final void setLiveTypeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.liveTypeCode = str;
    }

    public final void setPayMethodCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payMethodCode = str;
    }

    public final void setRequestPageCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPageCode = str;
    }

    public final void setRoomLayoutCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.roomLayoutCode = str;
    }

    public final void setStreamingTypeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.streamingTypeCode = str;
    }

    public RechargeCurrentCacheData(boolean z, int i, String eventModuleCode, String liveTypeCode, String payMethodCode, String anchorTypeCode, String chargeSceneCode, String chargeReasonCode, String interactFunctionCode, String requestPageCode, String roomLayoutCode, String streamingTypeCode, String enterFromMergeCode, String enterMethodCode, String actionTypeCode, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(eventModuleCode, "eventModuleCode");
        Intrinsics.checkNotNullParameter(liveTypeCode, "liveTypeCode");
        Intrinsics.checkNotNullParameter(payMethodCode, "payMethodCode");
        Intrinsics.checkNotNullParameter(anchorTypeCode, "anchorTypeCode");
        Intrinsics.checkNotNullParameter(chargeSceneCode, "chargeSceneCode");
        Intrinsics.checkNotNullParameter(chargeReasonCode, "chargeReasonCode");
        Intrinsics.checkNotNullParameter(interactFunctionCode, "interactFunctionCode");
        Intrinsics.checkNotNullParameter(requestPageCode, "requestPageCode");
        Intrinsics.checkNotNullParameter(roomLayoutCode, "roomLayoutCode");
        Intrinsics.checkNotNullParameter(streamingTypeCode, "streamingTypeCode");
        Intrinsics.checkNotNullParameter(enterFromMergeCode, "enterFromMergeCode");
        Intrinsics.checkNotNullParameter(enterMethodCode, "enterMethodCode");
        Intrinsics.checkNotNullParameter(actionTypeCode, "actionTypeCode");
        this.isFollowed = z;
        this.curMoneyPaid = i;
        this.eventModuleCode = eventModuleCode;
        this.liveTypeCode = liveTypeCode;
        this.payMethodCode = payMethodCode;
        this.anchorTypeCode = anchorTypeCode;
        this.chargeSceneCode = chargeSceneCode;
        this.chargeReasonCode = chargeReasonCode;
        this.interactFunctionCode = interactFunctionCode;
        this.requestPageCode = requestPageCode;
        this.roomLayoutCode = roomLayoutCode;
        this.streamingTypeCode = streamingTypeCode;
        this.enterFromMergeCode = enterFromMergeCode;
        this.enterMethodCode = enterMethodCode;
        this.actionTypeCode = actionTypeCode;
        this.livesdkCommentScreenMessageMonitor = i2;
        this.livesdkGiftEffectShow = i3;
        this.livesdkRedPackageShow = i4;
        this.livesdkAudienceLiveMessage = i5;
        this.livesdkSendGift = i6;
        this.livesdkRechargeClick = i7;
        this.livesdkRechargeShow = i8;
        this.livesdkRechargeSuccess = i9;
        this.livesdkRechargeCustomizedNext = i10;
        this.livesdkLike = i11;
        this.livesdkRechargeBannerClick = i12;
        this.curWatchDuration = i13;
        this.curRankDuration = i14;
        this.curSentGiftMoney = i15;
        this.curSentGiftCnt = i16;
    }
}
