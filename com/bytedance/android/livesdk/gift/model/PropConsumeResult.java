package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes39.dex */
public class PropConsumeResult extends FlexModelBase<IPropConsumeResult> implements IPropConsumeResult {

    @SerializedName("combo_count")
    public long comboCount;

    @SerializedName("describe")
    public String describe;

    @SerializedName("display_text")
    public IText displayText;

    @SerializedName("fan_ticket_count")
    public long fanTicketCount;
    public int giftCnt;
    public transient String giftType;

    @SerializedName("gifts")
    public List<IGiftResultData> gifts;

    @SerializedName("group_count")
    public long groupCount;

    @IgnoreProtoFieldCheck
    @SerializedName("group_id")
    public long groupId;

    @SerializedName("is_aweme_free_gift")
    public long isAwemeFreeGift;

    @IgnoreProtoFieldCheck
    public String logId;
    public long mConsumeDiamonds;

    @SerializedName("gift_id")
    public long mGiftId;

    @SerializedName("left_diamond")
    public long mLeftDiamonds;

    @SerializedName("msg_id")
    public String msgId;
    public transient IProp prop;

    @SerializedName("prop_def_id")
    public long propId;

    @SerializedName("prop_type")
    public long propType;

    @SerializedName("props")
    public List<IProp> props;

    @SerializedName("repeat_count")
    public long repeatCount;
    public transient int reqIndex;
    public transient int sendType;
    public transient long targetUserId;

    @IgnoreProtoFieldCheck
    public String traceId;

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getComboCount() {
        return this.comboCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getConsumeDiamonds() {
        return this.mConsumeDiamonds;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public String getDescribe() {
        return this.describe;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public IText getDisplayText() {
        return this.displayText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getFanTicketCount() {
        return this.fanTicketCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public int getGiftCnt() {
        return this.giftCnt;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getGiftId() {
        return this.mGiftId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public List<IGiftResultData> getGifts() {
        return this.gifts;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getGroupCount() {
        return this.groupCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getGroupId() {
        return this.groupId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getLeftDiamonds() {
        return this.mLeftDiamonds;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public String getLogId() {
        return this.logId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public String getMsgId() {
        return this.msgId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getPropId() {
        return this.propId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getPropType() {
        return this.propType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public List<IProp> getProps() {
        return this.props;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long getRepeatCount() {
        return this.repeatCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public String getTraceId() {
        return this.traceId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public long isAwemeFreeGift() {
        return this.isAwemeFreeGift;
    }

    public PropConsumeResult() {
        super(IPropConsumeResult.class);
        this.propId = -1L;
        this.gifts = new ArrayList();
        this.reqIndex = -1;
    }

    public void setComboCount(int i) {
        this.comboCount = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public void setConsumeDiamonds(long j) {
        this.mConsumeDiamonds = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public void setDescribe(String str) {
        this.describe = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public void setDisplayText(IText iText) {
        this.displayText = iText;
    }

    public void setFanTicketCount(int i) {
        this.fanTicketCount = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public void setGiftCnt(int i) {
        this.giftCnt = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public void setGiftId(long j) {
        this.mGiftId = j;
    }

    public void setGroupCount(int i) {
        this.groupCount = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    @SerializedName("group_id")
    public void setGroupId(long j) {
        this.groupId = j;
    }

    @SerializedName("is_aweme_free_gift")
    public void setIsAwemeFreeGift(int i) {
        this.isAwemeFreeGift = i;
    }

    public void setLeftDiamonds(int i) {
        this.mLeftDiamonds = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public void setLogId(String str) {
        this.logId = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public void setMsgId(String str) {
        this.msgId = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public void setPropId(long j) {
        this.propId = j;
    }

    public void setPropType(int i) {
        this.propType = i;
    }

    public void setRepeatCount(int i) {
        this.repeatCount = i;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }
}
