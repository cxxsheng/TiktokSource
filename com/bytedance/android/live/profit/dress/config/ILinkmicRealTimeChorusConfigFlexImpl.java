package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21195217qF;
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
public class ILinkmicRealTimeChorusConfigFlexImpl extends FlexModelBase<ILinkmicRealTimeChorusConfig> implements ILinkmicRealTimeChorusConfig, C07WH {
    public final Long allowListId;
    public final Boolean globalValid;
    public final List<ILinkmicRealTimeChorusStage> stageList;

    public ILinkmicRealTimeChorusConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicRealTimeChorusConfig.class));
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusConfig
    public Long getAllowListId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRealTimeChorusConfig.Companion.getClass();
        return (Long) dataNode.get(C21195217qF.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusConfig
    public Boolean getGlobalValid() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRealTimeChorusConfig.Companion.getClass();
        return (Boolean) dataNode.get(C21195217qF.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusConfig
    public List<ILinkmicRealTimeChorusStage> getStageList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkmicRealTimeChorusConfig.Companion.getClass();
        return (List) dataNode.get(C21195217qF.LIZLLL, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicRealTimeChorusConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkmicRealTimeChorusConfig.Companion.getClass();
        dataNode.initWith(reader, C21195217qF.LJ);
    }
}
