package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A50;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class KickOutResponseFlexImpl extends FlexModelBase<KickOutResponse> implements KickOutResponse, C07WH {
    public String openId;

    public KickOutResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(KickOutResponse.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.KickOutResponse
    public String getOpenId() {
        FlexDataNode dataNode = getDataNode();
        KickOutResponse.Companion.getClass();
        return (String) dataNode.get(C0A50.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.KickOutResponse
    public void setOpenId(String str) {
        FlexDataNode dataNode = getDataNode();
        KickOutResponse.Companion.getClass();
        dataNode.set(C0A50.LIZIZ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KickOutResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        KickOutResponse.Companion.getClass();
        dataNode.initWith(reader, C0A50.LIZJ);
    }
}
