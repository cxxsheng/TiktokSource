package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21197917qg;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IGuestBattleThemeElementConfig_IGuestBattlePlayerConfigFlexImpl extends FlexModelBase<IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig> implements IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig, C07WH {
    public final String decorationId;

    public IGuestBattleThemeElementConfig_IGuestBattlePlayerConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig.class));
    }

    @Override // com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig
    public String getDecorationId() {
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig.Companion.getClass();
        return (String) dataNode.get(C21197917qg.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGuestBattleThemeElementConfig_IGuestBattlePlayerConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGuestBattleThemeElementConfig.IGuestBattlePlayerConfig.Companion.getClass();
        dataNode.initWith(reader, C21197917qg.LIZJ);
    }
}
