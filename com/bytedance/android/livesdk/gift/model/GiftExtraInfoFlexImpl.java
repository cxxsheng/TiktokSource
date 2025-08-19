package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264940AJt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class GiftExtraInfoFlexImpl extends FlexModelBase<GiftExtraInfo> implements GiftExtraInfo, C07WH {
    public final String bannerGiftInfo;
    public final IGiftBottomLabel bottomLabel;
    public NullableCachedModelProperty<IGiftBottomLabel> bottomLabelDelegate;
    public final ComboHintInfo comboHintInfo;
    public NullableCachedModelProperty<ComboHintInfo> comboHintInfoDelegate;
    public final DIYGiftToolbarInfo diyGiftToolbarInfo;
    public NullableCachedModelProperty<DIYGiftToolbarInfo> diyGiftToolbarInfoDelegate;
    public final List<IGiftBuffInfo> giftBuffInfos;
    public final IGiftExposureAnimInfo giftExposureAnimInfo;
    public NullableCachedModelProperty<IGiftExposureAnimInfo> giftExposureAnimInfoDelegate;
    public final String giftHonorLevelUrl;
    public final long giftId;
    public final IGiftMarketingInfo giftMarketingInfo;
    public NullableCachedModelProperty<IGiftMarketingInfo> giftMarketingInfoDelegate;
    public final int giftPlayNowStrategy;
    public final int giftSelectedStyle;
    public final String metaInfo;
    public final SeriesGiftsInfo seriesGift;
    public NullableCachedModelProperty<SeriesGiftsInfo> seriesGiftDelegate;
    public final boolean showComboTray;
    public final SubscribeGiftPackInfo subscribeGiftPackInfo;
    public NullableCachedModelProperty<SubscribeGiftPackInfo> subscribeGiftPackInfoDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public IGiftBottomLabel getBottomLabel() {
        return this.bottomLabelDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public ComboHintInfo getComboHintInfo() {
        return this.comboHintInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public DIYGiftToolbarInfo getDiyGiftToolbarInfo() {
        return this.diyGiftToolbarInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public IGiftExposureAnimInfo getGiftExposureAnimInfo() {
        return this.giftExposureAnimInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public IGiftMarketingInfo getGiftMarketingInfo() {
        return this.giftMarketingInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public SeriesGiftsInfo getSeriesGift() {
        return this.seriesGiftDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public SubscribeGiftPackInfo getSubscribeGiftPackInfo() {
        return this.subscribeGiftPackInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public String getBannerGiftInfo() {
        FlexDataNode dataNode = getDataNode();
        GiftExtraInfo.Companion.getClass();
        return (String) dataNode.get(C264940AJt.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public List<IGiftBuffInfo> getGiftBuffInfos() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        GiftExtraInfo.Companion.getClass();
        return (List) dataNode.get(C264940AJt.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public String getGiftHonorLevelUrl() {
        FlexDataNode dataNode = getDataNode();
        GiftExtraInfo.Companion.getClass();
        return (String) dataNode.get(C264940AJt.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        GiftExtraInfo.Companion.getClass();
        return ((Long) dataNode.get(C264940AJt.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public int getGiftPlayNowStrategy() {
        FlexDataNode dataNode = getDataNode();
        GiftExtraInfo.Companion.getClass();
        return ((Integer) dataNode.get(C264940AJt.LJIILJJIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public int getGiftSelectedStyle() {
        FlexDataNode dataNode = getDataNode();
        GiftExtraInfo.Companion.getClass();
        return ((Integer) dataNode.get(C264940AJt.LJIILIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public String getMetaInfo() {
        FlexDataNode dataNode = getDataNode();
        GiftExtraInfo.Companion.getClass();
        return (String) dataNode.get(C264940AJt.LJIIIZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftExtraInfo
    public boolean getShowComboTray() {
        FlexDataNode dataNode = getDataNode();
        GiftExtraInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C264940AJt.LJIIJ, Boolean.FALSE)).booleanValue();
    }

    public GiftExtraInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GiftExtraInfo.class));
        GiftExtraInfo.Companion.getClass();
        this.subscribeGiftPackInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LIZJ, null);
        this.diyGiftToolbarInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJFF, null);
        this.comboHintInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJII, null);
        this.seriesGiftDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJIIIIZZ, null);
        this.giftExposureAnimInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJIIJJI, null);
        this.giftMarketingInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJIIL, null);
        this.bottomLabelDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJIILL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftExtraInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        GiftExtraInfo.Companion.getClass();
        this.subscribeGiftPackInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LIZJ, null);
        this.diyGiftToolbarInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJFF, null);
        this.comboHintInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJII, null);
        this.seriesGiftDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJIIIIZZ, null);
        this.giftExposureAnimInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJIIJJI, null);
        this.giftMarketingInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJIIL, null);
        this.bottomLabelDelegate = new NullableCachedModelProperty<>(getDataNode(), C264940AJt.LJIILL, null);
        getDataNode().initWith(reader, C264940AJt.LJIILLIIL);
    }
}
