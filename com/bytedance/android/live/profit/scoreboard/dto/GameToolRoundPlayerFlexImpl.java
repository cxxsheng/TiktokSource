package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import X.C2522809nr;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class GameToolRoundPlayerFlexImpl extends FlexModelBase<GameToolRoundPlayer> implements GameToolRoundPlayer, C07WH {
    public final long roomId;

    public GameToolRoundPlayerFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GameToolRoundPlayer.class));
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.GameToolRoundPlayer
    public long getRoomId() {
        FlexDataNode dataNode = getDataNode();
        GameToolRoundPlayer.Companion.getClass();
        return ((Long) dataNode.get(C2522809nr.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameToolRoundPlayerFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        GameToolRoundPlayer.Companion.getClass();
        dataNode.initWith(reader, C2522809nr.LIZJ);
    }
}
