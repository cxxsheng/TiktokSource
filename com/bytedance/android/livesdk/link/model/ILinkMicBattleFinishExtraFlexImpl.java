package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACV;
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
public class ILinkMicBattleFinishExtraFlexImpl extends FlexModelBase<ILinkMicBattleFinishExtra> implements ILinkMicBattleFinishExtra, C07WH {
    public final Map<String, Boolean> followLeadMap;

    public ILinkMicBattleFinishExtraFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkMicBattleFinishExtra.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishExtra
    public Map<String, Boolean> getFollowLeadMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishExtra.Companion.getClass();
        return (Map) dataNode.get(C0ACV.LIZIZ, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattleFinishExtraFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleFinishExtra.Companion.getClass();
        dataNode.initWith(reader, C0ACV.LIZJ);
    }
}
