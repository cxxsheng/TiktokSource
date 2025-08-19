package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AV9;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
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
public class IBattleAuxiliaryMessage_InviteContentFlexImpl extends FlexModelBase<IBattleAuxiliaryMessage.InviteContent> implements IBattleAuxiliaryMessage.InviteContent, C07WH {
    public final Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> auxiliaryScoreInfo;
    public final String inviteContent;

    public IBattleAuxiliaryMessage_InviteContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleAuxiliaryMessage.InviteContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.InviteContent
    public Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> getAuxiliaryScoreInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.InviteContent.Companion.getClass();
        return (Map) dataNode.get(C0AV9.LIZJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.InviteContent
    public String getInviteContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.InviteContent.Companion.getClass();
        return (String) dataNode.get(C0AV9.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleAuxiliaryMessage_InviteContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.InviteContent.Companion.getClass();
        dataNode.initWith(reader, C0AV9.LIZLLL);
    }
}
