package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVS;
import com.bytedance.android.livesdk.link.model.IBasicInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBasicInfo_CountDownFlexImpl extends FlexModelBase<IBasicInfo.CountDown> implements IBasicInfo.CountDown, C07WH {
    public final String text;
    public final long timestamp;

    public IBasicInfo_CountDownFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBasicInfo.CountDown.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBasicInfo.CountDown
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IBasicInfo.CountDown.Companion.getClass();
        return (String) dataNode.get(C0AVS.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBasicInfo.CountDown
    public long getTimestamp() {
        FlexDataNode dataNode = getDataNode();
        IBasicInfo.CountDown.Companion.getClass();
        return ((Long) dataNode.get(C0AVS.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBasicInfo_CountDownFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBasicInfo.CountDown.Companion.getClass();
        dataNode.initWith(reader, C0AVS.LIZLLL);
    }
}
