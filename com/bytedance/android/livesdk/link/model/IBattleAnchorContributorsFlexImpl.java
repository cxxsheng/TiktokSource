package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AV0;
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
/* loaded from: classes51.dex */
public class IBattleAnchorContributorsFlexImpl extends FlexModelBase<IBattleAnchorContributors> implements IBattleAnchorContributors, C07WH {
    public final List<IBattleRankUser> battleRankUserList;
    public final long totalCount;

    public IBattleAnchorContributorsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleAnchorContributors.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAnchorContributors
    public List<IBattleRankUser> getBattleRankUserList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleAnchorContributors.Companion.getClass();
        return (List) dataNode.get(C0AV0.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAnchorContributors
    public long getTotalCount() {
        FlexDataNode dataNode = getDataNode();
        IBattleAnchorContributors.Companion.getClass();
        return ((Long) dataNode.get(C0AV0.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleAnchorContributorsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleAnchorContributors.Companion.getClass();
        dataNode.initWith(reader, C0AV0.LIZLLL);
    }
}
