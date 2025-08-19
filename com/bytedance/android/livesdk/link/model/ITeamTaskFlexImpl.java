package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C262360A9v;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ITeamTaskFlexImpl extends FlexModelBase<ITeamTask> implements ITeamTask, C07WH {
    public final String battleId;
    public final ITeamTaskConfig teamTaskConfig;
    public NullableCachedModelProperty<ITeamTaskConfig> teamTaskConfigDelegate;
    public final Map<String, ITeamTaskInfo> teamTaskInfoMap;
    public final String triggerUid;

    @Override // com.bytedance.android.livesdk.link.model.ITeamTask
    public ITeamTaskConfig getTeamTaskConfig() {
        return this.teamTaskConfigDelegate.getValue();
    }

    public ITeamTaskFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITeamTask.class));
        ITeamTask.Companion.getClass();
        this.teamTaskConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C262360A9v.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTask
    public String getBattleId() {
        FlexDataNode dataNode = getDataNode();
        ITeamTask.Companion.getClass();
        return (String) dataNode.get(C262360A9v.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTask
    public Map<String, ITeamTaskInfo> getTeamTaskInfoMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ITeamTask.Companion.getClass();
        return (Map) dataNode.get(C262360A9v.LIZJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTask
    public String getTriggerUid() {
        FlexDataNode dataNode = getDataNode();
        ITeamTask.Companion.getClass();
        return (String) dataNode.get(C262360A9v.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITeamTaskFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ITeamTask.Companion.getClass();
        this.teamTaskConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C262360A9v.LIZIZ, null);
        getDataNode().initWith(reader, C262360A9v.LJFF);
    }
}
