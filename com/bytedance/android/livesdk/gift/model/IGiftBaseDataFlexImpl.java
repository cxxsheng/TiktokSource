package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AJA;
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
public class IGiftBaseDataFlexImpl extends FlexModelBase<IGiftBaseData> implements IGiftBaseData, C07WH {
    public List<? extends IBaseGift> baseGiftList;
    public long version;

    public IGiftBaseDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftBaseData.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBaseData
    public List<IBaseGift> getBaseGiftList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IGiftBaseData.Companion.getClass();
        return (List) dataNode.get(C0AJA.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBaseData
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        IGiftBaseData.Companion.getClass();
        return ((Long) dataNode.get(C0AJA.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftBaseDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGiftBaseData.Companion.getClass();
        dataNode.initWith(reader, C0AJA.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBaseData
    public void setBaseGiftList(List<? extends IBaseGift> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IGiftBaseData.Companion.getClass();
        dataNode.set(C0AJA.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBaseData
    public void setVersion(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftBaseData.Companion.getClass();
        dataNode.set(C0AJA.LIZJ, Long.valueOf(j));
    }
}
