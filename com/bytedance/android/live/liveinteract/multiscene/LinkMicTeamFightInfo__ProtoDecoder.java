package com.bytedance.android.live.liveinteract.multiscene;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266090AOe;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicTeamFightInfo__ProtoDecoder implements IProtoDecoder<LinkMicTeamFightInfo> {
    public static final C266090AOe Companion;
    public static final InterfaceC21248117ym<LinkMicTeamFightInfo> META;
    public static final InterfaceC21252217zR meta_TeamBattleTeamType;
    public static final InterfaceC21252217zR meta_current_time_ms;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_initiator_anchor_id;
    public static final InterfaceC21252217zR meta_initiator_anchor_open_id;
    public static final InterfaceC21252217zR meta_initiator_user_id;
    public static final InterfaceC21252217zR meta_initiator_user_open_id;
    public static final InterfaceC21252217zR meta_pk_bar_style;
    public static final InterfaceC21252217zR meta_punish_duration;
    public static final InterfaceC21252217zR meta_punish_start_time;
    public static final InterfaceC21252217zR meta_room_battle_content;
    public static final InterfaceC21252217zR meta_score_type;
    public static final InterfaceC21252217zR meta_show_duration;
    public static final InterfaceC21252217zR meta_show_start_time;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_team_infos;
    public static final InterfaceC21252217zR meta_teamfight_id;
    public static final InterfaceC21252217zR meta_teamfight_id_str;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_win_team_id;
    public static final InterfaceC21252217zR meta_win_team_id_str;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266090AOe c266090AOe = new C266090AOe();
        Companion = c266090AOe;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("initiator_user_id", 14, c0a2z, null);
        meta_initiator_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("initiator_anchor_id", 17, c0a2z, null);
        meta_initiator_anchor_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("initiator_user_open_id", 5000, c260390A2g, null);
        meta_initiator_user_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("initiator_anchor_open_id", 5001, c260390A2g, null);
        meta_initiator_anchor_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("teamfight_id", 1, c0a2z, null);
        meta_teamfight_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("teamfight_id_str", 2, c260390A2g, null);
        meta_teamfight_id_str = c21247917yk6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("type", 3, c260330A2a, null);
        meta_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("status", 4, c260330A2a, null);
        meta_status = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("start_time", 5, c0a2z, null);
        meta_start_time = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("duration", 6, c0a2z, null);
        meta_duration = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("punish_start_time", 7, c0a2z, null);
        meta_punish_start_time = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("punish_duration", 8, c0a2z, null);
        meta_punish_duration = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("team_infos", 9, new C1607280rop(new C21247617yh("webcast.data.LinkmicTeamfightTeamInfo")), AFLambdaS301S0000000_5.get$arr$(606));
        meta_team_infos = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("win_team_id", 10, c0a2z, null);
        meta_win_team_id = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("win_team_id_str", 18, c260390A2g, null);
        meta_win_team_id_str = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("current_time_ms", 11, c0a2z, null);
        meta_current_time_ms = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("pk_bar_style", 12, c260330A2a, null);
        meta_pk_bar_style = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("show_start_time", 13, c0a2z, null);
        meta_show_start_time = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("score_type", 15, c260330A2a, null);
        meta_score_type = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("show_duration", 16, c0a2z, null);
        meta_show_duration = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("dress_id", 19, c260390A2g, null);
        meta_dress_id = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("TeamBattleTeamType", 20, c260330A2a, null);
        meta_TeamBattleTeamType = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("room_battle_content", 100, new C21247617yh("webcast.data.TeamfightRoomBattleContent"), AFLambdaS301S0000000_5.get$arr$(605));
        meta_room_battle_content = c21247917yk23;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk17, c21247917yk18, c21247917yk22, c21247917yk14, c21247917yk6, c21247917yk16, c21247917yk2, c21247917yk11, c21247917yk23, c21247917yk20, c21247917yk7, c21247917yk5, c21247917yk15, c21247917yk19, c21247917yk10, c21247917yk9, c21247917yk3, c21247917yk13, c21247917yk21, c21247917yk, c21247917yk8, c21247917yk12};
        LinkMicTeamFightInfo__ProtoDecoder$Companion$META$1 linkMicTeamFightInfo__ProtoDecoder$Companion$META$1 = new LinkMicTeamFightInfo__ProtoDecoder$Companion$META$1(c266090AOe);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicTeamfightInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 23);
        META = new C21247817yj(LinkMicTeamFightInfo.class, c21247617yh, arrayList, arrayList2, linkMicTeamFightInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicTeamFightInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266090AOe.LIZ(flexDataNode);
    }
}
