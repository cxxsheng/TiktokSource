package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import com.bytedance.android.live.profit.scoreboard.dto.CounterRule;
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
public class CounterRuleFlexImpl extends FlexModelBase<CounterRule> implements CounterRule, C07WH {
    public final String description;
    public final List<CounterGiftChoice> giftChoices;
    public final long index;
    public final String name;

    public CounterRuleFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(CounterRule.class));
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterRule
    public String getDescription() {
        FlexDataNode dataNode = getDataNode();
        CounterRule.Companion.getClass();
        return (String) dataNode.get(CounterRule.Companion.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterRule
    public List<CounterGiftChoice> getGiftChoices() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        CounterRule.Companion.getClass();
        return (List) dataNode.get(CounterRule.Companion.LJ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterRule
    public long getIndex() {
        FlexDataNode dataNode = getDataNode();
        CounterRule.Companion.getClass();
        return ((Long) dataNode.get(CounterRule.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterRule
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        CounterRule.Companion.getClass();
        return (String) dataNode.get(CounterRule.Companion.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CounterRuleFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        CounterRule.Companion.getClass();
        dataNode.initWith(reader, CounterRule.Companion.LJFF);
    }
}
