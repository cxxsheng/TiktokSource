package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import X.C21087117Xe;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class CounterContributorFlexImpl extends FlexModelBase<CounterContributor> implements CounterContributor, C07WH {
    public final String avatar;
    public final String name;
    public final String points;

    public CounterContributorFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(CounterContributor.class));
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterContributor
    public String getAvatar() {
        FlexDataNode dataNode = getDataNode();
        CounterContributor.Companion.getClass();
        return (String) dataNode.get(C21087117Xe.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterContributor
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        CounterContributor.Companion.getClass();
        return (String) dataNode.get(C21087117Xe.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterContributor
    public String getPoints() {
        FlexDataNode dataNode = getDataNode();
        CounterContributor.Companion.getClass();
        return (String) dataNode.get(C21087117Xe.LIZLLL, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CounterContributorFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        CounterContributor.Companion.getClass();
        dataNode.initWith(reader, C21087117Xe.LJ);
    }
}
