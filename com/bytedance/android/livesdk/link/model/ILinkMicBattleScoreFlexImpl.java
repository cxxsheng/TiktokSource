package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267940AVh;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBattleScoreFlexImpl extends FlexModelBase<ILinkMicBattleScore> implements ILinkMicBattleScore, C07WH {
    public final long score;
    public final String userId;

    public ILinkMicBattleScoreFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkMicBattleScore.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleScore
    public long getScore() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleScore.Companion.getClass();
        return ((Long) dataNode.get(C267940AVh.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBattleScore
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleScore.Companion.getClass();
        Long l = (Long) dataNode.get(C267940AVh.LIZJ, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkMicBattleScoreFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkMicBattleScore.Companion.getClass();
        dataNode.initWith(reader, C267940AVh.LIZLLL);
    }
}
