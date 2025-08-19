package com.bytedance.android.live.profit.format.voicechat.model;

import X.C07WH;
import X.C21087717Xk;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IVoiceChatStartButtonFlexImpl extends FlexModelBase<IVoiceChatStartButton> implements IVoiceChatStartButton, C07WH {
    public final String desc;
    public final long privilegeSource;
    public final String text;

    public IVoiceChatStartButtonFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IVoiceChatStartButton.class));
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartButton
    public String getDesc() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartButton.Companion.getClass();
        return (String) dataNode.get(C21087717Xk.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartButton
    public long getPrivilegeSource() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartButton.Companion.getClass();
        return ((Long) dataNode.get(C21087717Xk.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartButton
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartButton.Companion.getClass();
        return (String) dataNode.get(C21087717Xk.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IVoiceChatStartButtonFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IVoiceChatStartButton.Companion.getClass();
        dataNode.initWith(reader, C21087717Xk.LJ);
    }
}
