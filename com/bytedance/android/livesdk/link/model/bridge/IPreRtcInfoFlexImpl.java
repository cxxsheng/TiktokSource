package com.bytedance.android.livesdk.link.model.bridge;

import X.C07WH;
import X.C0AD9;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPreRtcInfoFlexImpl extends FlexModelBase<IPreRtcInfo> implements IPreRtcInfo, C07WH {
    public final Map<Long, IPreRTCLinkUserInfo> preRtcUserInfo;
    public final boolean rtcJoinChannel;
    public final long version;

    public IPreRtcInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPreRtcInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo
    public Map<Long, IPreRTCLinkUserInfo> getPreRtcUserInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IPreRtcInfo.Companion.getClass();
        return (Map) dataNode.get(C0AD9.LIZIZ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo
    public boolean getRtcJoinChannel() {
        FlexDataNode dataNode = getDataNode();
        IPreRtcInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AD9.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        IPreRtcInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AD9.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPreRtcInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPreRtcInfo.Companion.getClass();
        dataNode.initWith(reader, C0AD9.LJ);
    }
}
