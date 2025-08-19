package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import X.C17XY;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GameRoundStartResponseFlexImpl extends FlexModelBase<GameRoundStartResponse> implements GameRoundStartResponse, C07WH {
    public final long roundId;

    public GameRoundStartResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GameRoundStartResponse.class));
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.GameRoundStartResponse
    public long getRoundId() {
        FlexDataNode dataNode = getDataNode();
        GameRoundStartResponse.Companion.getClass();
        return ((Long) dataNode.get(C17XY.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameRoundStartResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        GameRoundStartResponse.Companion.getClass();
        dataNode.initWith(reader, C17XY.LIZJ);
    }
}
