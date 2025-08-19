package com.bytedance.android.livesdk.gift.model;

import X.C0AJ7;
import X.C0AJI;
import X.C21233617wR;
import X.C918490Zts;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.profit.privilege.ProfitCheckConfig;
import com.bytedance.android.livesdk.message.model.IPetEffectInfo;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes39.dex */
public class SendGiftResult implements FlexModel.Delegated<ISendGiftResult>, ISendGiftResult {

    @SerializedName("display_text")
    public IText IdisplayText;

    @SerializedName("anchor_gift")
    public IAnchorGiftData anchorGift;

    @SerializedName("calm_period")
    public C21233617wR calmPeriod;

    @SerializedName("client_gift_source")
    public int clientGiftSource;

    @SerializedName("combo_count")
    public long comboCount;

    @SerializedName("combo_hint")
    public C0AJ7 comboHint;

    @SerializedName("repeat_times")
    public int count;

    @SerializedName("describe")
    public String describe;

    @SerializedName("diy_item_info")
    public String diyItemInfo;

    @SerializedName("ds_alert_info")
    public DSAlertInfo dsAlertInfo;

    @SerializedName("extra_effect")
    public ExtraEffectInfo extraEffect;

    @SerializedName("fan_ticket_count")
    public long fanTicketCount;

    @SerializedName("force_display_effects")
    public long forceDisplayEffects;

    @SerializedName("gift_struct")
    public IGift gift;
    public int giftCnt;
    public transient String giftType;

    @SerializedName("gifts")
    public List<GiftResultData> gifts;

    @IgnoreProtoFieldCheck
    @SerializedName("golden_beans_count")
    public long goldenBeanCount;

    @SerializedName("group_count")
    public long groupCount;

    @IgnoreProtoFieldCheck
    @SerializedName("group_id")
    public long groupId;

    @IgnoreProtoFieldCheck
    @SerializedName("is_aweme_free_gift")
    public long isAwemeFreeGift;

    @IgnoreProtoFieldCheck
    @SerializedName("left_golden_beans")
    public int leftGoldenBeans;

    @IgnoreProtoFieldCheck
    public String logId;
    public long mConsumeDiamonds;

    @SerializedName("gift_id")
    public long mGiftId;

    @SerializedName("left_diamond")
    public long mLeftDiamonds;
    public transient IProp mProp;
    public transient int mSendType;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("msg_ids")
    public List<Long> msgIdList;

    @SerializedName("multi_send_effect_level")
    public int multiSendEffectLevel;

    @SerializedName("multi_send_success_count")
    public int multiSendSuccessCount;

    @SerializedName("multi_send_to_openuid")
    public String multiSendToOpenUid;

    @SerializedName("multi_send_to_user_id")
    public long multiSendToUserId;

    @SerializedName("next_send_ctl")
    public C0AJI nextSendParams;

    @SerializedName("pet_effect_info")
    public IPetEffectInfo petEffectInfo;

    @SerializedName("profit_check_config")
    public ProfitCheckConfig profitCheckConfig;

    @SerializedName("prop_type")
    public long propType;

    @SerializedName("props")
    public List<IProp> props;

    @SerializedName("repeat_count")
    public long repeatCount;

    @SerializedName("room_fan_ticket_count")
    public long roomFanTicketCount;

    @SerializedName("send_time")
    public long sendGiftTime;

    @SerializedName("send_together")
    public SendTogetherInfo sendTogetherInfo;

    @SerializedName("series_gift_data")
    public List<SeriesPlayGiftData> seriesGiftData;
    public transient long targetUserId;

    @SerializedName("to_user_ids")
    public List<Long> toUserIds;

    @SerializedName("to_openids")
    public List<String> toUserOpenIds;

    @IgnoreProtoFieldCheck
    public String traceId;
    public final transient FlexModelDelegate<ISendGiftResult> delegate = new FlexModelDelegate<>(ISendGiftResult.class, this);

    @SerializedName("prop_def_id")
    public long propId = -1;

