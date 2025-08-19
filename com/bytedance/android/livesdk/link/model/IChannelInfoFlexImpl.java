package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACS;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IChannelInfoFlexImpl extends FlexModelBase<IChannelInfo> implements IChannelInfo, C07WH {
    public final int dimension;
    public final int layout;
    public final int vendor;

    public IChannelInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IChannelInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IChannelInfo
    public int getDimension() {
        FlexDataNode dataNode = getDataNode();
        IChannelInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0ACS.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IChannelInfo
    public int getLayout() {
        FlexDataNode dataNode = getDataNode();
        IChannelInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0ACS.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IChannelInfo
    public int getVendor() {
        FlexDataNode dataNode = getDataNode();
        IChannelInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0ACS.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IChannelInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IChannelInfo.Companion.getClass();
        dataNode.initWith(reader, C0ACS.LJ);
    }
}
