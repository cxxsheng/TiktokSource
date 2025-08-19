package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AOM;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ITeamTaskInfoFlexImpl extends FlexModelBase<ITeamTaskInfo> implements ITeamTaskInfo, C07WH {
    public final long finishUserCount;
    public final String progressText;
    public final long ratio;
    public final int role;
    public final long targetUserCount;
    public final int teamTaskResult;
    public final ITeamTaskReward teamTaskReward;
    public NullableCachedModelProperty<ITeamTaskReward> teamTaskRewardDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskInfo
    public ITeamTaskReward getTeamTaskReward() {
        return this.teamTaskRewardDelegate.getValue();
    }

    public ITeamTaskInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITeamTaskInfo.class));
        ITeamTaskInfo.Companion.getClass();
        this.teamTaskRewardDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AOM.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskInfo
    public long getFinishUserCount() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AOM.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskInfo
    public String getProgressText() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskInfo.Companion.getClass();
        return (String) dataNode.get(C0AOM.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskInfo
    public long getRatio() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AOM.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskInfo
    public int getRole() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AOM.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskInfo
    public long getTargetUserCount() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AOM.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskInfo
    public int getTeamTaskResult() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AOM.LIZLLL, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITeamTaskInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ITeamTaskInfo.Companion.getClass();
        this.teamTaskRewardDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AOM.LJ, null);
        getDataNode().initWith(reader, C0AOM.LJIIIIZZ);
    }
}
