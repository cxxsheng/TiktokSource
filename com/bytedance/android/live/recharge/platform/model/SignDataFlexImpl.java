package com.bytedance.android.live.recharge.platform.model;

import X.C07WH;
import X.C21172217mX;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class SignDataFlexImpl extends FlexModelBase<SignData> implements SignData, C07WH {
    public final int payShowChannel;

    public SignDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(SignData.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.model.SignData
    public int getPayShowChannel() {
        FlexDataNode dataNode = getDataNode();
        SignData.Companion.getClass();
        return ((Integer) dataNode.get(C21172217mX.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SignDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        SignData.Companion.getClass();
        dataNode.initWith(reader, C21172217mX.LIZJ);
    }
}
