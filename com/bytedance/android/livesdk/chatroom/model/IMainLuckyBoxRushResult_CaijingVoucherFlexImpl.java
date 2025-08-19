package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17U0;
import com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult;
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
public class IMainLuckyBoxRushResult_CaijingVoucherFlexImpl extends FlexModelBase<IMainLuckyBoxRushResult.CaijingVoucher> implements IMainLuckyBoxRushResult.CaijingVoucher, C07WH {
    public String activityId;
    public List<? extends IMainLuckyBoxRushResult.VoucherGroup> voucherList;
    public String voucherName;

    public IMainLuckyBoxRushResult_CaijingVoucherFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IMainLuckyBoxRushResult.CaijingVoucher.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.CaijingVoucher
    public String getActivityId() {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.CaijingVoucher.Companion.getClass();
        return (String) dataNode.get(C17U0.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.CaijingVoucher
    public List<IMainLuckyBoxRushResult.VoucherGroup> getVoucherList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.CaijingVoucher.Companion.getClass();
        return (List) dataNode.get(C17U0.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.CaijingVoucher
    public String getVoucherName() {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.CaijingVoucher.Companion.getClass();
        return (String) dataNode.get(C17U0.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.CaijingVoucher
    public void setActivityId(String str) {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.CaijingVoucher.Companion.getClass();
        dataNode.set(C17U0.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.CaijingVoucher
    public void setVoucherList(List<? extends IMainLuckyBoxRushResult.VoucherGroup> list) {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.CaijingVoucher.Companion.getClass();
        dataNode.set(C17U0.LIZIZ, list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.CaijingVoucher
    public void setVoucherName(String str) {
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.CaijingVoucher.Companion.getClass();
        dataNode.set(C17U0.LIZLLL, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMainLuckyBoxRushResult_CaijingVoucherFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IMainLuckyBoxRushResult.CaijingVoucher.Companion.getClass();
        dataNode.initWith(reader, C17U0.LJ);
    }
}
