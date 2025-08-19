package com.bytedance.android.livesdk.gift.platform.core.model.extension;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.BuffLockInfo;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftTextInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class IMainGiftBuffInfoExtensionImpl extends ModelExtensionBase<IGiftBuffInfo, IMainGiftBuffInfo> implements IMainGiftBuffInfo, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainGiftBuffInfoExtensionImpl(IGiftBuffInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final IImageModel getBgImg() {
        return getFlexInstance().getBgImg();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final IImageModel getBgImgV2() {
        return getFlexInstance().getBgImgV2();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final IImageModel getBuffDescribeImg() {
        return getFlexInstance().getBuffDescribeImg();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final long getBuffDiamondCount() {
        return getFlexInstance().getBuffDiamondCount();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final long getBuffGiftId() {
        return getFlexInstance().getBuffGiftId();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final int getBuffLevel() {
        return getFlexInstance().getBuffLevel();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final long getDefaultChose() {
        return getFlexInstance().getDefaultChose();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final Map<Integer, IGiftTextInfo> getDefaultGiftTextMap() {
        return getFlexInstance().getDefaultGiftTextMap();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final IImageModel getDynamicGiftIcon() {
        return getFlexInstance().getDynamicGiftIcon();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final BuffLockInfo getLockInfo() {
        return getFlexInstance().getLockInfo();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final String getLockToast() {
        return getFlexInstance().getLockToast();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final Map<Integer, Long> getPageTypeToDefaultChoseActionMap() {
        return getFlexInstance().getPageTypeToDefaultChoseActionMap();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final long getStartTime() {
        return getFlexInstance().getStartTime();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final IImageModel getSweepLightImg() {
        return getFlexInstance().getSweepLightImg();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final String getText() {
        return getFlexInstance().getText();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final String getTextColor() {
        return getFlexInstance().getTextColor();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setBgImg(IImageModel iImageModel) {
        getFlexInstance().setBgImg(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setBgImgV2(IImageModel iImageModel) {
        getFlexInstance().setBgImgV2(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setBuffDescribeImg(IImageModel iImageModel) {
        getFlexInstance().setBuffDescribeImg(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setBuffDiamondCount(long j) {
        getFlexInstance().setBuffDiamondCount(j);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setBuffGiftId(long j) {
        getFlexInstance().setBuffGiftId(j);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setBuffLevel(int i) {
        getFlexInstance().setBuffLevel(i);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setDefaultChose(long j) {
        getFlexInstance().setDefaultChose(j);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setLockInfo(BuffLockInfo buffLockInfo) {
        getFlexInstance().setLockInfo(buffLockInfo);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setLockToast(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setLockToast(value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setStartTime(long j) {
        getFlexInstance().setStartTime(j);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setSweepLightImg(IImageModel iImageModel) {
        getFlexInstance().setSweepLightImg(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setText(value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBuffInfo
    public final void setTextColor(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setTextColor(value);
    }

    public IMainGiftBuffInfoExtensionImpl() {
        this((IGiftBuffInfo) ((FlexModel) C21248617yr.LIZLLL(IGiftBuffInfo.class)));
    }
}
