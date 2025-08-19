package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21197817qf;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IGuestBattleThemeElementConfig_IGuestBattleFirstConfigFlexImpl extends FlexModelBase<IGuestBattleThemeElementConfig.IGuestBattleFirstConfig> implements IGuestBattleThemeElementConfig.IGuestBattleFirstConfig, C07WH {
    public final List<IGuestBattleThemeElementConfig.IGuestBattleGradeConfig> gradeConfigs;
    public final String name;

    public IGuestBattleThemeElementConfig_IGuestBattleFirstConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGuestBattleThemeElementConfig.IGuestBattleFirstConfig.class));
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattleFirstConfig
    public List<IGuestBattleThemeElementConfig.IGuestBattleGradeConfig> getGradeConfigs() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.IGuestBattleFirstConfig.Companion.getClass();
        return (List) dataNode.get(C21197817qf.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattleFirstConfig
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.IGuestBattleFirstConfig.Companion.getClass();
        return (String) dataNode.get(C21197817qf.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGuestBattleThemeElementConfig_IGuestBattleFirstConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.IGuestBattleFirstConfig.Companion.getClass();
        dataNode.initWith(reader, C21197817qf.LIZLLL);
    }
}
