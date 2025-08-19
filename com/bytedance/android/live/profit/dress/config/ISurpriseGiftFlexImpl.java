package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21194917qC;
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
public class ISurpriseGiftFlexImpl extends FlexModelBase<ISurpriseGift> implements ISurpriseGift, C07WH {
    public final IImageModel effect;
    public NullableCachedModelProperty<IImageModel> effectDelegate;
    public final IImageModel exclusiveGiftIcon;
    public NullableCachedModelProperty<IImageModel> exclusiveGiftIconDelegate;
    public final IImageModel fortuneLabel;
    public NullableCachedModelProperty<IImageModel> fortuneLabelDelegate;
    public final String subtitle;
    public final String title;

    @Override // com.bytedance.android.live.profit.dress.config.ISurpriseGift
    public IImageModel getEffect() {
        return this.effectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ISurpriseGift
    public IImageModel getExclusiveGiftIcon() {
        return this.exclusiveGiftIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ISurpriseGift
    public IImageModel getFortuneLabel() {
        return this.fortuneLabelDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ISurpriseGift
    public String getSubtitle() {
        FlexDataNode dataNode = getDataNode();
        ISurpriseGift.Companion.getClass();
        return (String) dataNode.get(C21194917qC.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ISurpriseGift
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        ISurpriseGift.Companion.getClass();
        return (String) dataNode.get(C21194917qC.LIZIZ, "");
    }

    public ISurpriseGiftFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISurpriseGift.class));
        ISurpriseGift.Companion.getClass();
        this.effectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21194917qC.LIZLLL, null);
        this.fortuneLabelDelegate = new NullableCachedModelProperty<>(getDataNode(), C21194917qC.LJ, null);
        this.exclusiveGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21194917qC.LJFF, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISurpriseGiftFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ISurpriseGift.Companion.getClass();
        this.effectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21194917qC.LIZLLL, null);
        this.fortuneLabelDelegate = new NullableCachedModelProperty<>(getDataNode(), C21194917qC.LJ, null);
        this.exclusiveGiftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21194917qC.LJFF, null);
        getDataNode().initWith(reader, C21194917qC.LJI);
    }
}
