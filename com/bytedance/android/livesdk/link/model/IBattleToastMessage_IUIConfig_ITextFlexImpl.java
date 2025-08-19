package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2571209vf;
import com.bytedance.android.livesdk.link.model.IBattleToastMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleToastMessage_IUIConfig_ITextFlexImpl extends FlexModelBase<IBattleToastMessage.IUIConfig.IText> implements IBattleToastMessage.IUIConfig.IText, C07WH {
    public final String color;
    public final String content;

    public IBattleToastMessage_IUIConfig_ITextFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleToastMessage.IUIConfig.IText.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage.IUIConfig.IText
    public String getColor() {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.IUIConfig.IText.Companion.getClass();
        return (String) dataNode.get(C2571209vf.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage.IUIConfig.IText
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.IUIConfig.IText.Companion.getClass();
        return (String) dataNode.get(C2571209vf.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleToastMessage_IUIConfig_ITextFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleToastMessage.IUIConfig.IText.Companion.getClass();
        dataNode.initWith(reader, C2571209vf.LIZLLL);
    }
}
