package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import X.C2522209nl;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class GameToolCounterPlayerFlexImpl extends FlexModelBase<GameToolCounterPlayer> implements GameToolCounterPlayer, C07WH {
    public final String point;
    public final long roomId;

    public GameToolCounterPlayerFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GameToolCounterPlayer.class));
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.GameToolCounterPlayer
    public String getPoint() {
        FlexDataNode dataNode = getDataNode();
        GameToolCounterPlayer.Companion.getClass();
        return (String) dataNode.get(C2522209nl.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.GameToolCounterPlayer
    public long getRoomId() {
        FlexDataNode dataNode = getDataNode();
        GameToolCounterPlayer.Companion.getClass();
        return ((Long) dataNode.get(C2522209nl.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameToolCounterPlayerFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        GameToolCounterPlayer.Companion.getClass();
        dataNode.initWith(reader, C2522209nl.LIZLLL);
    }
}
