package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWF;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAutoMatchInfoConfigPanelFlexImpl extends FlexModelBase<IAutoMatchInfoConfigPanel> implements IAutoMatchInfoConfigPanel, C07WH {
    public long inviteLimitSec;
    public long pkAutoMatchIndex;

    public IAutoMatchInfoConfigPanelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAutoMatchInfoConfigPanel.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoConfigPanel
    public long getInviteLimitSec() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoConfigPanel.Companion.getClass();
        return ((Long) dataNode.get(C0AWF.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoConfigPanel
    public long getPkAutoMatchIndex() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoConfigPanel.Companion.getClass();
        return ((Long) dataNode.get(C0AWF.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAutoMatchInfoConfigPanelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoConfigPanel.Companion.getClass();
        dataNode.initWith(reader, C0AWF.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoConfigPanel
    public void setInviteLimitSec(long j) {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoConfigPanel.Companion.getClass();
        dataNode.set(C0AWF.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoConfigPanel
    public void setPkAutoMatchIndex(long j) {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoConfigPanel.Companion.getClass();
        dataNode.set(C0AWF.LIZJ, Long.valueOf(j));
    }
}
