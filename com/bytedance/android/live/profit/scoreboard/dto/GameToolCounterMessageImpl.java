package com.bytedance.android.live.profit.scoreboard.dto;

import X.AbstractC2434109Yy;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2404809Nr;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GameToolCounterMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GameToolCounterMessageImpl extends AbstractC2434109Yy implements FlexModel.Delegated<IGameToolCounterMessage>, IGameToolCounterMessage {
    public static final C2404809Nr Companion = new C2404809Nr();
    public static final InterfaceC21248117ym<GameToolCounterMessageImpl> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_expect_finish_time;
    public static final InterfaceC21252217zR meta_mini_app_id;
    public static final InterfaceC21252217zR meta_players;
    public static final InterfaceC21252217zR meta_round_id;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_update_time;

    @SerializedName("expect_finish_time")
    public long _expectFinishTime;

    @SerializedName("mini_app_id")
    public String _miniAppId;

    @SerializedName("players")
    public List<? extends GameToolCounterPlayer> _players;

    @SerializedName("round_id")
    public long _roundId;

    @SerializedName("start_time")
    public long _startTime;

    @SerializedName("update_time")
    public long _updateTime;
    public final transient FlexModelDelegate<IGameToolCounterMessage> delegate;

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolCounterMessage
    public long getExpectFinishTime() {
        return this._expectFinishTime;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolCounterMessage
    public String getMiniAppId() {
        return this._miniAppId;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolCounterMessage
    public List<GameToolCounterPlayer> getPlayers() {
        return this._players;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolCounterMessage
    public long getRoundId() {
        return this._roundId;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolCounterMessage
    public long getStartTime() {
        return this._startTime;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolCounterMessage
    public long getUpdateTime() {
        return this._updateTime;
    }

    public final long get_expectFinishTime() {
        return this._expectFinishTime;
    }

    public final String get_miniAppId() {
        return this._miniAppId;
    }

    public final List<GameToolCounterPlayer> get_players() {
        return this._players;
    }

    public final long get_roundId() {
        return this._roundId;
    }

    public final long get_startTime() {
        return this._startTime;
    }

    public final long get_updateTime() {
        return this._updateTime;
    }

    public final void set_expectFinishTime(long j) {
        this._expectFinishTime = j;
    }

    public final void set_miniAppId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._miniAppId = value;
    }

    public final void set_players(List<? extends GameToolCounterPlayer> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._players = value;
    }

    public final void set_roundId(long j) {
        this._roundId = j;
    }

    public final void set_startTime(long j) {
        this._startTime = j;
    }

    public final void set_updateTime(long j) {
        this._updateTime = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGameToolCounterMessage> getDelegate() {
        return this.delegate;
    }

    public GameToolCounterMessageImpl() {
        this.type = MessageType.GAME_TOOL_COUNTER_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGameToolCounterMessage.class, this);
        this._miniAppId = "";
        this._players = new ArrayList();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("mini_app_id", 2, C260390A2g.LIZJ, null);
        meta_mini_app_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("round_id", 3, c0a2z, null);
        meta_round_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("update_time", 5, c0a2z, null);
        meta_update_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start_time", 6, c0a2z, null);
        meta_start_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("expect_finish_time", 7, c0a2z, null);
        meta_expect_finish_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("players", 8, new C1607280rop(new C21247617yh("webcast.im.GameToolCounterPlayer")), AFLambdaS301S0000000_5.get$arr$(671));
        meta_players = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(670));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameToolCounterMessageImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameToolCounterMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(GameToolCounterMessageImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGameToolCounterMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGameToolCounterMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameToolCounterMessageImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.GAME_TOOL_COUNTER_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGameToolCounterMessage.class, this);
        this._miniAppId = "";
        this._players = new ArrayList();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
