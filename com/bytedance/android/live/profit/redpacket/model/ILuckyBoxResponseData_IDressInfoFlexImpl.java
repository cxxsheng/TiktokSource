package com.bytedance.android.live.profit.redpacket.model;

import X.C07WH;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILuckyBoxResponseData_IDressInfoFlexImpl extends FlexModelBase<ILuckyBoxResponseData.IDressInfo> implements ILuckyBoxResponseData.IDressInfo, C07WH {
    public String dressId;
    public long dressOfflineTime;
    public ILuckyBoxResponseData.IJumpSchema sameBoxJumpSchema;
    public CachedModelProperty<ILuckyBoxResponseData.IJumpSchema> sameBoxJumpSchemaDelegate;

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IDressInfo
    public ILuckyBoxResponseData.IJumpSchema getSameBoxJumpSchema() {
        return this.sameBoxJumpSchemaDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IDressInfo
    public void setSameBoxJumpSchema(ILuckyBoxResponseData.IJumpSchema value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.sameBoxJumpSchemaDelegate.setValue(value);
    }

    public ILuckyBoxResponseData_IDressInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxResponseData.IDressInfo.class));
        ILuckyBoxResponseData.IDressInfo.Companion.getClass();
        this.sameBoxJumpSchemaDelegate = new CachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.IDressInfo.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IDressInfo
    public String getDressId() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.IDressInfo.Companion.getClass();
        return (String) dataNode.get(ILuckyBoxResponseData.IDressInfo.Companion.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IDressInfo
    public long getDressOfflineTime() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.IDressInfo.Companion.getClass();
        return ((Long) dataNode.get(ILuckyBoxResponseData.IDressInfo.Companion.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IDressInfo
    public void setDressId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.IDressInfo.Companion.getClass();
        dataNode.set(ILuckyBoxResponseData.IDressInfo.Companion.LIZIZ, value);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData.IDressInfo
    public void setDressOfflineTime(long j) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxResponseData.IDressInfo.Companion.getClass();
        dataNode.set(ILuckyBoxResponseData.IDressInfo.Companion.LIZJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxResponseData_IDressInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILuckyBoxResponseData.IDressInfo.Companion.getClass();
        this.sameBoxJumpSchemaDelegate = new CachedModelProperty<>(getDataNode(), ILuckyBoxResponseData.IDressInfo.Companion.LIZLLL, null);
        getDataNode().initWith(reader, ILuckyBoxResponseData.IDressInfo.Companion.LJ);
    }
}
