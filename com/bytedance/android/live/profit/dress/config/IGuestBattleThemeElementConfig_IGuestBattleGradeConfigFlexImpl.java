package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21198017qh;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig;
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
public class IGuestBattleThemeElementConfig_IGuestBattleGradeConfigFlexImpl extends FlexModelBase<IGuestBattleThemeElementConfig.IGuestBattleGradeConfig> implements IGuestBattleThemeElementConfig.IGuestBattleGradeConfig, C07WH {
    public final String beautyEffectId;
    public final String decorationId;
    public final IImageModel linkMicEffect;
    public NullableCachedModelProperty<IImageModel> linkMicEffectDelegate;
    public final String name;
    public final IImageModel playValueIcon;
    public NullableCachedModelProperty<IImageModel> playValueIconDelegate;
    public final IImageModel resultEffect;
    public NullableCachedModelProperty<IImageModel> resultEffectDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattleGradeConfig
    public IImageModel getLinkMicEffect() {
        return this.linkMicEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattleGradeConfig
    public IImageModel getPlayValueIcon() {
        return this.playValueIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattleGradeConfig
    public IImageModel getResultEffect() {
        return this.resultEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattleGradeConfig
    public String getBeautyEffectId() {
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.IGuestBattleGradeConfig.Companion.getClass();
        return (String) dataNode.get(C21198017qh.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattleGradeConfig
    public String getDecorationId() {
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.IGuestBattleGradeConfig.Companion.getClass();
        return (String) dataNode.get(C21198017qh.LJI, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattleGradeConfig
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.IGuestBattleGradeConfig.Companion.getClass();
        return (String) dataNode.get(C21198017qh.LIZIZ, null);
    }

    public IGuestBattleThemeElementConfig_IGuestBattleGradeConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGuestBattleThemeElementConfig.IGuestBattleGradeConfig.class));
        IGuestBattleThemeElementConfig.IGuestBattleGradeConfig.Companion.getClass();
        this.playValueIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198017qh.LIZJ, null);
        this.linkMicEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198017qh.LIZLLL, null);
        this.resultEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198017qh.LJFF, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGuestBattleThemeElementConfig_IGuestBattleGradeConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGuestBattleThemeElementConfig.IGuestBattleGradeConfig.Companion.getClass();
        this.playValueIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198017qh.LIZJ, null);
        this.linkMicEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198017qh.LIZLLL, null);
        this.resultEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C21198017qh.LJFF, null);
        getDataNode().initWith(reader, C21198017qh.LJII);
    }
}
