package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVA;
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
public class IBattleAuxiliaryMessage_ReplyContentFlexImpl extends FlexModelBase<IBattleAuxiliaryMessage.ReplyContent> implements IBattleAuxiliaryMessage.ReplyContent, C07WH {
    public final Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> auxiliaryScoreInfo;
    public final String replyContent;

    public IBattleAuxiliaryMessage_ReplyContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleAuxiliaryMessage.ReplyContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.ReplyContent
    public Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> getAuxiliaryScoreInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.ReplyContent.Companion.getClass();
        return (Map) dataNode.get(C0AVA.LIZJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.ReplyContent
    public String getReplyContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.ReplyContent.Companion.getClass();
        return (String) dataNode.get(C0AVA.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleAuxiliaryMessage_ReplyContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.ReplyContent.Companion.getClass();
        dataNode.initWith(reader, C0AVA.LIZLLL);
    }
}
