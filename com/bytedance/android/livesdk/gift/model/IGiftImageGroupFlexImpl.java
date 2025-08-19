package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C263110ACs;
import com.bytedance.android.live.api.IImageModel;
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
public class IGiftImageGroupFlexImpl extends FlexModelBase<IGiftImageGroup> implements IGiftImageGroup, C07WH {
    public final Map<Integer, IImageModel> giftImageMap;

    public IGiftImageGroupFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftImageGroup.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftImageGroup
    public Map<Integer, IImageModel> getGiftImageMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IGiftImageGroup.Companion.getClass();
        return (Map) dataNode.get(C263110ACs.LIZIZ, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftImageGroupFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGiftImageGroup.Companion.getClass();
        dataNode.initWith(reader, C263110ACs.LIZJ);
    }
}
