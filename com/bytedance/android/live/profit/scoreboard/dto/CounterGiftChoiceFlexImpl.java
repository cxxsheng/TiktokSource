package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import X.C21087317Xg;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class CounterGiftChoiceFlexImpl extends FlexModelBase<CounterGiftChoice> implements CounterGiftChoice, C07WH {
    public final String giftName;
    public final String icon;
    public final long index;
    public final long value;

    public CounterGiftChoiceFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(CounterGiftChoice.class));
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterGiftChoice
    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        CounterGiftChoice.Companion.getClass();
        return (String) dataNode.get(C21087317Xg.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterGiftChoice
    public String getIcon() {
        FlexDataNode dataNode = getDataNode();
        CounterGiftChoice.Companion.getClass();
        return (String) dataNode.get(C21087317Xg.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterGiftChoice
    public long getIndex() {
        FlexDataNode dataNode = getDataNode();
        CounterGiftChoice.Companion.getClass();
        return ((Long) dataNode.get(C21087317Xg.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterGiftChoice
    public long getValue() {
        FlexDataNode dataNode = getDataNode();
        CounterGiftChoice.Companion.getClass();
        return ((Long) dataNode.get(C21087317Xg.LJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CounterGiftChoiceFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        CounterGiftChoice.Companion.getClass();
        dataNode.initWith(reader, C21087317Xg.LJFF);
    }
}
