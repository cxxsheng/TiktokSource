package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17U1;
import com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainLuckyBoxRushResult_VoucherGroupFlexImpl extends FlexModelBase<IMainLuckyBoxRushResult.VoucherGroup> implements IMainLuckyBoxRushResult.VoucherGroup, C07WH {
    public final long expireTime;
    public final String faceValue;
    public final String subTitle;
    public final String title;
    public final String unit;

    public IMainLuckyBoxRushResult_VoucherGroupFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IMainLuckyBoxRushResult.VoucherGroup.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.VoucherGroup
    public long getExpireTime() {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.VoucherGroup.Companion.getClass();
        return ((Long) dataNode.get(C17U1.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.VoucherGroup
    public String getFaceValue() {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.VoucherGroup.Companion.getClass();
        return (String) dataNode.get(C17U1.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.VoucherGroup
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.VoucherGroup.Companion.getClass();
        return (String) dataNode.get(C17U1.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.VoucherGroup
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.VoucherGroup.Companion.getClass();
        return (String) dataNode.get(C17U1.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.VoucherGroup
    public String getUnit() {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.VoucherGroup.Companion.getClass();
        return (String) dataNode.get(C17U1.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMainLuckyBoxRushResult_VoucherGroupFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.VoucherGroup.Companion.getClass();
        dataNode.initWith(reader, C17U1.LJI);
    }
}
