package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AU4;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBizStartResponseDataFlexImpl extends FlexModelBase<IBizStartResponseData> implements IBizStartResponseData, C07WH {
    public final String bizExtra;
    public final int pushType;

    public IBizStartResponseDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBizStartResponseData.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBizStartResponseData
    public String getBizExtra() {
        FlexDataNode dataNode = getDataNode();
        IBizStartResponseData.Companion.getClass();
        return (String) dataNode.get(C0AU4.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBizStartResponseData
    public int getPushType() {
        FlexDataNode dataNode = getDataNode();
        IBizStartResponseData.Companion.getClass();
        return ((Integer) dataNode.get(C0AU4.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBizStartResponseDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBizStartResponseData.Companion.getClass();
        dataNode.initWith(reader, C0AU4.LIZLLL);
    }
}
