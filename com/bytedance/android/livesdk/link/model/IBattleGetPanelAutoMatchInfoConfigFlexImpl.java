package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWG;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleGetPanelAutoMatchInfoConfigFlexImpl extends FlexModelBase<IBattleGetPanelAutoMatchInfoConfig> implements IBattleGetPanelAutoMatchInfoConfig, C07WH {
    public long inviteLimitSec;
    public long pkAutoMatchIndex;

    public IBattleGetPanelAutoMatchInfoConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleGetPanelAutoMatchInfoConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfoConfig, X.InterfaceC20984616xN
    public long getInviteLimitSec() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfoConfig.Companion.getClass();
        return ((Long) dataNode.get(C0AWG.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfoConfig, X.InterfaceC20984616xN
    public long getPkAutoMatchIndex() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfoConfig.Companion.getClass();
        return ((Long) dataNode.get(C0AWG.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleGetPanelAutoMatchInfoConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfoConfig.Companion.getClass();
        dataNode.initWith(reader, C0AWG.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfoConfig
    public void setInviteLimitSec(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfoConfig.Companion.getClass();
        dataNode.set(C0AWG.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfoConfig
    public void setPkAutoMatchIndex(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfoConfig.Companion.getClass();
        dataNode.set(C0AWG.LIZJ, Long.valueOf(j));
    }
}
