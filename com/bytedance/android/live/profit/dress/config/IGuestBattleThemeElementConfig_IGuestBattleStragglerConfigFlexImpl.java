package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21197617qd;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IGuestBattleThemeElementConfig_IGuestBattleStragglerConfigFlexImpl extends FlexModelBase<IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig> implements IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig, C07WH {
    public final IGuestBattleThemeElementConfig.IGuestBattleGradeConfig gradeConfig;
    public NullableCachedModelProperty<IGuestBattleThemeElementConfig.IGuestBattleGradeConfig> gradeConfigDelegate;

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig
    public IGuestBattleThemeElementConfig.IGuestBattleGradeConfig getGradeConfig() {
        return this.gradeConfigDelegate.getValue();
    }

    public IGuestBattleThemeElementConfig_IGuestBattleStragglerConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig.class));
        IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig.Companion.getClass();
        this.gradeConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197617qd.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGuestBattleThemeElementConfig_IGuestBattleStragglerConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig.Companion.getClass();
        this.gradeConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C21197617qd.LIZIZ, null);
        getDataNode().initWith(reader, C21197617qd.LIZJ);
    }
}
