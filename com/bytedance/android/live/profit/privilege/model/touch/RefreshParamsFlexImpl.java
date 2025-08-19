package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C260530A2u;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class RefreshParamsFlexImpl extends FlexModelBase<RefreshParams> implements RefreshParams, C07WH {
    public Long pollingInterval;
    public int refreshMechanism;

    public RefreshParamsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(RefreshParams.class));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RefreshParams
    public Long getPollingInterval() {
        FlexDataNode dataNode = getDataNode();
        RefreshParams.Companion.getClass();
        return (Long) dataNode.get(C260530A2u.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RefreshParams
    public int getRefreshMechanism() {
        FlexDataNode dataNode = getDataNode();
        RefreshParams.Companion.getClass();
        return ((Integer) dataNode.get(C260530A2u.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RefreshParams
    public void setPollingInterval(Long l) {
        FlexDataNode dataNode = getDataNode();
        RefreshParams.Companion.getClass();
        dataNode.set(C260530A2u.LIZJ, l);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RefreshParamsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        RefreshParams.Companion.getClass();
        dataNode.initWith(reader, C260530A2u.LIZLLL);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RefreshParams
    public void setRefreshMechanism(int i) {
        FlexDataNode dataNode = getDataNode();
        RefreshParams.Companion.getClass();
        dataNode.set(C260530A2u.LIZIZ, Integer.valueOf(i));
    }
}
