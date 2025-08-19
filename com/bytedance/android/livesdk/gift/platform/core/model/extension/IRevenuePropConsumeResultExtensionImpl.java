package com.bytedance.android.livesdk.gift.platform.core.model.extension;

import X.C07WH;
import X.C1644720snD;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftResultData;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.IPropConsumeResult;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class IRevenuePropConsumeResultExtensionImpl extends ModelExtensionBase<IPropConsumeResult, IRevenuePropConsumeResult> implements IRevenuePropConsumeResult, C07WH {
    public final long clientGiftSource;
    public final IGift gift;
    public NullableCachedModelProperty<IGift> giftDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getComboCount() {
        return getFlexInstance().getComboCount();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getConsumeDiamonds() {
        return getFlexInstance().getConsumeDiamonds();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final String getDescribe() {
        return getFlexInstance().getDescribe();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final IText getDisplayText() {
        return getFlexInstance().getDisplayText();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getFanTicketCount() {
        return getFlexInstance().getFanTicketCount();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.extension.IRevenuePropConsumeResult
    public IGift getGift() {
        return this.giftDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final int getGiftCnt() {
        return getFlexInstance().getGiftCnt();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getGiftId() {
        return getFlexInstance().getGiftId();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final List<IGiftResultData> getGifts() {
        return getFlexInstance().getGifts();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getGroupCount() {
        return getFlexInstance().getGroupCount();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getGroupId() {
        return getFlexInstance().getGroupId();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getLeftDiamonds() {
        return getFlexInstance().getLeftDiamonds();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final String getLogId() {
        return getFlexInstance().getLogId();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final String getMsgId() {
        return getFlexInstance().getMsgId();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getPropId() {
        return getFlexInstance().getPropId();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getPropType() {
        return getFlexInstance().getPropType();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final List<IProp> getProps() {
        return getFlexInstance().getProps();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long getRepeatCount() {
        return getFlexInstance().getRepeatCount();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final String getTraceId() {
        return getFlexInstance().getTraceId();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final long isAwemeFreeGift() {
        return getFlexInstance().isAwemeFreeGift();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final void setConsumeDiamonds(long j) {
        getFlexInstance().setConsumeDiamonds(j);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final void setDescribe(String str) {
        getFlexInstance().setDescribe(str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final void setDisplayText(IText iText) {
        getFlexInstance().setDisplayText(iText);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final void setGiftCnt(int i) {
        getFlexInstance().setGiftCnt(i);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final void setGiftId(long j) {
        getFlexInstance().setGiftId(j);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final void setGroupId(long j) {
        getFlexInstance().setGroupId(j);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final void setLogId(String str) {
        getFlexInstance().setLogId(str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final void setMsgId(String str) {
        getFlexInstance().setMsgId(str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult
    public final void setPropId(long j) {
        getFlexInstance().setPropId(j);
    }

    public IRevenuePropConsumeResultExtensionImpl() {
        this((IPropConsumeResult) ((FlexModel) C21248617yr.LIZLLL(IPropConsumeResult.class)));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.model.extension.IRevenuePropConsumeResult
    public long getClientGiftSource() {
        FlexDataNode dataNode = getDataNode();
        IRevenuePropConsumeResult.Companion.getClass();
        return ((Long) dataNode.get(C1644720snD.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IRevenuePropConsumeResultExtensionImpl(IPropConsumeResult flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IRevenuePropConsumeResult.Companion.getClass();
        this.giftDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C1644720snD.LIZIZ, null);
    }
}
