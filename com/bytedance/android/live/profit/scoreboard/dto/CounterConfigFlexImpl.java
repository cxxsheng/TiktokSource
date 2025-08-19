package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import com.bytedance.android.live.profit.scoreboard.dto.CounterConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class CounterConfigFlexImpl extends FlexModelBase<CounterConfig> implements CounterConfig, C07WH {
    public final List<Long> durationChoices;
    public final LinkmicInfo linkmicInfo;
    public NullableCachedModelProperty<LinkmicInfo> linkmicInfoDelegate;
    public final List<CounterRule> rules;

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterConfig
    public LinkmicInfo getLinkmicInfo() {
        return this.linkmicInfoDelegate.getValue();
    }

    public CounterConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(CounterConfig.class));
        CounterConfig.Companion.getClass();
        this.linkmicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), CounterConfig.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterConfig
    public List<Long> getDurationChoices() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        CounterConfig.Companion.getClass();
        return (List) dataNode.get(CounterConfig.Companion.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterConfig
    public List<CounterRule> getRules() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        CounterConfig.Companion.getClass();
        return (List) dataNode.get(CounterConfig.Companion.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CounterConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        CounterConfig.Companion.getClass();
        this.linkmicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), CounterConfig.Companion.LIZLLL, null);
        getDataNode().initWith(reader, CounterConfig.Companion.LJ);
    }
}
