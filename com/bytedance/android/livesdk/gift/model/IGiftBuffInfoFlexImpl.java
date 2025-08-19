package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGiftBuffInfoFlexImpl extends FlexModelBase<IGiftBuffInfo> implements IGiftBuffInfo, C07WH {
    public IImageModel bgImg;
    public NullableCachedModelProperty<IImageModel> bgImgDelegate;
    public IImageModel bgImgV2;
    public NullableCachedModelProperty<IImageModel> bgImgV2Delegate;
    public IImageModel buffDescribeImg;
    public NullableCachedModelProperty<IImageModel> buffDescribeImgDelegate;
    public long buffDiamondCount;
    public long buffGiftId;
    public int buffLevel;
    public long defaultChose;
    public final Map<Integer, IGiftTextInfo> defaultGiftTextMap;
    public final IImageModel dynamicGiftIcon;
    public NullableCachedModelProperty<IImageModel> dynamicGiftIconDelegate;
    public BuffLockInfo lockInfo;
    public NullableCachedModelProperty<BuffLockInfo> lockInfoDelegate;
    public String lockToast;
    public final Map<Integer, Long> pageTypeToDefaultChoseActionMap;
    public long startTime;
    public IImageModel sweepLightImg;
    public NullableCachedModelProperty<IImageModel> sweepLightImgDelegate;
    public String text;
    public String textColor;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public IImageModel getBgImg() {
        return this.bgImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public IImageModel getBgImgV2() {
        return this.bgImgV2Delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public IImageModel getBuffDescribeImg() {
        return this.buffDescribeImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public IImageModel getDynamicGiftIcon() {
        return this.dynamicGiftIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public BuffLockInfo getLockInfo() {
        return this.lockInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public IImageModel getSweepLightImg() {
        return this.sweepLightImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setBgImg(IImageModel iImageModel) {
        this.bgImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setBgImgV2(IImageModel iImageModel) {
        this.bgImgV2Delegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setBuffDescribeImg(IImageModel iImageModel) {
        this.buffDescribeImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setLockInfo(BuffLockInfo buffLockInfo) {
        this.lockInfoDelegate.setValue(buffLockInfo);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setSweepLightImg(IImageModel iImageModel) {
        this.sweepLightImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public long getBuffDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return ((Long) dataNode.get(IGiftBuffInfo.Companion.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public long getBuffGiftId() {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return ((Long) dataNode.get(IGiftBuffInfo.Companion.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public int getBuffLevel() {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return ((Integer) dataNode.get(IGiftBuffInfo.Companion.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public long getDefaultChose() {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return ((Long) dataNode.get(IGiftBuffInfo.Companion.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public Map<Integer, IGiftTextInfo> getDefaultGiftTextMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return (Map) dataNode.get(IGiftBuffInfo.Companion.LJIILLIIL, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public String getLockToast() {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return (String) dataNode.get(IGiftBuffInfo.Companion.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public Map<Integer, Long> getPageTypeToDefaultChoseActionMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return (Map) dataNode.get(IGiftBuffInfo.Companion.LJIIJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return ((Long) dataNode.get(IGiftBuffInfo.Companion.LJIILIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return (String) dataNode.get(IGiftBuffInfo.Companion.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public String getTextColor() {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        return (String) dataNode.get(IGiftBuffInfo.Companion.LIZJ, "");
    }

    public IGiftBuffInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftBuffInfo.class));
        IGiftBuffInfo.Companion.getClass();
        this.bgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LIZLLL, null);
        this.sweepLightImgDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJ, null);
        this.buffDescribeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJFF, null);
        this.lockInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJIIL, null);
        this.bgImgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJIILJJIL, null);
        this.dynamicGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJIILL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setBuffDiamondCount(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        dataNode.set(IGiftBuffInfo.Companion.LJIIIIZZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setBuffGiftId(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        dataNode.set(IGiftBuffInfo.Companion.LJI, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setBuffLevel(int i) {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        dataNode.set(IGiftBuffInfo.Companion.LJII, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setDefaultChose(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        dataNode.set(IGiftBuffInfo.Companion.LJIIIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setLockToast(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        dataNode.set(IGiftBuffInfo.Companion.LJIIJJI, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setStartTime(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        dataNode.set(IGiftBuffInfo.Companion.LJIILIIL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        dataNode.set(IGiftBuffInfo.Companion.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public void setTextColor(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IGiftBuffInfo.Companion.getClass();
        dataNode.set(IGiftBuffInfo.Companion.LIZJ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftBuffInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftBuffInfo.Companion.getClass();
        this.bgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LIZLLL, null);
        this.sweepLightImgDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJ, null);
        this.buffDescribeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJFF, null);
        this.lockInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJIIL, null);
        this.bgImgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJIILJJIL, null);
        this.dynamicGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), IGiftBuffInfo.Companion.LJIILL, null);
        getDataNode().initWith(reader, IGiftBuffInfo.Companion.LJIIZILJ);
    }
}
