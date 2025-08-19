package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21244717yE;
import com.bytedance.android.live.api.IImageModel;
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
/* loaded from: classes39.dex */
public class IRedEnvelopeSkinFlexImpl extends FlexModelBase<IRedEnvelopeSkin> implements IRedEnvelopeSkin, C07WH {
    public final IImageModel backgroud;
    public NullableCachedModelProperty<IImageModel> backgroudDelegate;
    public final IImageModel blessIcon;
    public NullableCachedModelProperty<IImageModel> blessIconDelegate;
    public final String blessWord;
    public final IImageModel border;
    public NullableCachedModelProperty<IImageModel> borderDelegate;
    public final IImageModel cardImg;
    public NullableCachedModelProperty<IImageModel> cardImgDelegate;
    public final IImageModel counterImg;
    public NullableCachedModelProperty<IImageModel> counterImgDelegate;
    public final IImageModel dressCenterIcon;
    public NullableCachedModelProperty<IImageModel> dressCenterIconDelegate;
    public final IImageModel enterSkin;
    public NullableCachedModelProperty<IImageModel> enterSkinDelegate;
    public final IImageModel leftBannerBackground;
    public NullableCachedModelProperty<IImageModel> leftBannerBackgroundDelegate;
    public final IImageModel leftDiamondRedEnvelope;
    public NullableCachedModelProperty<IImageModel> leftDiamondRedEnvelopeDelegate;
    public final IImageModel leftGiftRedEnvelope;
    public NullableCachedModelProperty<IImageModel> leftGiftRedEnvelopeDelegate;
    public final IImageModel lowerCover;
    public NullableCachedModelProperty<IImageModel> lowerCoverDelegate;
    public final String name;
    public final IImageModel rightBannerBackground;
    public NullableCachedModelProperty<IImageModel> rightBannerBackgroundDelegate;
    public final IImageModel rightDiamondRedEnvelope;
    public NullableCachedModelProperty<IImageModel> rightDiamondRedEnvelopeDelegate;
    public final IImageModel rightGiftRedEnvelope;
    public NullableCachedModelProperty<IImageModel> rightGiftRedEnvelopeDelegate;
    public final IImageModel saleTitle;
    public NullableCachedModelProperty<IImageModel> saleTitleDelegate;
    public final IImageModel shortTouchOutNoMore;
    public NullableCachedModelProperty<IImageModel> shortTouchOutNoMoreDelegate;
    public final IImageModel shortTouchOutWithMore;
    public NullableCachedModelProperty<IImageModel> shortTouchOutWithMoreDelegate;
    public final IImageModel shortTouchWaiting;
    public NullableCachedModelProperty<IImageModel> shortTouchWaitingDelegate;
    public final Map<Long, ISurpriseGift> surpriseGifts;
    public final IImageModel upperCover;
    public NullableCachedModelProperty<IImageModel> upperCoverDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getBackgroud() {
        return this.backgroudDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getBlessIcon() {
        return this.blessIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getBorder() {
        return this.borderDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getCardImg() {
        return this.cardImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getCounterImg() {
        return this.counterImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getDressCenterIcon() {
        return this.dressCenterIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getEnterSkin() {
        return this.enterSkinDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getLeftBannerBackground() {
        return this.leftBannerBackgroundDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getLeftDiamondRedEnvelope() {
        return this.leftDiamondRedEnvelopeDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getLeftGiftRedEnvelope() {
        return this.leftGiftRedEnvelopeDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getLowerCover() {
        return this.lowerCoverDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getRightBannerBackground() {
        return this.rightBannerBackgroundDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getRightDiamondRedEnvelope() {
        return this.rightDiamondRedEnvelopeDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getRightGiftRedEnvelope() {
        return this.rightGiftRedEnvelopeDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getSaleTitle() {
        return this.saleTitleDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getShortTouchOutNoMore() {
        return this.shortTouchOutNoMoreDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getShortTouchOutWithMore() {
        return this.shortTouchOutWithMoreDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getShortTouchWaiting() {
        return this.shortTouchWaitingDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public IImageModel getUpperCover() {
        return this.upperCoverDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public String getBlessWord() {
        FlexDataNode dataNode = getDataNode();
        IRedEnvelopeSkin.Companion.getClass();
        return (String) dataNode.get(C21244717yE.LJIIJJI, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IRedEnvelopeSkin.Companion.getClass();
        return (String) dataNode.get(C21244717yE.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin
    public Map<Long, ISurpriseGift> getSurpriseGifts() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IRedEnvelopeSkin.Companion.getClass();
        Map<Long, ISurpriseGift> map = (Map) dataNode.get(C21244717yE.LJIIL, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    public IRedEnvelopeSkinFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRedEnvelopeSkin.class));
        IRedEnvelopeSkin.Companion.getClass();
        this.shortTouchWaitingDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LIZJ, null);
        this.shortTouchOutNoMoreDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LIZLLL, null);
        this.shortTouchOutWithMoreDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJ, null);
        this.enterSkinDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJFF, null);
        this.upperCoverDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJI, null);
        this.lowerCoverDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJII, null);
        this.backgroudDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIIIIZZ, null);
        this.borderDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIIIZ, null);
        this.blessIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIIJ, null);
        this.leftBannerBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIILIIL, null);
        this.rightBannerBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIILJJIL, null);
        this.counterImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIILL, null);
        this.cardImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIILLIIL, null);
        this.leftGiftRedEnvelopeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIIZILJ, null);
        this.rightGiftRedEnvelopeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIJ, null);
        this.leftDiamondRedEnvelopeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIJI, null);
        this.rightDiamondRedEnvelopeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIJJ, null);
        this.saleTitleDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIJJLI, null);
        this.dressCenterIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRedEnvelopeSkinFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRedEnvelopeSkin.Companion.getClass();
        this.shortTouchWaitingDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LIZJ, null);
        this.shortTouchOutNoMoreDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LIZLLL, null);
        this.shortTouchOutWithMoreDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJ, null);
        this.enterSkinDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJFF, null);
        this.upperCoverDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJI, null);
        this.lowerCoverDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJII, null);
        this.backgroudDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIIIIZZ, null);
        this.borderDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIIIZ, null);
        this.blessIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIIJ, null);
        this.leftBannerBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIILIIL, null);
        this.rightBannerBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIILJJIL, null);
        this.counterImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIILL, null);
        this.cardImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIILLIIL, null);
        this.leftGiftRedEnvelopeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIIZILJ, null);
        this.rightGiftRedEnvelopeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIJ, null);
        this.leftDiamondRedEnvelopeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIJI, null);
        this.rightDiamondRedEnvelopeDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIJJ, null);
        this.saleTitleDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIJJLI, null);
        this.dressCenterIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21244717yE.LJIL, null);
        getDataNode().initWith(reader, C21244717yE.LJJ);
    }
}
