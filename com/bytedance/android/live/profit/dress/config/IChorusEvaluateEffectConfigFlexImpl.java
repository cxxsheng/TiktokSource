package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21195117qE;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IChorusEvaluateEffectConfigFlexImpl extends FlexModelBase<IChorusEvaluateEffectConfig> implements IChorusEvaluateEffectConfig, C07WH {
    public IImageModel goodIcon;
    public NullableCachedModelProperty<IImageModel> goodIconDelegate;
    public IImageModel niceIcon;
    public NullableCachedModelProperty<IImageModel> niceIconDelegate;
    public IImageModel perfectIcon;
    public NullableCachedModelProperty<IImageModel> perfectIconDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IChorusEvaluateEffectConfig
    public IImageModel getGoodIcon() {
        return this.goodIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusEvaluateEffectConfig
    public IImageModel getNiceIcon() {
        return this.niceIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusEvaluateEffectConfig
    public IImageModel getPerfectIcon() {
        return this.perfectIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusEvaluateEffectConfig
    public void setGoodIcon(IImageModel iImageModel) {
        this.goodIconDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusEvaluateEffectConfig
    public void setNiceIcon(IImageModel iImageModel) {
        this.niceIconDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IChorusEvaluateEffectConfig
    public void setPerfectIcon(IImageModel iImageModel) {
        this.perfectIconDelegate.setValue(iImageModel);
    }

    public IChorusEvaluateEffectConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IChorusEvaluateEffectConfig.class));
        IChorusEvaluateEffectConfig.Companion.getClass();
        this.perfectIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195117qE.LIZIZ, null);
        this.goodIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195117qE.LIZJ, null);
        this.niceIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195117qE.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IChorusEvaluateEffectConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IChorusEvaluateEffectConfig.Companion.getClass();
        this.perfectIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195117qE.LIZIZ, null);
        this.goodIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195117qE.LIZJ, null);
        this.niceIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21195117qE.LIZLLL, null);
        getDataNode().initWith(reader, C21195117qE.LJ);
    }
}
