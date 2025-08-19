package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C261340A5x;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class PermitResponseFlexImpl extends FlexModelBase<PermitResponse> implements PermitResponse, C07WH {
    public String accessToken;
    public long linkMicId;
    public String linkMicIdStr;
    public String remoteLinkerSessionId;
    public long rivalLinkmicId;
    public String rivalLinkmicIdStr;
    public String rtcExtInfo;
    public int vendor;

    public PermitResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(PermitResponse.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public String getAccessToken() {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        return (String) dataNode.get(C261340A5x.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public long getLinkMicId() {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        return ((Long) dataNode.get(C261340A5x.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public String getLinkMicIdStr() {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        return (String) dataNode.get(C261340A5x.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public String getRemoteLinkerSessionId() {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        return (String) dataNode.get(C261340A5x.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public long getRivalLinkmicId() {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        return ((Long) dataNode.get(C261340A5x.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public String getRivalLinkmicIdStr() {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        return (String) dataNode.get(C261340A5x.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public String getRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        return (String) dataNode.get(C261340A5x.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public int getVendor() {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        return ((Integer) dataNode.get(C261340A5x.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public void setAccessToken(String str) {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        dataNode.set(C261340A5x.LIZIZ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public void setLinkMicIdStr(String str) {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        dataNode.set(C261340A5x.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public void setRemoteLinkerSessionId(String str) {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        dataNode.set(C261340A5x.LJIIIIZZ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public void setRivalLinkmicIdStr(String str) {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        dataNode.set(C261340A5x.LJI, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public void setRtcExtInfo(String str) {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        dataNode.set(C261340A5x.LJII, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PermitResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        dataNode.initWith(reader, C261340A5x.LJIIIZ);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public void setLinkMicId(long j) {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        dataNode.set(C261340A5x.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public void setRivalLinkmicId(long j) {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        dataNode.set(C261340A5x.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse
    public void setVendor(int i) {
        FlexDataNode dataNode = getDataNode();
        PermitResponse.Companion.getClass();
        dataNode.set(C261340A5x.LIZLLL, Integer.valueOf(i));
    }
}
