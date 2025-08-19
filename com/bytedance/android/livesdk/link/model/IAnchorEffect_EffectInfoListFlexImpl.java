package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVK;
import com.bytedance.android.livesdk.link.model.IAnchorEffect;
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
public class IAnchorEffect_EffectInfoListFlexImpl extends FlexModelBase<IAnchorEffect.EffectInfoList> implements IAnchorEffect.EffectInfoList, C07WH {
    public final List<IEffectInfo> effectMap;

    public IAnchorEffect_EffectInfoListFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorEffect.EffectInfoList.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorEffect.EffectInfoList
    public List<IEffectInfo> getEffectMap() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IAnchorEffect.EffectInfoList.Companion.getClass();
        return (List) dataNode.get(C0AVK.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorEffect_EffectInfoListFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAnchorEffect.EffectInfoList.Companion.getClass();
        dataNode.initWith(reader, C0AVK.LIZJ);
    }
}
