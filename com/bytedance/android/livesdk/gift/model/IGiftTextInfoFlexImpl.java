package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AJJ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGiftTextInfoFlexImpl extends FlexModelBase<IGiftTextInfo> implements IGiftTextInfo, C07WH {
    public final String defaultGiftMainText;
    public final String defaultGiftSubText;

    public IGiftTextInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftTextInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTextInfo
    public String getDefaultGiftMainText() {
        FlexDataNode dataNode = getDataNode();
        IGiftTextInfo.Companion.getClass();
        return (String) dataNode.get(C0AJJ.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTextInfo
    public String getDefaultGiftSubText() {
        FlexDataNode dataNode = getDataNode();
        IGiftTextInfo.Companion.getClass();
        return (String) dataNode.get(C0AJJ.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftTextInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGiftTextInfo.Companion.getClass();
        dataNode.initWith(reader, C0AJJ.LIZLLL);
    }
}
