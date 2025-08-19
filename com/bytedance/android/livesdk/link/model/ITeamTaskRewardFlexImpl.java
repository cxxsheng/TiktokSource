package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AOL;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ITeamTaskRewardFlexImpl extends FlexModelBase<ITeamTaskReward> implements ITeamTaskReward, C07WH {
    public final long beginSecond;
    public final long currentRewardBuffMultiple;
    public final long endSecond;
    public final long rewardScore;

    public ITeamTaskRewardFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITeamTaskReward.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskReward
    public long getBeginSecond() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskReward.Companion.getClass();
        return ((Long) dataNode.get(C0AOL.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskReward
    public long getCurrentRewardBuffMultiple() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskReward.Companion.getClass();
        return ((Long) dataNode.get(C0AOL.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskReward
    public long getEndSecond() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskReward.Companion.getClass();
        return ((Long) dataNode.get(C0AOL.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskReward
    public long getRewardScore() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskReward.Companion.getClass();
        return ((Long) dataNode.get(C0AOL.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITeamTaskRewardFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ITeamTaskReward.Companion.getClass();
        dataNode.initWith(reader, C0AOL.LJFF);
    }
}
