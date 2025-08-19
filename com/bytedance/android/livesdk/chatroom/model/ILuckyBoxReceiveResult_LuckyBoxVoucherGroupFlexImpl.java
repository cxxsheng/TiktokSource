package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17UC;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILuckyBoxReceiveResult_LuckyBoxVoucherGroupFlexImpl extends FlexModelBase<ILuckyBoxReceiveResult.LuckyBoxVoucherGroup> implements ILuckyBoxReceiveResult.LuckyBoxVoucherGroup, C07WH {
    public final long expireTime;
    public final String faceValue;
    public final String subTitle;
    public final String title;
    public final String unit;

    public ILuckyBoxReceiveResult_LuckyBoxVoucherGroupFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxVoucherGroup
    public long getExpireTime() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.Companion.getClass();
        return ((Long) dataNode.get(C17UC.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxVoucherGroup
    public String getFaceValue() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.Companion.getClass();
        return (String) dataNode.get(C17UC.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxVoucherGroup
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.Companion.getClass();
        return (String) dataNode.get(C17UC.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxVoucherGroup
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.Companion.getClass();
        return (String) dataNode.get(C17UC.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxVoucherGroup
    public String getUnit() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.Companion.getClass();
        return (String) dataNode.get(C17UC.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxReceiveResult_LuckyBoxVoucherGroupFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxVoucherGroup.Companion.getClass();
        dataNode.initWith(reader, C17UC.LJI);
    }
}
