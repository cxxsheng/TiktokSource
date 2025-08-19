package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17UA;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILuckyBoxReceiveResult_LuckyBoxExpandAwardFlexImpl extends FlexModelBase<ILuckyBoxReceiveResult.LuckyBoxExpandAward> implements ILuckyBoxReceiveResult.LuckyBoxExpandAward, C07WH {
    public ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher caijingVoucher;
    public NullableCachedModelProperty<ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher> caijingVoucherDelegate;
    public String extraAward;

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxExpandAward
    public ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher getCaijingVoucher() {
        return this.caijingVoucherDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxExpandAward
    public void setCaijingVoucher(ILuckyBoxReceiveResult.LuckyBoxCaijingVoucher luckyBoxCaijingVoucher) {
        this.caijingVoucherDelegate.setValue(luckyBoxCaijingVoucher);
    }

    public ILuckyBoxReceiveResult_LuckyBoxExpandAwardFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxReceiveResult.LuckyBoxExpandAward.class));
        ILuckyBoxReceiveResult.LuckyBoxExpandAward.Companion.getClass();
        this.caijingVoucherDelegate = new NullableCachedModelProperty<>(getDataNode(), C17UA.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxExpandAward
    public String getExtraAward() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxExpandAward.Companion.getClass();
        return (String) dataNode.get(C17UA.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult.LuckyBoxExpandAward
    public void setExtraAward(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxReceiveResult.LuckyBoxExpandAward.Companion.getClass();
        dataNode.set(C17UA.LIZJ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxReceiveResult_LuckyBoxExpandAwardFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILuckyBoxReceiveResult.LuckyBoxExpandAward.Companion.getClass();
        this.caijingVoucherDelegate = new NullableCachedModelProperty<>(getDataNode(), C17UA.LIZIZ, null);
        getDataNode().initWith(reader, C17UA.LIZLLL);
    }
}
