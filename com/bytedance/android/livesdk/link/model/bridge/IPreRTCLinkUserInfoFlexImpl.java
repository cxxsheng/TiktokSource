package com.bytedance.android.livesdk.link.model.bridge;

import X.C07WH;
import X.C0AJ1;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPreRTCLinkUserInfoFlexImpl extends FlexModelBase<IPreRTCLinkUserInfo> implements IPreRTCLinkUserInfo, C07WH {
    public final int linkStatus;
    public final String linkmicIdStr;
    public final boolean rtcPushStream;

    public IPreRTCLinkUserInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPreRTCLinkUserInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo
    public int getLinkStatus() {
        FlexDataNode dataNode = getDataNode();
        IPreRTCLinkUserInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AJ1.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo
    public String getLinkmicIdStr() {
        FlexDataNode dataNode = getDataNode();
        IPreRTCLinkUserInfo.Companion.getClass();
        return (String) dataNode.get(C0AJ1.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo
    public boolean getRtcPushStream() {
        FlexDataNode dataNode = getDataNode();
        IPreRTCLinkUserInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AJ1.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPreRTCLinkUserInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPreRTCLinkUserInfo.Companion.getClass();
        dataNode.initWith(reader, C0AJ1.LJ);
    }
}
