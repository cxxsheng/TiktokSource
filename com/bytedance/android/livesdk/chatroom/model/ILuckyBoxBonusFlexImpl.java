package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17V1;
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
public class ILuckyBoxBonusFlexImpl extends FlexModelBase<ILuckyBoxBonus> implements ILuckyBoxBonus, C07WH {
    public String boxIdStr;
    public IConsumedGift consumedGift;
    public NullableCachedModelProperty<IConsumedGift> consumedGiftDelegate;
    public Integer openType;

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxBonus
    public IConsumedGift getConsumedGift() {
        return this.consumedGiftDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxBonus
    public void setConsumedGift(IConsumedGift iConsumedGift) {
        this.consumedGiftDelegate.setValue(iConsumedGift);
    }

    public ILuckyBoxBonusFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILuckyBoxBonus.class));
        ILuckyBoxBonus.Companion.getClass();
        this.consumedGiftDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V1.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxBonus
    public String getBoxIdStr() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxBonus.Companion.getClass();
        return (String) dataNode.get(C17V1.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxBonus
    public Integer getOpenType() {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxBonus.Companion.getClass();
        return (Integer) dataNode.get(C17V1.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxBonus
    public void setBoxIdStr(String str) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxBonus.Companion.getClass();
        dataNode.set(C17V1.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILuckyBoxBonus
    public void setOpenType(Integer num) {
        FlexDataNode dataNode = getDataNode();
        ILuckyBoxBonus.Companion.getClass();
        dataNode.set(C17V1.LIZJ, num);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILuckyBoxBonusFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILuckyBoxBonus.Companion.getClass();
        this.consumedGiftDelegate = new NullableCachedModelProperty<>(getDataNode(), C17V1.LIZIZ, null);
        getDataNode().initWith(reader, C17V1.LJ);
    }
}
