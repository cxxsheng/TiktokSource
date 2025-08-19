package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AV7;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleAuxiliaryMessage_RejectContentFlexImpl extends FlexModelBase<IBattleAuxiliaryMessage.RejectContent> implements IBattleAuxiliaryMessage.RejectContent, C07WH {
    public final String rejectContent;

    public IBattleAuxiliaryMessage_RejectContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleAuxiliaryMessage.RejectContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.RejectContent
    public String getRejectContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.RejectContent.Companion.getClass();
        return (String) dataNode.get(C0AV7.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleAuxiliaryMessage_RejectContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.RejectContent.Companion.getClass();
        dataNode.initWith(reader, C0AV7.LIZJ);
    }
}
