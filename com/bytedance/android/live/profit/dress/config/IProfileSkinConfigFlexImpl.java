package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21198717qo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.IFlexImageModel;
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
public class IProfileSkinConfigFlexImpl extends FlexModelBase<IProfileSkinConfig> implements IProfileSkinConfig, C07WH {
    public final IImageModel borderPng;
    public NullableCachedModelProperty<IImageModel> borderPngDelegate;
    public final IFlexImageModel borderPoint9;
    public NullableCachedModelProperty<IFlexImageModel> borderPoint9Delegate;
    public final IFlexImageModel mainButtonPng;
    public NullableCachedModelProperty<IFlexImageModel> mainButtonPngDelegate;
    public final IImageModel mainButtonWebp;
    public NullableCachedModelProperty<IImageModel> mainButtonWebpDelegate;
    public final IImageModel overallBgImg;
    public NullableCachedModelProperty<IImageModel> overallBgImgDelegate;
    public final IImageModel panelLoopEffect;
    public NullableCachedModelProperty<IImageModel> panelLoopEffectDelegate;
    public final IImageModel panelOpenEffect;
    public NullableCachedModelProperty<IImageModel> panelOpenEffectDelegate;
    public final long parallaxAssetId;
    public final long profileDisplayAssetId;
    public final IImageModel rightPng;
    public NullableCachedModelProperty<IImageModel> rightPngDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public IImageModel getBorderPng() {
        return this.borderPngDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public IFlexImageModel getBorderPoint9() {
        return this.borderPoint9Delegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public IFlexImageModel getMainButtonPng() {
        return this.mainButtonPngDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public IImageModel getMainButtonWebp() {
        return this.mainButtonWebpDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public IImageModel getOverallBgImg() {
        return this.overallBgImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public IImageModel getPanelLoopEffect() {
        return this.panelLoopEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public IImageModel getPanelOpenEffect() {
        return this.panelOpenEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public IImageModel getRightPng() {
        return this.rightPngDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public long getParallaxAssetId() {
        FlexDataNode dataNode = getDataNode();
        IProfileSkinConfig.Companion.getClass();
        return ((Long) dataNode.get(C21198717qo.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IProfileSkinConfig
    public long getProfileDisplayAssetId() {
        FlexDataNode dataNode = getDataNode();
        IProfileSkinConfig.Companion.getClass();
        return ((Long) dataNode.get(C21198717qo.LJI, 0L)).longValue();
    }

    public IProfileSkinConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IProfileSkinConfig.class));
        IProfileSkinConfig.Companion.getClass();
        this.overallBgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LIZIZ, null);
        this.panelOpenEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LIZJ, null);
        this.panelLoopEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LIZLLL, null);
        this.borderPoint9Delegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJFF, null);
        this.borderPngDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJII, null);
        this.rightPngDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJIIIIZZ, null);
        this.mainButtonPngDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJIIIZ, null);
        this.mainButtonWebpDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJIIJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IProfileSkinConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IProfileSkinConfig.Companion.getClass();
        this.overallBgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LIZIZ, null);
        this.panelOpenEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LIZJ, null);
        this.panelLoopEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LIZLLL, null);
        this.borderPoint9Delegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJFF, null);
        this.borderPngDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJII, null);
        this.rightPngDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJIIIIZZ, null);
        this.mainButtonPngDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJIIIZ, null);
        this.mainButtonWebpDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198717qo.LJIIJ, null);
        getDataNode().initWith(reader, C21198717qo.LJIIJJI);
    }
}
