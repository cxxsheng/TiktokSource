package com.bytedance.android.live.profit.scoreboard.dto;

import X.AbstractC2434109Yy;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2404909Ns;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.IGameEntranceInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GameToolRoundMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GameToolRoundMessageImpl extends AbstractC2434109Yy implements FlexModel.Delegated<IGameToolRoundMessage>, IGameToolRoundMessage {
    public static final C2404909Ns Companion = new C2404909Ns();
    public static final InterfaceC21248117ym<GameToolRoundMessageImpl> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_creator_id;
    public static final InterfaceC21252217zR meta_entrance;
    public static final InterfaceC21252217zR meta_expect_finish_time;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_mini_app_id;
    public static final InterfaceC21252217zR meta_notice_subtitle;
    public static final InterfaceC21252217zR meta_notice_title;
    public static final InterfaceC21252217zR meta_players;
    public static final InterfaceC21252217zR meta_round_id;
    public static final InterfaceC21252217zR meta_should_show_auth;
    public static final InterfaceC21252217zR meta_start_time;

    @SerializedName("creator_id")
    public String _creatorId;

    @SerializedName("entrance")
    public IGameEntranceInfo _entrance;

    @SerializedName("expect_finish_time")
    public long _expectFinishTime;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String _extra;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int _messageType;

    @SerializedName("mini_app_id")
    public String _miniAppId;

    @SerializedName("notice_subtitle")
    public String _noticeSubtitle;

    @SerializedName("notice_title")
    public String _noticeTitle;

    @SerializedName("players")
    public List<? extends GameToolRoundPlayer> _players;

    @SerializedName("round_id")
    public long _roundId;

    @SerializedName("should_show_auth")
    public boolean _shouldShowAuth;

    @SerializedName("start_time")
    public long _startTime;
    public final transient FlexModelDelegate<IGameToolRoundMessage> delegate;

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public String getCreatorId() {
        return this._creatorId;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public IGameEntranceInfo getEntrance() {
        return this._entrance;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public long getExpectFinishTime() {
        return this._expectFinishTime;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public String getExtra() {
        return this._extra;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public int getMessageType() {
        return this._messageType;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public String getMiniAppId() {
        return this._miniAppId;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public String getNoticeSubtitle() {
        return this._noticeSubtitle;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public String getNoticeTitle() {
        return this._noticeTitle;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public List<GameToolRoundPlayer> getPlayers() {
        return this._players;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public long getRoundId() {
        return this._roundId;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public boolean getShouldShowAuth() {
        return this._shouldShowAuth;
    }

    @Override // com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage
    public long getStartTime() {
        return this._startTime;
    }

    public final String get_creatorId() {
        return this._creatorId;
    }

    public final IGameEntranceInfo get_entrance() {
        return this._entrance;
    }

    public final long get_expectFinishTime() {
        return this._expectFinishTime;
    }

    public final String get_extra() {
        return this._extra;
    }

    public final int get_messageType() {
        return this._messageType;
    }

    public final String get_miniAppId() {
        return this._miniAppId;
    }

    public final String get_noticeSubtitle() {
        return this._noticeSubtitle;
    }

    public final String get_noticeTitle() {
        return this._noticeTitle;
    }

    public final List<GameToolRoundPlayer> get_players() {
        return this._players;
    }

    public final long get_roundId() {
        return this._roundId;
    }

    public final boolean get_shouldShowAuth() {
        return this._shouldShowAuth;
    }

    public final long get_startTime() {
        return this._startTime;
    }

    public final void set_creatorId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._creatorId = value;
    }

    public final void set_entrance(IGameEntranceInfo iGameEntranceInfo) {
        this._entrance = iGameEntranceInfo;
    }

    public final void set_expectFinishTime(long j) {
        this._expectFinishTime = j;
    }

    public final void set_extra(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._extra = value;
    }

    public final void set_messageType(int i) {
        this._messageType = i;
    }

    public final void set_miniAppId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._miniAppId = value;
    }

    public final void set_noticeSubtitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._noticeSubtitle = value;
    }

    public final void set_noticeTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._noticeTitle = value;
    }

    public final void set_players(List<? extends GameToolRoundPlayer> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._players = value;
    }

    public final void set_roundId(long j) {
        this._roundId = j;
    }

    public final void set_shouldShowAuth(boolean z) {
        this._shouldShowAuth = z;
    }

    public final void set_startTime(long j) {
        this._startTime = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGameToolRoundMessage> getDelegate() {
        return this.delegate;
    }

    public GameToolRoundMessageImpl() {
        this.type = MessageType.GAME_TOOL_ROUND_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGameToolRoundMessage.class, this);
        this._miniAppId = "";
        this._creatorId = "";
        this._noticeTitle = "";
        this._noticeSubtitle = "";
        this._extra = "";
        this._players = new ArrayList();
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("mini_app_id", 2, c260390A2g, null);
        meta_mini_app_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("round_id", 3, c0a2z, null);
        meta_round_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 4, C260330A2a.LIZJ, null);
        meta_message_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("entrance", 5, new C21247617yh("webcast.im.GameEntranceInfo"), AFLambdaS301S0000000_5.get$arr$(673));
        meta_entrance = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("should_show_auth", 6, C260360A2d.LIZJ, null);
        meta_should_show_auth = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("creator_id", 7, c260390A2g, null);
        meta_creator_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("notice_title", 8, c260390A2g, null);
        meta_notice_title = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("notice_subtitle", 9, c260390A2g, null);
        meta_notice_subtitle = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk(MiPushMessage.KEY_EXTRA, 10, c260390A2g, null);
        meta_extra = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("start_time", 11, c0a2z, null);
        meta_start_time = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("expect_finish_time", 12, c0a2z, null);
        meta_expect_finish_time = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("players", 13, new C1607280rop(new C21247617yh("webcast.im.GameToolRoundPlayer")), AFLambdaS301S0000000_5.get$arr$(674));
        meta_players = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(672));
        meta_common = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk11, c21247917yk12, c21247917yk3, c21247917yk2, c21247917yk10, c21247917yk8, c21247917yk13, c21247917yk, c21247917yk9, c21247917yk6, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameToolRoundMessageImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameToolRoundMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(GameToolRoundMessageImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGameToolRoundMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGameToolRoundMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameToolRoundMessageImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.GAME_TOOL_ROUND_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IGameToolRoundMessage.class, this);
        this._miniAppId = "";
        this._creatorId = "";
        this._noticeTitle = "";
        this._noticeSubtitle = "";
        this._extra = "";
        this._players = new ArrayList();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
