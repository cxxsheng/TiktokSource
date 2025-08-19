package com.bytedance.android.live.profit.format.voicechat.model;

import X.C07WH;
import X.C17YH;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IVoiceChatStartInfoFlexImpl extends FlexModelBase<IVoiceChatStartInfo> implements IVoiceChatStartInfo, C07WH {
    public final long countDown;
    public final String rtcAppId;
    public final String rtcBusinessId;
    public final String rtcRoomId;
    public final String rtcToken;
    public final long sessionId;
    public final long startTime;

    public IVoiceChatStartInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IVoiceChatStartInfo.class));
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo
    public long getCountDown() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartInfo.Companion.getClass();
        return ((Long) dataNode.get(C17YH.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo
    public String getRtcAppId() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartInfo.Companion.getClass();
        return (String) dataNode.get(C17YH.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo
    public String getRtcBusinessId() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartInfo.Companion.getClass();
        return (String) dataNode.get(C17YH.LJII, "");
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo
    public String getRtcRoomId() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartInfo.Companion.getClass();
        return (String) dataNode.get(C17YH.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo
    public String getRtcToken() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartInfo.Companion.getClass();
        return (String) dataNode.get(C17YH.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo
    public long getSessionId() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartInfo.Companion.getClass();
        return ((Long) dataNode.get(C17YH.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo
    public long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartInfo.Companion.getClass();
        return ((Long) dataNode.get(C17YH.LJFF, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IVoiceChatStartInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartInfo.Companion.getClass();
        dataNode.initWith(reader, C17YH.LJIIIIZZ);
    }
}
