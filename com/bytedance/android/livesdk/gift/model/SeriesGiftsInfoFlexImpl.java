package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264650AIq;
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
/* loaded from: classes51.dex */
public class SeriesGiftsInfoFlexImpl extends FlexModelBase<SeriesGiftsInfo> implements SeriesGiftsInfo, C07WH {
    public final boolean fullSend;
    public final String name;
    public final List<SeriesGift> seriesGiftList;

    public SeriesGiftsInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(SeriesGiftsInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo
    public boolean getFullSend() {
        FlexDataNode dataNode = getDataNode();
        SeriesGiftsInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C264650AIq.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        SeriesGiftsInfo.Companion.getClass();
        return (String) dataNode.get(C264650AIq.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo
    public List<SeriesGift> getSeriesGiftList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        SeriesGiftsInfo.Companion.getClass();
        return (List) dataNode.get(C264650AIq.LIZLLL, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeriesGiftsInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        SeriesGiftsInfo.Companion.getClass();
        dataNode.initWith(reader, C264650AIq.LJ);
    }
}
