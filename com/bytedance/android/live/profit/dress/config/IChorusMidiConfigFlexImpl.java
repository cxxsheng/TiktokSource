package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21198917qq;
import com.bytedance.android.live.api.IImageModel;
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
public class IChorusMidiConfigFlexImpl extends FlexModelBase<IChorusMidiConfig> implements IChorusMidiConfig, C07WH {
    public final IImageModel advanScatterDecoA;
    public NullableCachedModelProperty<IImageModel> advanScatterDecoADelegate;
    public final IImageModel advanScatterDecoB;
    public NullableCachedModelProperty<IImageModel> advanScatterDecoBDelegate;
    public final IImageModel buoyAreaBg;
    public NullableCachedModelProperty<IImageModel> buoyAreaBgDelegate;
    public final IImageModel buoyBall;
    public NullableCachedModelProperty<IImageModel> buoyBallDelegate;
    public final IImageModel buoyTailing;
    public NullableCachedModelProperty<IImageModel> buoyTailingDelegate;
    public final String scoreColor;
    public final IImageModel univScatterDecoA;
    public NullableCachedModelProperty<IImageModel> univScatterDecoADelegate;
    public final IImageModel univScatterDecoB;
    public NullableCachedModelProperty<IImageModel> univScatterDecoBDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IChorusMidiConfig
    public IImageModel getAdvanScatterDecoA() {
        return this.advanScatterDecoADelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusMidiConfig
    public IImageModel getAdvanScatterDecoB() {
        return this.advanScatterDecoBDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusMidiConfig
    public IImageModel getBuoyAreaBg() {
        return this.buoyAreaBgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusMidiConfig
    public IImageModel getBuoyBall() {
        return this.buoyBallDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusMidiConfig
    public IImageModel getBuoyTailing() {
        return this.buoyTailingDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusMidiConfig
    public IImageModel getUnivScatterDecoA() {
        return this.univScatterDecoADelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusMidiConfig
    public IImageModel getUnivScatterDecoB() {
        return this.univScatterDecoBDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusMidiConfig
    public String getScoreColor() {
        FlexDataNode dataNode = getDataNode();
        IChorusMidiConfig.Companion.getClass();
        return (String) dataNode.get(C21198917qq.LJIIIIZZ, null);
    }

    public IChorusMidiConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IChorusMidiConfig.class));
        IChorusMidiConfig.Companion.getClass();
        this.advanScatterDecoADelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LIZIZ, null);
        this.advanScatterDecoBDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LIZJ, null);
        this.buoyAreaBgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LIZLLL, null);
        this.buoyBallDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LJ, null);
        this.buoyTailingDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LJFF, null);
        this.univScatterDecoADelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LJI, null);
        this.univScatterDecoBDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LJII, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IChorusMidiConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IChorusMidiConfig.Companion.getClass();
        this.advanScatterDecoADelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LIZIZ, null);
        this.advanScatterDecoBDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LIZJ, null);
        this.buoyAreaBgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LIZLLL, null);
        this.buoyBallDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LJ, null);
        this.buoyTailingDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LJFF, null);
        this.univScatterDecoADelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LJI, null);
        this.univScatterDecoBDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198917qq.LJII, null);
        getDataNode().initWith(reader, C21198917qq.LJIIIZ);
    }
}
