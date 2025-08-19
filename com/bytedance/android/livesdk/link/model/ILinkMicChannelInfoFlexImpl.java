package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267960AVj;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicChannelInfoFlexImpl extends FlexModelBase<ILinkMicChannelInfo> implements ILinkMicChannelInfo, C07WH {
    public final long dimension;
    public final long layout;
    public final long vendor;

    public ILinkMicChannelInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkMicChannelInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicChannelInfo
    public long getDimension() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicChannelInfo.Companion.getClass();
        return ((Long) dataNode.get(C267960AVj.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicChannelInfo
    public long getLayout() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicChannelInfo.Companion.getClass();
        return ((Long) dataNode.get(C267960AVj.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicChannelInfo
    public long getVendor() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicChannelInfo.Companion.getClass();
        return ((Long) dataNode.get(C267960AVj.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkMicChannelInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkMicChannelInfo.Companion.getClass();
        dataNode.initWith(reader, C267960AVj.LJ);
    }
}
