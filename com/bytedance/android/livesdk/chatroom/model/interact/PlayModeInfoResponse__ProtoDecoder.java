package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2592209z3;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PlayModeInfoResponse__ProtoDecoder implements IProtoDecoder<PlayModeInfoResponse> {
    public static final C2592209z3 Companion;
    public static final InterfaceC21248117ym<PlayModeInfoResponse> META;
    public static final InterfaceC21252217zR meta_chorus_info;
    public static final InterfaceC21252217zR meta_guest_battle_info;
    public static final InterfaceC21252217zR meta_linkmic_game_info;
    public static final InterfaceC21252217zR meta_linkmic_play_mode_info;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_info;
    public static final InterfaceC21252217zR meta_screen_cast_info;
    public static final InterfaceC21252217zR meta_self_discipline_info;
    public static final InterfaceC21252217zR meta_teamfight_info;
    public static final InterfaceC21252217zR meta_themed_competition_info;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C2592209z3 c2592209z3 = new C2592209z3();
        Companion = c2592209z3;
        C21247917yk c21247917yk = new C21247917yk("self_discipline_info", 5, new C21247617yh("webcast.data.SelfDisciplineInfo"), AFLambdaS301S0000000_5.get$arr$(958));
        meta_self_discipline_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast", 6, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("teamfight_info", 2, new C21247617yh("webcast.data.LinkmicTeamfightInfo"), AFLambdaS301S0000000_5.get$arr$(959));
        meta_teamfight_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("normal_paid_linkmic_info", 3, new C21247617yh("webcast.data.NormalPaidLinkmicInfo"), AFLambdaS301S0000000_5.get$arr$(956));
        meta_normal_paid_linkmic_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("guest_battle_info", 1, new C21247617yh("webcast.data.GuestBattleInfo"), AFLambdaS301S0000000_5.get$arr$(953));
        meta_guest_battle_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("screen_cast_info", 7, new C21247617yh("webcast.data.InteractiveScreenCastInfo"), AFLambdaS301S0000000_5.get$arr$(957));
        meta_screen_cast_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("chorus_info", 8, new C21247617yh("webcast.data.ChorusInfo"), AFLambdaS301S0000000_5.get$arr$(952));
        meta_chorus_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("linkmic_game_info", 12, new C21247617yh("webcast.data.LinkmicGameInfo"), AFLambdaS301S0000000_5.get$arr$(954));
        meta_linkmic_game_info = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("themed_competition_info", 9, new C21247617yh("webcast.data.ThemedCompetitionInfo"), AFLambdaS301S0000000_5.get$arr$(960));
        meta_themed_competition_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("linkmic_play_mode_info", 13, new C21247617yh("webcast.data.LinkmicPlayModeInfo"), AFLambdaS301S0000000_5.get$arr$(955));
        meta_linkmic_play_mode_info = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk8, c21247917yk9, c21247917yk, c21247917yk10, c21247917yk5, c21247917yk7, c21247917yk3, c21247917yk6};
        PlayModeInfoResponse__ProtoDecoder$Companion$META$1 playModeInfoResponse__ProtoDecoder$Companion$META$1 = new PlayModeInfoResponse__ProtoDecoder$Companion$META$1(c2592209z3);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetPlayModeInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(PlayModeInfoResponse.class, c21247617yh, arrayList, arrayList2, playModeInfoResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PlayModeInfoResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2592209z3.LIZ(flexDataNode);
    }
}
