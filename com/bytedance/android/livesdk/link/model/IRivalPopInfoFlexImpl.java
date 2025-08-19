package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268060AVt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRivalPopInfoFlexImpl extends FlexModelBase<IRivalPopInfo> implements IRivalPopInfo, C07WH {
    public final String key;
    public final String lynxData;

    public IRivalPopInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalPopInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalPopInfo
    public String getKey() {
        FlexDataNode dataNode = getDataNode();
        IRivalPopInfo.Companion.getClass();
        return (String) dataNode.get(C268060AVt.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalPopInfo
    public String getLynxData() {
        FlexDataNode dataNode = getDataNode();
        IRivalPopInfo.Companion.getClass();
        return (String) dataNode.get(C268060AVt.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalPopInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRivalPopInfo.Companion.getClass();
        dataNode.initWith(reader, C268060AVt.LIZLLL);
    }
}
