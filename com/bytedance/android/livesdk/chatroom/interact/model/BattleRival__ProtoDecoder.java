package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C266390APi;
import X.C266400APj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleRival__ProtoDecoder implements IProtoDecoder<C266400APj> {
    public static final C266390APi Companion;
    public static final InterfaceC21248117ym<C266400APj> META;
    public static final InterfaceC21252217zR meta_activity_medal;
    public static final InterfaceC21252217zR meta_extra_info;
    public static final InterfaceC21252217zR meta_from_server_invite_type;
    public static final InterfaceC21252217zR meta_invite_button;
    public static final InterfaceC21252217zR meta_is_highlight;
    public static final InterfaceC21252217zR meta_recommend_reason;
    public static final InterfaceC21252217zR meta_room;
    public static final InterfaceC21252217zR meta_room_tags;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_user_tags;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C266390APi c266390APi = new C266390APi();
        Companion = c266390APi;
        C21247917yk c21247917yk = new C21247917yk("extra_info", 2, new C21247617yh("webcast.data.RivalExtraInfo"), AFLambdaS301S0000000_5.get$arr$(724));
        meta_extra_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_tags", 5, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(729));
        meta_user_tags = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_highlight", 7, C260360A2d.LIZJ, null);
        meta_is_highlight = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tags", 3, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(728));
        meta_tags = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("room_tags", 4, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(727));
        meta_room_tags = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("activity_medal", 8, new C21247617yh("webcast.data.BattleStarActivityGradeMedal"), AFLambdaS301S0000000_5.get$arr$(723));
        meta_activity_medal = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("from_server_invite_type", 13, C260330A2a.LIZJ, null);
        meta_from_server_invite_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("invite_button", 9, new C21247617yh("webcast.data.BattleRival.InviteButton"), AFLambdaS301S0000000_5.get$arr$(725));
        meta_invite_button = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("recommend_reason", 6, C260390A2g.LIZJ, null);
        meta_recommend_reason = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("room", 1, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(726));
        meta_room = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk, c21247917yk6, c21247917yk7, c21247917yk5, c21247917yk9, c21247917yk10, c21247917yk4, c21247917yk8};
        BattleRival__ProtoDecoder$Companion$META$1 battleRival__ProtoDecoder$Companion$META$1 = new BattleRival__ProtoDecoder$Companion$META$1(c266390APi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleRival");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C266400APj.class, c21247617yh, arrayList, battleRival__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266400APj decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266390APi.LIZ(flexDataNode);
    }
}
