package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C21248617yr;
import X.C264920AJr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainGiftTipExtensionImpl extends ModelExtensionBase<IGiftTip, IMainGiftTip> implements IMainGiftTip, C07WH {
    public long deadLineTime;
    public long remainTime;
    public IText timeSuffixText;
    public NullableCachedModelProperty<IText> timeSuffixTextDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public final String getBackgroundColor() {
        return getFlexInstance().getBackgroundColor();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public final IText getDisplayText() {
        return getFlexInstance().getDisplayText();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public final IImageModel getPrefixImage() {
        return getFlexInstance().getPrefixImage();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IMainGiftTip
    public IText getTimeSuffixText() {
        return this.timeSuffixTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public final void setBackgroundColor(String str) {
        getFlexInstance().setBackgroundColor(str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public final void setDisplayText(IText iText) {
        getFlexInstance().setDisplayText(iText);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public final void setPrefixImage(IImageModel iImageModel) {
        getFlexInstance().setPrefixImage(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IMainGiftTip
    public void setTimeSuffixText(IText iText) {
        this.timeSuffixTextDelegate.setValue(iText);
    }

    public IMainGiftTipExtensionImpl() {
        this((IGiftTip) ((FlexModel) C21248617yr.LIZLLL(IGiftTip.class)));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IMainGiftTip
    public long getDeadLineTime() {
        FlexDataNode dataNode = getDataNode();
        IMainGiftTip.Companion.getClass();
        return ((Long) dataNode.get(C264920AJr.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IMainGiftTip
    public long getRemainTime() {
        FlexDataNode dataNode = getDataNode();
        IMainGiftTip.Companion.getClass();
        return ((Long) dataNode.get(C264920AJr.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainGiftTipExtensionImpl(IGiftTip flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainGiftTip.Companion.getClass();
        this.timeSuffixTextDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C264920AJr.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IMainGiftTip
    public void setDeadLineTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IMainGiftTip.Companion.getClass();
        dataNode.set(C264920AJr.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IMainGiftTip
    public void setRemainTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IMainGiftTip.Companion.getClass();
        dataNode.set(C264920AJr.LIZIZ, Long.valueOf(j));
    }
}
