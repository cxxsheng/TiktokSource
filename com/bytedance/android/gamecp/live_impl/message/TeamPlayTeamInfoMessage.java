package com.bytedance.android.gamecp.live_impl.message;

import X.C09ZH;
import X.C09ZI;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage;
import com.bytedance.kmp.gamecp.base.message.model.ITeamPlayMember;
import com.bytedance.kmp.gamecp.base.message.model.ITeamPlayPopup;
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

@ProtoMessage("webcast.im.TeamPlayTeamInfoMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class TeamPlayTeamInfoMessage extends C09ZH implements FlexModel.Delegated<ITeamPlayInfoMessage>, ITeamPlayInfoMessage {
    public static final C09ZI Companion = new Object() { // from class: X.09ZI
    };
    public static final InterfaceC21248117ym<TeamPlayTeamInfoMessage> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_members;
    public static final InterfaceC21252217zR meta_play_id;
    public static final InterfaceC21252217zR meta_popup;
    public static final InterfaceC21252217zR meta_promote_game_id;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_team_join_mode;
    public static final InterfaceC21252217zR meta_team_members_num;
    public static final InterfaceC21252217zR meta_team_size;
    public static final InterfaceC21252217zR meta_toast;

    @SerializedName("anchor_id")
    public long _anchorId;

    @SerializedName("members")
    public List<? extends ITeamPlayMember> _memberList;

    @SerializedName("play_id")
    public String _playId;

    @SerializedName("popup")
    public ITeamPlayPopup _popup;

    @SerializedName("promote_game_id")
    public String _promoteGameId;

    @SerializedName("room_id")
    public long _roomIdLong;

    @SerializedName("status")
    public int _status;

    @SerializedName("team_join_mode")
    public int _teamJoinMode;

    @SerializedName("team_members_num")
    public int _teamMemberNum;

    @SerializedName("team_size")
    public int _teamSize;

    @SerializedName("toast")
    public String _toast;
    public final transient FlexModelDelegate<ITeamPlayInfoMessage> delegate;

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public long getAnchorId() {
        return this._anchorId;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getIntType() {
        return 6014;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public List<ITeamPlayMember> getMemberList() {
        return this._memberList;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public String getPlayId() {
        return this._playId;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public ITeamPlayPopup getPopup() {
        return this._popup;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public String getPromoteGameId() {
        return this._promoteGameId;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public long getRoomIdLong() {
        return this._roomIdLong;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public int getStatus() {
        return this._status;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public int getTeamJoinMode() {
        return this._teamJoinMode;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public int getTeamMemberNum() {
        return this._teamMemberNum;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public int getTeamSize() {
        return this._teamSize;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public String getToast() {
        return this._toast;
    }

    public final long get_anchorId() {
        return this._anchorId;
    }

    public final List<ITeamPlayMember> get_memberList() {
        return this._memberList;
    }

    public final String get_playId() {
        return this._playId;
    }

    public final ITeamPlayPopup get_popup() {
        return this._popup;
    }

    public final String get_promoteGameId() {
        return this._promoteGameId;
    }

    public final long get_roomIdLong() {
        return this._roomIdLong;
    }

    public final int get_status() {
        return this._status;
    }

    public final int get_teamJoinMode() {
        return this._teamJoinMode;
    }

    public final int get_teamMemberNum() {
        return this._teamMemberNum;
    }

    public final int get_teamSize() {
        return this._teamSize;
    }

    public final String get_toast() {
        return this._toast;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setAnchorId(long j) {
        this._anchorId = j;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setPlayId(String str) {
        this._playId = str;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setPopup(ITeamPlayPopup iTeamPlayPopup) {
        this._popup = iTeamPlayPopup;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setPromoteGameId(String str) {
        this._promoteGameId = str;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setRoomIdLong(long j) {
        this._roomIdLong = j;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setStatus(int i) {
        this._status = i;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setTeamJoinMode(int i) {
        this._teamJoinMode = i;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setTeamMemberNum(int i) {
        this._teamMemberNum = i;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setTeamSize(int i) {
        this._teamSize = i;
    }

    @Override // com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage
    public void setToast(String str) {
        this._toast = str;
    }

    public final void set_anchorId(long j) {
        this._anchorId = j;
    }

    public final void set_memberList(List<? extends ITeamPlayMember> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._memberList = value;
    }

    public final void set_playId(String str) {
        this._playId = str;
    }

    public final void set_popup(ITeamPlayPopup iTeamPlayPopup) {
        this._popup = iTeamPlayPopup;
    }

    public final void set_promoteGameId(String str) {
        this._promoteGameId = str;
    }

    public final void set_roomIdLong(long j) {
        this._roomIdLong = j;
    }

    public final void set_status(int i) {
        this._status = i;
    }

    public final void set_teamJoinMode(int i) {
        this._teamJoinMode = i;
    }

    public final void set_teamMemberNum(int i) {
        this._teamMemberNum = i;
    }

    public final void set_teamSize(int i) {
        this._teamSize = i;
    }

    public final void set_toast(String str) {
        this._toast = str;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ITeamPlayInfoMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.EXTERNAL_GAME_PROMOTE;
    }

    public TeamPlayTeamInfoMessage() {
        this.delegate = new FlexModelDelegate<>(ITeamPlayInfoMessage.class, this);
        this._memberList = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09ZI] */
    static {
        C21247917yk c21247917yk = new C21247917yk("members", 2, new C1607280rop(new C21247617yh("webcast.im.TeamPlayMember")), AFLambdaS301S0000000_5.get$arr$(155));
        meta_members = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("team_size", 3, c260330A2a, null);
        meta_team_size = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("play_id", 4, c260390A2g, null);
        meta_play_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("status", 5, c260330A2a, null);
        meta_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("toast", 6, c260390A2g, null);
        meta_toast = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("team_members_num", 7, c260330A2a, null);
        meta_team_members_num = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("popup", 8, new C21247617yh("webcast.im.TeamPlayPopup"), AFLambdaS301S0000000_5.get$arr$(156));
        meta_popup = c21247917yk7;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("anchor_id", 9, c0a2z, null);
        meta_anchor_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("room_id", 10, c0a2z, null);
        meta_room_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("promote_game_id", 11, c260390A2g, null);
        meta_promote_game_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("team_join_mode", 12, c260330A2a, null);
        meta_team_join_mode = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(154));
        meta_common = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk5, c21247917yk3, c21247917yk7, c21247917yk8, c21247917yk12, c21247917yk2, c21247917yk10, c21247917yk6, c21247917yk, c21247917yk11, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamPlayTeamInfoMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TeamPlayTeamInfoMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247817yj(TeamPlayTeamInfoMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITeamPlayInfoMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITeamPlayInfoMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamPlayTeamInfoMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.delegate = new FlexModelDelegate<>(ITeamPlayInfoMessage.class, this);
        this._memberList = new ArrayList();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
