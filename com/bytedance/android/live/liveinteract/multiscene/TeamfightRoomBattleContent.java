package com.bytedance.android.live.liveinteract.multiscene;

import X.C07WH;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2480409h1;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.TeamfightRoomBattleContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class TeamfightRoomBattleContent extends FlexModelBase<ITeamfightRoomBattleContent> implements ITeamfightRoomBattleContent, InterfaceC2508409lX, C07WH {
    public static final C2480409h1 Companion = new C2480409h1();
    public static final InterfaceC21248117ym<TeamfightRoomBattleContent> META;
    public static final InterfaceC21252217zR meta_anchor_relation_type;
    public static final InterfaceC21252217zR meta_begin_type;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_if_peak_hour;
    public static final InterfaceC21252217zR meta_if_theme_default;
    public static final InterfaceC21252217zR meta_invite_source;
    public static final InterfaceC21252217zR meta_room_battle_mode;
    public static final InterfaceC21252217zR meta_room_info_map;
    public static final InterfaceC21252217zR meta_theme_chooser_room_id;

    @SerializedName("anchor_relation_type")
    public String anchorRelationType;

    @SerializedName("begin_type")
    public String beginType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("if_peak_hour")
    public long ifPeakHour;

    @SerializedName("if_theme_default")
    public String ifThemeDefault;

    @SerializedName("invite_source")
    public int inviteSource;

    @SerializedName("room_battle_mode")
    public IRoomBattleMode roomBattleMode;
    public NullableCachedModelProperty<IRoomBattleMode> roomBattleModeDelegate;

    @SerializedName("room_info_map")
    public Map<Long, RoomBattleRoomInfo> roomInfoMap;

    @SerializedName("theme_chooser_room_id")
    public long themeChooserRoomId;

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent
    public String getAnchorRelationType() {
        return (String) getDataNode().get(meta_anchor_relation_type, "");
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent
    public String getBeginType() {
        return (String) getDataNode().get(meta_begin_type, "");
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent
    public String getExtra() {
        return (String) getDataNode().get(meta_extra, "");
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent
    public long getIfPeakHour() {
        return ((Long) getDataNode().get(meta_if_peak_hour, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent
    public String getIfThemeDefault() {
        return (String) getDataNode().get(meta_if_theme_default, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent
    public int getInviteSource() {
        return ((Integer) getDataNode().get(meta_invite_source, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent
    public IRoomBattleMode getRoomBattleMode() {
        return this.roomBattleModeDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent
    public Map<Long, RoomBattleRoomInfo> getRoomInfoMap() {
        return (Map) getDataNode().get(meta_room_info_map, new LinkedHashMap());
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent
    public long getThemeChooserRoomId() {
        return ((Long) getDataNode().get(meta_theme_chooser_room_id, 0L)).longValue();
    }

    public void setAnchorRelationType(String str) {
        getDataNode().set(meta_anchor_relation_type, str);
    }

    public void setBeginType(String str) {
        getDataNode().set(meta_begin_type, str);
    }

    public void setExtra(String str) {
        getDataNode().set(meta_extra, str);
    }

    public void setIfPeakHour(long j) {
        getDataNode().set(meta_if_peak_hour, Long.valueOf(j));
    }

    public void setIfThemeDefault(String str) {
        getDataNode().set(meta_if_theme_default, str);
    }

    public void setInviteSource(int i) {
        getDataNode().set(meta_invite_source, Integer.valueOf(i));
    }

    public void setRoomBattleMode(IRoomBattleMode iRoomBattleMode) {
        this.roomBattleModeDelegate.setValue(iRoomBattleMode);
    }

    public void setRoomInfoMap(Map<Long, RoomBattleRoomInfo> map) {
        getDataNode().set(meta_room_info_map, map);
    }

    public void setThemeChooserRoomId(long j) {
        getDataNode().set(meta_theme_chooser_room_id, Long.valueOf(j));
    }

    public TeamfightRoomBattleContent() {
        super(ITeamfightRoomBattleContent.class);
        this.roomBattleModeDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_mode, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamfightRoomBattleContent(roomInfoMap=");
        sb.append(getRoomInfoMap());
        sb.append(", inviteSource=");
        sb.append(getInviteSource());
        sb.append(", extra=");
        sb.append(getExtra());
        sb.append(", roomBattleMode=");
        sb.append(getRoomBattleMode());
        sb.append(", ifThemeDefault=");
        sb.append(getIfThemeDefault());
        sb.append(", themeChooserRoomId=");
        sb.append(getThemeChooserRoomId());
        sb.append(", ifPeakHour=");
        sb.append(getIfPeakHour());
        sb.append(", anchorRelationType=");
        sb.append(getAnchorRelationType());
        sb.append(", beginType=");
        sb.append(getBeginType());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_info_map", 1, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomBattleRoomInfo")), AFLambdaS301S0000000_5.get$arr$(611));
        meta_room_info_map = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("invite_source", 2, C260330A2a.LIZJ, null);
        meta_invite_source = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 3, c260390A2g, null);
        meta_extra = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("room_battle_mode", 4, new C21247617yh("webcast.data.RoomBattleMode"), AFLambdaS301S0000000_5.get$arr$(610));
        meta_room_battle_mode = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("if_theme_default", 5, c260390A2g, null);
        meta_if_theme_default = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("theme_chooser_room_id", 6, c0a2z, null);
        meta_theme_chooser_room_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("if_peak_hour", 7, c0a2z, null);
        meta_if_peak_hour = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("anchor_relation_type", 8, c260390A2g, null);
        meta_anchor_relation_type = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("begin_type", 9, c260390A2g, null);
        meta_begin_type = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk9, c21247917yk, c21247917yk4, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamfightRoomBattleContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamfightRoomBattleContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(TeamfightRoomBattleContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamfightRoomBattleContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.roomBattleModeDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_mode, null);
        getDataNode().initWith(reader, META);
    }
}
