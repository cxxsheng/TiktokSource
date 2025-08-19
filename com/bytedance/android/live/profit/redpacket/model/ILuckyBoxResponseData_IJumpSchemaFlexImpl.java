package com.bytedance.android.live.profit.redpacket.model;

import X.C07WH;
import X.C17XZ;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILuckyBoxResponseData_IJumpSchemaFlexImpl extends FlexModelBase<ILuckyBoxResponseData.IJumpSchema> implements ILuckyBoxResponseData.IJumpSchema, C07WH {
    public String jumpSchema;
    public String jumpText;

    public ILuckyBoxResponseData_IJumpSchemaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxResponseData.IJumpSchema.class));
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IJumpSchema
    public String getJumpSchema() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.IJumpSchema.Companion.getClass();
        return (String) dataNode.get(C17XZ.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IJumpSchema
    public String getJumpText() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.IJumpSchema.Companion.getClass();
        return (String) dataNode.get(C17XZ.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxResponseData_IJumpSchemaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.IJumpSchema.Companion.getClass();
        dataNode.initWith(reader, C17XZ.LIZLLL);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IJumpSchema
    public void setJumpSchema(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.IJumpSchema.Companion.getClass();
        dataNode.set(C17XZ.LIZJ, value);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IJumpSchema
    public void setJumpText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.IJumpSchema.Companion.getClass();
        dataNode.set(C17XZ.LIZIZ, value);
    }
}
