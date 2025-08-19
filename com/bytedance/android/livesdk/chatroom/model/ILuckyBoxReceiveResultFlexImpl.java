package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17U9;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILuckyBoxReceiveResultFlexImpl extends FlexModelBase<ILuckyBoxReceiveResult> implements ILuckyBoxReceiveResult, C07WH {
    public final List<ILuckyBoxReceiveResult.LuckyBoxResult> receiveInfo;

    public ILuckyBoxReceiveResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxReceiveResult.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult
    public List<ILuckyBoxReceiveResult.LuckyBoxResult> getReceiveInfo() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.Companion.getClass();
        return (List) dataNode.get(C17U9.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxReceiveResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.Companion.getClass();
        dataNode.initWith(reader, C17U9.LIZJ);
    }
}
