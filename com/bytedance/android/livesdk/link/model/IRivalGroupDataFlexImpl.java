package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267750AUo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRivalGroupDataFlexImpl extends FlexModelBase<IRivalGroupData> implements IRivalGroupData, C07WH {
    public final String logId;

    public IRivalGroupDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalGroupData.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalGroupData
    public String getLogId() {
        FlexDataNode dataNode = getDataNode();
        IRivalGroupData.Companion.getClass();
        return (String) dataNode.get(C267750AUo.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalGroupDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRivalGroupData.Companion.getClass();
        dataNode.initWith(reader, C267750AUo.LIZJ);
    }
}
