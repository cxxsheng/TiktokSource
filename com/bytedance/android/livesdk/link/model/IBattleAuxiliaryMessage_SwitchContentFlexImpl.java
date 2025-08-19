package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AV8;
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
public class IBattleAuxiliaryMessage_SwitchContentFlexImpl extends FlexModelBase<IBattleAuxiliaryMessage.SwitchContent> implements IBattleAuxiliaryMessage.SwitchContent, C07WH {
    public final String switchContent;

    public IBattleAuxiliaryMessage_SwitchContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleAuxiliaryMessage.SwitchContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.SwitchContent
    public String getSwitchContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.SwitchContent.Companion.getClass();
        return (String) dataNode.get(C0AV8.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleAuxiliaryMessage_SwitchContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleAuxiliaryMessage.SwitchContent.Companion.getClass();
        dataNode.initWith(reader, C0AV8.LIZJ);
    }
}
