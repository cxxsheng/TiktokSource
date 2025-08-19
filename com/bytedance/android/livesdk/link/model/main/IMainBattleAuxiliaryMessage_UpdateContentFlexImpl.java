package com.bytedance.android.livesdk.link.model.main;

import X.C07WH;
import X.C0AUO;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
import com.bytedance.android.livesdk.link.model.main.IMainBattleAuxiliaryMessage;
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
public class IMainBattleAuxiliaryMessage_UpdateContentFlexImpl extends FlexModelBase<IMainBattleAuxiliaryMessage.UpdateContent> implements IMainBattleAuxiliaryMessage.UpdateContent, C07WH {
    public final Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> auxiliaryScoreInfo;

    public IMainBattleAuxiliaryMessage_UpdateContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IMainBattleAuxiliaryMessage.UpdateContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.main.IMainBattleAuxiliaryMessage.UpdateContent
    public Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> getAuxiliaryScoreInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IMainBattleAuxiliaryMessage.UpdateContent.Companion.getClass();
        return (Map) dataNode.get(C0AUO.LIZIZ, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMainBattleAuxiliaryMessage_UpdateContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IMainBattleAuxiliaryMessage.UpdateContent.Companion.getClass();
        dataNode.initWith(reader, C0AUO.LIZJ);
    }
}
