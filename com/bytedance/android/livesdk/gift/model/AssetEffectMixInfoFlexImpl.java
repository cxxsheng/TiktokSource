package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C1638990sdy;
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
/* loaded from: classes27.dex */
public class AssetEffectMixInfoFlexImpl extends FlexModelBase<AssetEffectMixInfo> implements AssetEffectMixInfo, C07WH {
    public List<? extends EffectMixImageInfo> effectMixImageInfoList;
    public List<? extends EffectMixTextInfo> effectMixTextInfoList;

    public AssetEffectMixInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(AssetEffectMixInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo
    public List<EffectMixImageInfo> getEffectMixImageInfoList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        AssetEffectMixInfo.Companion.getClass();
        return (List) dataNode.get(C1638990sdy.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo
    public List<EffectMixTextInfo> getEffectMixTextInfoList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        AssetEffectMixInfo.Companion.getClass();
        return (List) dataNode.get(C1638990sdy.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo
    public void setEffectMixTextInfoList(List<? extends EffectMixTextInfo> list) {
        FlexDataNode dataNode = getDataNode();
        AssetEffectMixInfo.Companion.getClass();
        dataNode.set(C1638990sdy.LIZJ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AssetEffectMixInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        AssetEffectMixInfo.Companion.getClass();
        dataNode.initWith(reader, C1638990sdy.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo
    public void setEffectMixImageInfoList(List<? extends EffectMixImageInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        AssetEffectMixInfo.Companion.getClass();
        dataNode.set(C1638990sdy.LIZIZ, value);
    }
}