    @IgnoreProtoFieldCheck
    public String comment = "";
    public transient int reqIndex = -1;

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public IAnchorGiftData getAnchorGift() {
        return this.anchorGift;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public C21233617wR getCalmPeriod() {
        return this.calmPeriod;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public int getClientGiftSource() {
        return this.clientGiftSource;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getComboCount() {
        return this.comboCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public C0AJ7 getComboHint() {
        return this.comboHint;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public String getComment() {
        return this.comment;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getConsumeDiamonds() {
        return this.mConsumeDiamonds;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public int getCount() {
        return this.count;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ISendGiftResult> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public String getDescribe() {
        return this.describe;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public IText getDisplayText() {
        return this.IdisplayText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public String getDiyItemInfo() {
        return this.diyItemInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public DSAlertInfo getDsAlertInfo() {
        return this.dsAlertInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public ExtraEffectInfo getExtraEffectInfo() {
        return this.extraEffect;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getFanTicketCount() {
        return this.fanTicketCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getForceDisplayEffects() {
        return this.forceDisplayEffects;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public IGift getGift() {
        return this.gift;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public int getGiftCnt() {
        return this.giftCnt;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getGiftId() {
        return this.mGiftId;
    }

    public long getGoldenBeanCount() {
        return this.goldenBeanCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getGroupCount() {
        return this.groupCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getGroupId() {
        return this.groupId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getLeftDiamonds() {
        return this.mLeftDiamonds;
    }

    public int getLeftGoldenBeans() {
        return this.leftGoldenBeans;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public String getLogId() {
        return this.logId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getMsgId() {
        return this.msgId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public int getMultiSendEffectLevel() {
        return this.multiSendEffectLevel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public int getMultiSendSuccessCount() {
        return this.multiSendSuccessCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public C0AJI getNextSendParams() {
        return this.nextSendParams;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public IPetEffectInfo getPetEffectInfo() {
        return this.petEffectInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public ProfitCheckConfig getProfitCheckConfig() {
        return this.profitCheckConfig;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public IProp getProp() {
        return this.mProp;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getPropId() {
        return this.propId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getPropType() {
        return this.propType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public List<IProp> getProps() {
        return this.props;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getRepeatCount() {
        return this.repeatCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public int getReqIndex() {
        return this.reqIndex;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getRoomFanTicketCount() {
        return this.roomFanTicketCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public long getSendGiftTime() {
        return this.sendGiftTime;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public SendTogetherInfo getSendTogetherInfo() {
        return this.sendTogetherInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public int getSendType() {
        return this.mSendType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public List<SeriesPlayGiftData> getSeriesGiftData() {
        return this.seriesGiftData;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public String getTraceId() {
        return this.traceId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public List<IGiftResultData> getGifts() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.gifts);
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public String getMultiSendToUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.multiSendToUserId), this.multiSendToOpenUid);
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public List<String> getToUserIds() {
        return UserIdCompat.CC.userIds(this.toUserIds, this.toUserOpenIds);
    }

    public boolean isAwemeFreeGift() {
        if (this.isAwemeFreeGift == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public List<Long> getMsgIdList() {
        List<Long> list = this.msgIdList;
        if (list != null && !list.isEmpty()) {
            return this.msgIdList;
        }
        return Arrays.asList(Long.valueOf(this.msgId));
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setAnchorGift(IAnchorGiftData iAnchorGiftData) {
        this.anchorGift = iAnchorGiftData;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setCalmPeriod(C21233617wR c21233617wR) {
        this.calmPeriod = c21233617wR;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setClientGiftSource(int i) {
        this.clientGiftSource = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setComboCount(long j) {
        this.comboCount = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setComment(String str) {
        this.comment = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setConsumeDiamonds(long j) {
        this.mConsumeDiamonds = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setDescribe(String str) {
        this.describe = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setDisplayText(IText iText) {
        this.IdisplayText = iText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setExtraEffectInfo(ExtraEffectInfo extraEffectInfo) {
        this.extraEffect = extraEffectInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setFanTicketCount(long j) {
        this.fanTicketCount = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setForceDisplayEffects(long j) {
        this.forceDisplayEffects = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setGift(IGift iGift) {
        this.gift = iGift;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setGiftCnt(int i) {
        this.giftCnt = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setGiftId(long j) {
        this.mGiftId = j;
    }

    @SerializedName("golden_beans_count")
    public void setGoldenBeanCount(long j) {
        this.goldenBeanCount = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setGroupCount(long j) {
        this.groupCount = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    @SerializedName("group_id")
    public void setGroupId(long j) {
        this.groupId = j;
    }

    @SerializedName("is_aweme_free_gift")
    public void setIsAwemeFreeGift(long j) {
        this.isAwemeFreeGift = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setLeftDiamonds(long j) {
        this.mLeftDiamonds = j;
    }

    @SerializedName("left_golden_beans")
    public void setLeftGoldenBeans(int i) {
        this.leftGoldenBeans = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setLogId(String str) {
        this.logId = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setMsgId(long j) {
        this.msgId = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setMultiSendEffectLevel(int i) {
        this.multiSendEffectLevel = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setNextSendParams(C0AJI c0aji) {
        this.nextSendParams = c0aji;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setPetEffectInfo(IPetEffectInfo iPetEffectInfo) {
        this.petEffectInfo = iPetEffectInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setProfitCheckConfig(ProfitCheckConfig profitCheckConfig) {
        this.profitCheckConfig = profitCheckConfig;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setProp(IProp iProp) {
        this.mProp = iProp;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setPropId(long j) {
        this.propId = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setPropType(long j) {
        this.propType = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setRepeatCount(long j) {
        this.repeatCount = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setReqIndex(int i) {
        this.reqIndex = i;
    }

    public void setRoomFanTicketCount(long j) {
        this.roomFanTicketCount = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setSendGiftTime(long j) {
        this.sendGiftTime = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setSendTogetherInfo(SendTogetherInfo sendTogetherInfo) {
        this.sendTogetherInfo = sendTogetherInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setSendType(int i) {
        this.mSendType = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setTraceId(String str) {
        this.traceId = str;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISendGiftResult>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISendGiftResult>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    public void setComboCount(int i) {
        this.comboCount = i;
    }

    public void setGroupCount(int i) {
        this.groupCount = i;
    }

    public void setLeftDiamonds(int i) {
        this.mLeftDiamonds = i;
    }

    public void setPropType(int i) {
        this.propType = i;
    }

    public void setRepeatCount(int i) {
        this.repeatCount = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setSeriesGiftData(List<? extends SeriesPlayGiftData> list) {
        this.seriesGiftData = KotlinTypeUtilsKt.LIZ(list);
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setProps(List<? extends IProp> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        this.props = arrayList;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setGifts(List<? extends IGiftResultData> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends IGiftResultData> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.gifts = arrayList;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ISendGiftResult
    public void setToUserIds(List<String> list) {
        int size;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        this.toUserIds = new ArrayList(size);
        if (list != null) {
            for (int i = 0; i < this.toUserIds.size(); i++) {
                this.toUserIds.set(i, Long.valueOf(C918490Zts.LJFF(list.get(i))));
            }
        }
    }
}
