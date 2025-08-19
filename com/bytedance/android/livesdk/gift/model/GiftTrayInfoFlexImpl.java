package com.bytedance.android.livesdk.gift.model;

import X.AnonymousClass1825;
import X.C07WH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftTrayInfoFlexImpl extends FlexModelBase<GiftTrayInfo> implements GiftTrayInfo, C07WH {
    public final long buffLevel;
    public final long duration;
    public final long originGiftId;
    public final String toast;
    public final String toolbarCardName;
    public final IImageModel trayBaseImg;
    public NullableCachedModelProperty<IImageModel> trayBaseImgDelegate;
    public final IImageModel trayBaseImgV2;
    public NullableCachedModelProperty<IImageModel> trayBaseImgV2Delegate;
    public final IImageModel trayBaseWebpImg;
    public NullableCachedModelProperty<IImageModel> trayBaseWebpImgDelegate;
    public final IText trayDisplayText;
    public NullableCachedModelProperty<IText> trayDisplayTextDelegate;
    public final IImageModel trayDynamicImg;
    public NullableCachedModelProperty<IImageModel> trayDynamicImgDelegate;
    public final int trayGroupMode;
    public final IImageModel trayHeadImg;
    public NullableCachedModelProperty<IImageModel> trayHeadImgDelegate;
    public final long trayLevel;
    public TrayPostEffect trayPostEffect;
    public NullableCachedModelProperty<TrayPostEffect> trayPostEffectDelegate;
    public final TrayPreEffect trayPreEffect;
    public NullableCachedModelProperty<TrayPreEffect> trayPreEffectDelegate;
    public final IImageModel trayRightImg;
    public NullableCachedModelProperty<IImageModel> trayRightImgDelegate;
    public final IImageModel trayRightImgV2;
    public NullableCachedModelProperty<IImageModel> trayRightImgV2Delegate;
    public final String traySchemaUrl;
    public final int traySlideRate;
    public final int trayType;
    public final boolean userHighLayer;

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public IImageModel getTrayBaseImg() {
        return this.trayBaseImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public IImageModel getTrayBaseImgV2() {
        return this.trayBaseImgV2Delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public IImageModel getTrayBaseWebpImg() {
        return this.trayBaseWebpImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public IText getTrayDisplayText() {
        return this.trayDisplayTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public IImageModel getTrayDynamicImg() {
        return this.trayDynamicImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public IImageModel getTrayHeadImg() {
        return this.trayHeadImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public TrayPostEffect getTrayPostEffect() {
        return this.trayPostEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public TrayPreEffect getTrayPreEffect() {
        return this.trayPreEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public IImageModel getTrayRightImg() {
        return this.trayRightImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public IImageModel getTrayRightImgV2() {
        return this.trayRightImgV2Delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public void setTrayPostEffect(TrayPostEffect trayPostEffect) {
        this.trayPostEffectDelegate.setValue(trayPostEffect);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public long getBuffLevel() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return ((Long) dataNode.get(AnonymousClass1825.LJIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return ((Long) dataNode.get(AnonymousClass1825.LJIILIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public long getOriginGiftId() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return ((Long) dataNode.get(AnonymousClass1825.LJIJJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return (String) dataNode.get(AnonymousClass1825.LJIIL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public String getToolbarCardName() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return (String) dataNode.get(AnonymousClass1825.LJIJI, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public int getTrayGroupMode() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return ((Integer) dataNode.get(AnonymousClass1825.LJIJJLI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public long getTrayLevel() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return ((Long) dataNode.get(AnonymousClass1825.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public String getTraySchemaUrl() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return (String) dataNode.get(AnonymousClass1825.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public int getTraySlideRate() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return ((Integer) dataNode.get(AnonymousClass1825.LJIIZILJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public int getTrayType() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return ((Integer) dataNode.get(AnonymousClass1825.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftTrayInfo
    public boolean getUserHighLayer() {
        FlexDataNode dataNode = getDataNode();
        GiftTrayInfo.Companion.getClass();
        return ((Boolean) dataNode.get(AnonymousClass1825.LJIILJJIL, Boolean.FALSE)).booleanValue();
    }

    public GiftTrayInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GiftTrayInfo.class));
        GiftTrayInfo.Companion.getClass();
        this.trayDisplayTextDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LIZIZ, null);
        this.trayBaseImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LIZJ, null);
        this.trayBaseWebpImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LIZLLL, null);
        this.trayHeadImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJ, null);
        this.trayRightImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJFF, null);
        this.trayDynamicImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJII, null);
        this.trayBaseImgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJIIJ, null);
        this.trayRightImgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJIIJJI, null);
        this.trayPreEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJIILL, null);
        this.trayPostEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJIILLIIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftTrayInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        GiftTrayInfo.Companion.getClass();
        this.trayDisplayTextDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LIZIZ, null);
        this.trayBaseImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LIZJ, null);
        this.trayBaseWebpImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LIZLLL, null);
        this.trayHeadImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJ, null);
        this.trayRightImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJFF, null);
        this.trayDynamicImgDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJII, null);
        this.trayBaseImgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJIIJ, null);
        this.trayRightImgV2Delegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJIIJJI, null);
        this.trayPreEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJIILL, null);
        this.trayPostEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), AnonymousClass1825.LJIILLIIL, null);
        getDataNode().initWith(reader, AnonymousClass1825.LJIL);
    }
}
