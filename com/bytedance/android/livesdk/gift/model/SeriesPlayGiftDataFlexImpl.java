package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C1641210shY;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class SeriesPlayGiftDataFlexImpl extends FlexModelBase<SeriesPlayGiftData> implements SeriesPlayGiftData, C07WH {
    public final IAnchorGiftData anchorGift;
    public NullableCachedModelProperty<IAnchorGiftData> anchorGiftDelegate;
    public final AssetEffectMixInfo assetEffectMixInfo;
    public NullableCachedModelProperty<AssetEffectMixInfo> assetEffectMixInfoDelegate;
    public final String diyItemInfo;
    public final IGift gift;
    public NullableCachedModelProperty<IGift> giftDelegate;
    public final SendTogetherInfo sendTogetherInfo;
    public NullableCachedModelProperty<SendTogetherInfo> sendTogetherInfoDelegate;
    public final SeriesTrayInfo seriesTrayInfo;
    public NullableCachedModelProperty<SeriesTrayInfo> seriesTrayInfoDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData
    public IAnchorGiftData getAnchorGift() {
        return this.anchorGiftDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData
    public AssetEffectMixInfo getAssetEffectMixInfo() {
        return this.assetEffectMixInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData
    public IGift getGift() {
        return this.giftDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData
    public SendTogetherInfo getSendTogetherInfo() {
        return this.sendTogetherInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData
    public SeriesTrayInfo getSeriesTrayInfo() {
        return this.seriesTrayInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData
    public String getDiyItemInfo() {
        FlexDataNode dataNode = getDataNode();
        SeriesPlayGiftData.Companion.getClass();
        return (String) dataNode.get(C1641210shY.LJ, null);
    }

    public SeriesPlayGiftDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(SeriesPlayGiftData.class));
        SeriesPlayGiftData.Companion.getClass();
        this.giftDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LIZIZ, null);
        this.seriesTrayInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LIZJ, null);
        this.sendTogetherInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LIZLLL, null);
        this.anchorGiftDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LJFF, null);
        this.assetEffectMixInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeriesPlayGiftDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        SeriesPlayGiftData.Companion.getClass();
        this.giftDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LIZIZ, null);
        this.seriesTrayInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LIZJ, null);
        this.sendTogetherInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LIZLLL, null);
        this.anchorGiftDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LJFF, null);
        this.assetEffectMixInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C1641210shY.LJI, null);
        getDataNode().initWith(reader, C1641210shY.LJII);
    }
}
