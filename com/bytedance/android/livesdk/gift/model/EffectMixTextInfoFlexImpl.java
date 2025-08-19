package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C1639010se0;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class EffectMixTextInfoFlexImpl extends FlexModelBase<EffectMixTextInfo> implements EffectMixTextInfo, C07WH {
    public String content;
    public String fontColor;
    public Long fontSize;
    public String placeholderKey;

    public EffectMixTextInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(EffectMixTextInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixTextInfo
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        EffectMixTextInfo.Companion.getClass();
        return (String) dataNode.get(C1639010se0.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixTextInfo
    public String getFontColor() {
        FlexDataNode dataNode = getDataNode();
        EffectMixTextInfo.Companion.getClass();
        return (String) dataNode.get(C1639010se0.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixTextInfo
    public Long getFontSize() {
        FlexDataNode dataNode = getDataNode();
        EffectMixTextInfo.Companion.getClass();
        return (Long) dataNode.get(C1639010se0.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixTextInfo
    public String getPlaceholderKey() {
        FlexDataNode dataNode = getDataNode();
        EffectMixTextInfo.Companion.getClass();
        return (String) dataNode.get(C1639010se0.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixTextInfo
    public void setContent(String str) {
        FlexDataNode dataNode = getDataNode();
        EffectMixTextInfo.Companion.getClass();
        dataNode.set(C1639010se0.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixTextInfo
    public void setFontColor(String str) {
        FlexDataNode dataNode = getDataNode();
        EffectMixTextInfo.Companion.getClass();
        dataNode.set(C1639010se0.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixTextInfo
    public void setFontSize(Long l) {
        FlexDataNode dataNode = getDataNode();
        EffectMixTextInfo.Companion.getClass();
        dataNode.set(C1639010se0.LIZLLL, l);
    }

    @Override // com.bytedance.android.livesdk.gift.model.EffectMixTextInfo
    public void setPlaceholderKey(String str) {
        FlexDataNode dataNode = getDataNode();
        EffectMixTextInfo.Companion.getClass();
        dataNode.set(C1639010se0.LIZIZ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EffectMixTextInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        EffectMixTextInfo.Companion.getClass();
        dataNode.initWith(reader, C1639010se0.LJFF);
    }
}
