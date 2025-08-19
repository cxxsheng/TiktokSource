package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C2564309uY;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGiftLiteTrayInfoFlexImpl extends FlexModelBase<IGiftLiteTrayInfo> implements IGiftLiteTrayInfo, C07WH {
    public long duration;

    public IGiftLiteTrayInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftLiteTrayInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftLiteTrayInfo
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        IGiftLiteTrayInfo.Companion.getClass();
        return ((Long) dataNode.get(C2564309uY.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftLiteTrayInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGiftLiteTrayInfo.Companion.getClass();
        dataNode.initWith(reader, C2564309uY.LIZJ);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftLiteTrayInfo
    public void setDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        IGiftLiteTrayInfo.Companion.getClass();
        dataNode.set(C2564309uY.LIZIZ, Long.valueOf(j));
    }
}
