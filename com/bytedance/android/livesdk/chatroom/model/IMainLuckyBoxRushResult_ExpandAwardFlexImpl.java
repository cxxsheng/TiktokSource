package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C21078817Tz;
import com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainLuckyBoxRushResult_ExpandAwardFlexImpl extends FlexModelBase<IMainLuckyBoxRushResult.ExpandAward> implements IMainLuckyBoxRushResult.ExpandAward, C07WH {
    public IMainLuckyBoxRushResult.CaijingVoucher caijingVoucher;
    public NullableCachedModelProperty<IMainLuckyBoxRushResult.CaijingVoucher> caijingVoucherDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.ExpandAward
    public IMainLuckyBoxRushResult.CaijingVoucher getCaijingVoucher() {
        return this.caijingVoucherDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IMainLuckyBoxRushResult.ExpandAward
    public void setCaijingVoucher(IMainLuckyBoxRushResult.CaijingVoucher caijingVoucher) {
        this.caijingVoucherDelegate.setValue(caijingVoucher);
    }

    public IMainLuckyBoxRushResult_ExpandAwardFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IMainLuckyBoxRushResult.ExpandAward.class));
        IMainLuckyBoxRushResult.ExpandAward.Companion.getClass();
        this.caijingVoucherDelegate = new NullableCachedModelProperty<>(getDataNode(), C21078817Tz.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMainLuckyBoxRushResult_ExpandAwardFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IMainLuckyBoxRushResult.ExpandAward.Companion.getClass();
        this.caijingVoucherDelegate = new NullableCachedModelProperty<>(getDataNode(), C21078817Tz.LIZIZ, null);
        getDataNode().initWith(reader, C21078817Tz.LIZJ);
    }
}
