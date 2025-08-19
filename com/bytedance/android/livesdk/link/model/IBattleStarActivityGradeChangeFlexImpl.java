package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUS;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleStarActivityGradeChangeFlexImpl extends FlexModelBase<IBattleStarActivityGradeChange> implements IBattleStarActivityGradeChange, C07WH {
    public final long score;
    public final long star;

    public IBattleStarActivityGradeChangeFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleStarActivityGradeChange.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStarActivityGradeChange
    public long getScore() {
        FlexDataNode dataNode = getDataNode();
        IBattleStarActivityGradeChange.Companion.getClass();
        return ((Long) dataNode.get(C0AUS.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStarActivityGradeChange
    public long getStar() {
        FlexDataNode dataNode = getDataNode();
        IBattleStarActivityGradeChange.Companion.getClass();
        return ((Long) dataNode.get(C0AUS.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleStarActivityGradeChangeFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleStarActivityGradeChange.Companion.getClass();
        dataNode.initWith(reader, C0AUS.LIZLLL);
    }
}
