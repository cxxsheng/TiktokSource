package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C17V2;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IConsumedGiftFlexImpl extends FlexModelBase<IConsumedGift> implements IConsumedGift, C07WH {
    public Long diamondCount;
    public String icon;
    public Long id;

    public IConsumedGiftFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IConsumedGift.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IConsumedGift
    public Long getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        IConsumedGift.Companion.getClass();
        return (Long) dataNode.get(C17V2.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IConsumedGift
    public String getIcon() {
        FlexDataNode dataNode = getDataNode();
        IConsumedGift.Companion.getClass();
        return (String) dataNode.get(C17V2.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IConsumedGift
    public Long getId() {
        FlexDataNode dataNode = getDataNode();
        IConsumedGift.Companion.getClass();
        return (Long) dataNode.get(C17V2.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IConsumedGift
    public void setDiamondCount(Long l) {
        FlexDataNode dataNode = getDataNode();
        IConsumedGift.Companion.getClass();
        dataNode.set(C17V2.LIZJ, l);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IConsumedGift
    public void setIcon(String str) {
        FlexDataNode dataNode = getDataNode();
        IConsumedGift.Companion.getClass();
        dataNode.set(C17V2.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IConsumedGift
    public void setId(Long l) {
        FlexDataNode dataNode = getDataNode();
        IConsumedGift.Companion.getClass();
        dataNode.set(C17V2.LIZIZ, l);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IConsumedGiftFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IConsumedGift.Companion.getClass();
        dataNode.initWith(reader, C17V2.LJ);
    }
}
