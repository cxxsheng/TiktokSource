package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264640AIp;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class SeriesGiftFlexImpl extends FlexModelBase<SeriesGift> implements SeriesGift, C07WH {
    public final long giftId;

    public SeriesGiftFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(SeriesGift.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesGift
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        SeriesGift.Companion.getClass();
        return ((Long) dataNode.get(C264640AIp.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeriesGiftFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        SeriesGift.Companion.getClass();
        dataNode.initWith(reader, C264640AIp.LIZJ);
    }
}
