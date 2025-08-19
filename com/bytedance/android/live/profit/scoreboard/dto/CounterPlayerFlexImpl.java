package com.bytedance.android.live.profit.scoreboard.dto;

import X.C07WH;
import X.C21087217Xf;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class CounterPlayerFlexImpl extends FlexModelBase<CounterPlayer> implements CounterPlayer, C07WH {
    public final boolean creator;
    public final String openId;
    public final String points;
    public final long roomId;

    public CounterPlayerFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(CounterPlayer.class));
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterPlayer
    public boolean getCreator() {
        FlexDataNode dataNode = getDataNode();
        CounterPlayer.Companion.getClass();
        return ((Boolean) dataNode.get(C21087217Xf.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterPlayer
    public String getOpenId() {
        FlexDataNode dataNode = getDataNode();
        CounterPlayer.Companion.getClass();
        return (String) dataNode.get(C21087217Xf.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterPlayer
    public String getPoints() {
        FlexDataNode dataNode = getDataNode();
        CounterPlayer.Companion.getClass();
        return (String) dataNode.get(C21087217Xf.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.CounterPlayer
    public long getRoomId() {
        FlexDataNode dataNode = getDataNode();
        CounterPlayer.Companion.getClass();
        return ((Long) dataNode.get(C21087217Xf.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CounterPlayerFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        CounterPlayer.Companion.getClass();
        dataNode.initWith(reader, C21087217Xf.LJFF);
    }
}
