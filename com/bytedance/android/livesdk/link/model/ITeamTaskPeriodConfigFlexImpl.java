package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AA2;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ITeamTaskPeriodConfigFlexImpl extends FlexModelBase<ITeamTaskPeriodConfig> implements ITeamTaskPeriodConfig, C07WH {
    public final long beginSecond;
    public final long endSecond;

    public ITeamTaskPeriodConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITeamTaskPeriodConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskPeriodConfig
    public long getBeginSecond() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskPeriodConfig.Companion.getClass();
        return ((Long) dataNode.get(C0AA2.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ITeamTaskPeriodConfig
    public long getEndSecond() {
        FlexDataNode dataNode = getDataNode();
        ITeamTaskPeriodConfig.Companion.getClass();
        return ((Long) dataNode.get(C0AA2.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITeamTaskPeriodConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ITeamTaskPeriodConfig.Companion.getClass();
        dataNode.initWith(reader, C0AA2.LIZLLL);
    }
}
