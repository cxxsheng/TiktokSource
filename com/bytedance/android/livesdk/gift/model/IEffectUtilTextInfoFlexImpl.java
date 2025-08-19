package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AE0;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IEffectUtilTextInfoFlexImpl extends FlexModelBase<IEffectUtilTextInfo> implements IEffectUtilTextInfo, C07WH {
    public final String content;
    public final String fontColor;
    public final long fontSize;
    public final String placeholderKey;

    public IEffectUtilTextInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IEffectUtilTextInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        IEffectUtilTextInfo.Companion.getClass();
        return (String) dataNode.get(C0AE0.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo
    public String getFontColor() {
        FlexDataNode dataNode = getDataNode();
        IEffectUtilTextInfo.Companion.getClass();
        return (String) dataNode.get(C0AE0.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo
    public long getFontSize() {
        FlexDataNode dataNode = getDataNode();
        IEffectUtilTextInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AE0.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IEffectUtilTextInfo
    public String getPlaceholderKey() {
        FlexDataNode dataNode = getDataNode();
        IEffectUtilTextInfo.Companion.getClass();
        return (String) dataNode.get(C0AE0.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IEffectUtilTextInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IEffectUtilTextInfo.Companion.getClass();
        dataNode.initWith(reader, C0AE0.LJFF);
    }
}
