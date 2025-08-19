package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17UB;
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
public class ILuckyBoxReceiveResult_LuckyBoxCaijingVoucherFlexImpl extends FlexModelBase<ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher> implements ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher, C07WH {
    public String activityId;
    public List<? extends ILuckyBoxReceiveResult.LuckyBoxVoucherGroup> voucherList;
    public String voucherName;

    public ILuckyBoxReceiveResult_LuckyBoxCaijingVoucherFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher
    public String getActivityId() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.Companion.getClass();
        return (String) dataNode.get(C17UB.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher
    public List<ILuckyBoxReceiveResult.LuckyBoxVoucherGroup> getVoucherList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.Companion.getClass();
        return (List) dataNode.get(C17UB.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher
    public String getVoucherName() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.Companion.getClass();
        return (String) dataNode.get(C17UB.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher
    public void setActivityId(String str) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.Companion.getClass();
        dataNode.set(C17UB.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher
    public void setVoucherList(List<? extends ILuckyBoxReceiveResult.LuckyBoxVoucherGroup> list) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.Companion.getClass();
        dataNode.set(C17UB.LIZIZ, list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher
    public void setVoucherName(String str) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.Companion.getClass();
        dataNode.set(C17UB.LIZLLL, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxReceiveResult_LuckyBoxCaijingVoucherFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher.Companion.getClass();
        dataNode.initWith(reader, C17UB.LJ);
    }
}
