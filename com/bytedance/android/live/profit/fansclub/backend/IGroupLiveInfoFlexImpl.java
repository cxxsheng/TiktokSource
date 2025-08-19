package com.bytedance.android.live.profit.fansclub.backend;

import X.C07WH;
import X.C17XR;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IGroupLiveInfoFlexImpl extends FlexModelBase<IGroupLiveInfo> implements IGroupLiveInfo, C07WH {
    public final boolean isManualSelect;
    public final String selectAnchorId;

    public IGroupLiveInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGroupLiveInfo.class));
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGroupLiveInfo
    public String getSelectAnchorId() {
        FlexDataNode dataNode = getDataNode();
        IGroupLiveInfo.Companion.getClass();
        return (String) dataNode.get(C17XR.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGroupLiveInfo
    public boolean isManualSelect() {
        FlexDataNode dataNode = getDataNode();
        IGroupLiveInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C17XR.LIZJ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGroupLiveInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGroupLiveInfo.Companion.getClass();
        dataNode.initWith(reader, C17XR.LIZLLL);
    }
}
