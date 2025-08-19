package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0AMK;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GuestBattleInfo_BattleResult__ProtoDecoder implements IProtoDecoder<GuestBattleInfo.BattleResult> {
    public static final C0AMK Companion;
    public static final InterfaceC21248117ym<GuestBattleInfo.BattleResult> META;
    public static final InterfaceC21252217zR meta_bonus_info;
    public static final InterfaceC21252217zR meta_contributors;
    public static final InterfaceC21252217zR meta_crown_info;
    public static final InterfaceC21252217zR meta_force_play;
    public static final InterfaceC21252217zR meta_guest_id;
    public static final InterfaceC21252217zR meta_guest_id_str;
    public static final InterfaceC21252217zR meta_guest_open_id;
    public static final InterfaceC21252217zR meta_guest_open_id_str;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_quick_interact;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_role;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_score_fuzzy;
    public static final InterfaceC21252217zR meta_score_num;
    public static final InterfaceC21252217zR meta_title_sponsor;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMK c0amk = new C0AMK();
        Companion = c0amk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("guest_id", 1, c0a2z, null);
        meta_guest_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("guest_open_id", 5000, c260390A2g, null);
        meta_guest_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("guest_id_str", 11, c260390A2g, null);
        meta_guest_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("guest_open_id_str", 5001, c260390A2g, null);
        meta_guest_open_id_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("score", 2, c260390A2g, null);
        meta_score = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("score_fuzzy", 4, c260390A2g, null);
        meta_score_fuzzy = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("contributors", 5, new C21247617yh("webcast.data.GuestBattleContributors"), AFLambdaS301S0000000_5.get$arr$(897));
        meta_contributors = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("rank", 3, c0a2z, null);
        meta_rank = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("quick_interact", 6, new C21247617yh("webcast.data.LinkmicQuickInteract"), AFLambdaS301S0000000_5.get$arr$(899));
        meta_quick_interact = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("crown_info", 7, new C21247617yh("webcast.data.GuestBattleUserGradeInfo"), AFLambdaS301S0000000_5.get$arr$(898));
        meta_crown_info = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("nickname", 8, c260390A2g, null);
        meta_nickname = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("score_num", 9, c0a2z, null);
        meta_score_num = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("role", 10, C260330A2a.LIZJ, null);
        meta_role = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("force_play", 12, C260360A2d.LIZJ, null);
        meta_force_play = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("user", 13, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(901));
        meta_user = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("title_sponsor", 15, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(900));
        meta_title_sponsor = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("bonus_info", 17, new C21247617yh("webcast.data.BattleBonusInfo"), AFLambdaS301S0000000_5.get$arr$(896));
        meta_bonus_info = c21247917yk17;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk13, c21247917yk17, c21247917yk9, c21247917yk6, c21247917yk4, c21247917yk2, c21247917yk14, c21247917yk16, c21247917yk5, c21247917yk12, c21247917yk, c21247917yk11, c21247917yk8, c21247917yk7, c21247917yk15, c21247917yk3, c21247917yk10};
        GuestBattleInfo_BattleResult__ProtoDecoder$Companion$META$1 guestBattleInfo_BattleResult__ProtoDecoder$Companion$META$1 = new GuestBattleInfo_BattleResult__ProtoDecoder$Companion$META$1(c0amk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleResult");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 17);
        META = new C21247817yj(GuestBattleInfo.BattleResult.class, c21247617yh, arrayList, arrayList2, guestBattleInfo_BattleResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleInfo.BattleResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMK.LIZ(flexDataNode);
    }
}
