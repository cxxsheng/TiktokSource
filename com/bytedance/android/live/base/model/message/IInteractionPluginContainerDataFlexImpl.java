package com.bytedance.android.live.base.model.message;

import X.C07WH;
import X.C2592409z5;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IInteractionPluginContainerDataFlexImpl extends FlexModelBase<IInteractionPluginContainerData> implements IInteractionPluginContainerData, C07WH {
    public String miniAppId;
    public String payload;

    public IInteractionPluginContainerDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IInteractionPluginContainerData.class));
    }

    @Override // com.bytedance.android.live.base.model.message.IInteractionPluginContainerData
    public String getMiniAppId() {
        FlexDataNode dataNode = getDataNode();
        IInteractionPluginContainerData.Companion.getClass();
        return (String) dataNode.get(C2592409z5.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.base.model.message.IInteractionPluginContainerData
    public String getPayload() {
        FlexDataNode dataNode = getDataNode();
        IInteractionPluginContainerData.Companion.getClass();
        return (String) dataNode.get(C2592409z5.LIZJ, null);
    }

    @Override // com.bytedance.android.live.base.model.message.IInteractionPluginContainerData
    public void setMiniAppId(String str) {
        FlexDataNode dataNode = getDataNode();
        IInteractionPluginContainerData.Companion.getClass();
        dataNode.set(C2592409z5.LIZIZ, str);
    }

    @Override // com.bytedance.android.live.base.model.message.IInteractionPluginContainerData
    public void setPayload(String str) {
        FlexDataNode dataNode = getDataNode();
        IInteractionPluginContainerData.Companion.getClass();
        dataNode.set(C2592409z5.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IInteractionPluginContainerDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IInteractionPluginContainerData.Companion.getClass();
        dataNode.initWith(reader, C2592409z5.LIZLLL);
    }
}
