package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AW4;
import com.bytedance.android.livesdk.link.model.ISurvivalConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ISurvivalConfig_IStageFlexImpl extends FlexModelBase<ISurvivalConfig.IStage> implements ISurvivalConfig.IStage, C07WH {
    public final long duration;
    public final IBattleTitleConfig titleConfig;
    public NullableCachedModelProperty<IBattleTitleConfig> titleConfigDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ISurvivalConfig.IStage
    public IBattleTitleConfig getTitleConfig() {
        return this.titleConfigDelegate.getValue();
    }

    public ISurvivalConfig_IStageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISurvivalConfig.IStage.class));
        ISurvivalConfig.IStage.Companion.getClass();
        this.titleConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW4.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISurvivalConfig.IStage
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        ISurvivalConfig.IStage.Companion.getClass();
        return ((Long) dataNode.get(C0AW4.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISurvivalConfig_IStageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ISurvivalConfig.IStage.Companion.getClass();
        this.titleConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW4.LIZJ, null);
        getDataNode().initWith(reader, C0AW4.LIZLLL);
    }
}
