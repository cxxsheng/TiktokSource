package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import com.bytedance.android.live.profit.scoreboard.dto.CounterInfo;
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
public class CounterInfoFlexImpl extends FlexModelBase<CounterInfo> implements CounterInfo, C07WH {
    public final long actualFinishTime;
    public final long counterId;
    public final long expectFinishTime;
    public final List<CounterPlayer> players;
    public final CounterRule rule;
    public NullableCachedModelProperty<CounterRule> ruleDelegate;
    public final long startTime;
    public final List<CounterContributor> topContributors;
    public final long updateTime;

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterInfo
    public CounterRule getRule() {
        return this.ruleDelegate.getValue();
    }

    public CounterInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(CounterInfo.class));
        CounterInfo.Companion.getClass();
        this.ruleDelegate = new NullableCachedModelProperty<>(getDataNode(), CounterInfo.Companion.LJI, null);
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterInfo
    public long getActualFinishTime() {
        FlexDataNode dataNode = getDataNode();
        CounterInfo.Companion.getClass();
        return ((Long) dataNode.get(CounterInfo.Companion.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterInfo
    public long getCounterId() {
        FlexDataNode dataNode = getDataNode();
        CounterInfo.Companion.getClass();
        return ((Long) dataNode.get(CounterInfo.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterInfo
    public long getExpectFinishTime() {
        FlexDataNode dataNode = getDataNode();
        CounterInfo.Companion.getClass();
        return ((Long) dataNode.get(CounterInfo.Companion.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterInfo
    public List<CounterPlayer> getPlayers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        CounterInfo.Companion.getClass();
        return (List) dataNode.get(CounterInfo.Companion.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterInfo
    public long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        CounterInfo.Companion.getClass();
        return ((Long) dataNode.get(CounterInfo.Companion.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterInfo
    public List<CounterContributor> getTopContributors() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        CounterInfo.Companion.getClass();
        return (List) dataNode.get(CounterInfo.Companion.LJII, arrayList);
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterInfo
    public long getUpdateTime() {
        FlexDataNode dataNode = getDataNode();
        CounterInfo.Companion.getClass();
        return ((Long) dataNode.get(CounterInfo.Companion.LJIIIIZZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CounterInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        CounterInfo.Companion.getClass();
        this.ruleDelegate = new NullableCachedModelProperty<>(getDataNode(), CounterInfo.Companion.LJI, null);
        getDataNode().initWith(reader, CounterInfo.Companion.LJIIIZ);
    }
}
