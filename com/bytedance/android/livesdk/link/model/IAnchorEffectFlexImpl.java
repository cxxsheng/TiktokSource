package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVJ;
import com.bytedance.android.livesdk.link.model.IAnchorEffect;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorEffectFlexImpl extends FlexModelBase<IAnchorEffect> implements IAnchorEffect, C07WH {
    public final List<IEffectInfo> effectList;
    public final Map<Long, IAnchorEffect.EffectInfoList> effectMap;

    public IAnchorEffectFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorEffect.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorEffect
    public List<IEffectInfo> getEffectList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IAnchorEffect.Companion.getClass();
        return (List) dataNode.get(C0AVJ.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorEffect
    public Map<Long, IAnchorEffect.EffectInfoList> getEffectMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IAnchorEffect.Companion.getClass();
        Map<Long, IAnchorEffect.EffectInfoList> map = (Map) dataNode.get(C0AVJ.LIZJ, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorEffectFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAnchorEffect.Companion.getClass();
        dataNode.initWith(reader, C0AVJ.LIZLLL);
    }
}
