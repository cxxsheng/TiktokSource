package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AJ9;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBaseGiftFlexImpl extends FlexModelBase<IBaseGift> implements IBaseGift, C07WH {
    public final int bizType;
    public final int diamondCount;
    public final Map<Integer, IGiftImageGroup> giftImageGroupMap;
    public final long id;
    public final String name;
    public final long topicId;

    public IBaseGiftFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBaseGift.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBaseGift
    public int getBizType() {
        FlexDataNode dataNode = getDataNode();
        IBaseGift.Companion.getClass();
        return ((Integer) dataNode.get(C0AJ9.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBaseGift
    public int getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        IBaseGift.Companion.getClass();
        return ((Integer) dataNode.get(C0AJ9.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBaseGift
    public Map<Integer, IGiftImageGroup> getGiftImageGroupMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBaseGift.Companion.getClass();
        return (Map) dataNode.get(C0AJ9.LJFF, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBaseGift
    public long getId() {
        FlexDataNode dataNode = getDataNode();
        IBaseGift.Companion.getClass();
        return ((Long) dataNode.get(C0AJ9.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBaseGift
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IBaseGift.Companion.getClass();
        return (String) dataNode.get(C0AJ9.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IBaseGift
    public long getTopicId() {
        FlexDataNode dataNode = getDataNode();
        IBaseGift.Companion.getClass();
        return ((Long) dataNode.get(C0AJ9.LJI, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBaseGiftFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBaseGift.Companion.getClass();
        dataNode.initWith(reader, C0AJ9.LJII);
    }
}
