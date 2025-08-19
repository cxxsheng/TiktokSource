package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C262370A9w;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ITeamTaskConfigFlexImpl extends FlexModelBase<ITeamTaskConfig> implements ITeamTaskConfig, C07WH {
    public final long rewardBuffMultiple;
    public final int rewardType;
    public final List<Long> stageRewardBuffMultiple;
    public final int targetType;
    public final int taskType;
    public final Map<Long, ITeamTaskPeriodConfig> teamTaskPeriodConfig;
    public final int workType;

    public ITeamTaskConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITeamTaskConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskConfig
    public long getRewardBuffMultiple() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskConfig.Companion.getClass();
        return ((Long) dataNode.get(C262370A9w.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskConfig
    public int getRewardType() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskConfig.Companion.getClass();
        return ((Integer) dataNode.get(C262370A9w.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskConfig
    public List<Long> getStageRewardBuffMultiple() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ITeamTaskConfig.Companion.getClass();
        List<Long> list = (List) dataNode.get(C262370A9w.LJI, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskConfig
    public int getTargetType() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskConfig.Companion.getClass();
        return ((Integer) dataNode.get(C262370A9w.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskConfig
    public int getTaskType() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskConfig.Companion.getClass();
        return ((Integer) dataNode.get(C262370A9w.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskConfig
    public Map<Long, ITeamTaskPeriodConfig> getTeamTaskPeriodConfig() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ITeamTaskConfig.Companion.getClass();
        Map<Long, ITeamTaskPeriodConfig> map = (Map) dataNode.get(C262370A9w.LIZIZ, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskConfig
    public int getWorkType() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskConfig.Companion.getClass();
        return ((Integer) dataNode.get(C262370A9w.LJII, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITeamTaskConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ITeamTaskConfig.Companion.getClass();
        dataNode.initWith(reader, C262370A9w.LJIIIIZZ);
    }
}
