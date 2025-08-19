package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C265560AMd;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GuestBattleInfo__ProtoDecoder implements IProtoDecoder<GuestBattleInfo> {
    public static final C265560AMd Companion;
    public static final InterfaceC21248117ym<GuestBattleInfo> META;
    public static final InterfaceC21252217zR meta_battle_id;
    public static final InterfaceC21252217zR meta_battle_id_str;
    public static final InterfaceC21252217zR meta_battle_stage;
    public static final InterfaceC21252217zR meta_battle_type;
    public static final InterfaceC21252217zR meta_current_time;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_finish_time;
    public static final InterfaceC21252217zR meta_loser_num;
    public static final InterfaceC21252217zR meta_results;
    public static final InterfaceC21252217zR meta_score_type;
    public static final InterfaceC21252217zR meta_show_duration;
    public static final InterfaceC21252217zR meta_sprint_duration;
    public static final InterfaceC21252217zR meta_start_operator_user_open_id;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_threshold;
    public static final InterfaceC21252217zR meta_ui_info;
    public static final InterfaceC21252217zR meta_ui_type;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265560AMd c265560AMd = new C265560AMd();
        Companion = c265560AMd;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_operator_user_open_id", 5000, c260390A2g, null);
        meta_start_operator_user_open_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("battle_id", 1, c0a2z, null);
        meta_battle_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("battle_id_str", 8, c260390A2g, null);
        meta_battle_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("battle_type", 2, c0a2z, null);
        meta_battle_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("status", 3, c0a2z, null);
        meta_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("results", 4, new C1607280rop(new C21247617yh("webcast.data.BattleResult")), AFLambdaS301S0000000_5.get$arr$(908));
        meta_results = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("current_time", 5, c0a2z, null);
        meta_current_time = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("finish_time", 6, c0a2z, null);
        meta_finish_time = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("show_duration", 7, c0a2z, null);
        meta_show_duration = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("loser_num", 9, c0a2z, null);
        meta_loser_num = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("score_type", 11, c0a2z, null);
        meta_score_type = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("ui_info", 12, new C21247617yh("webcast.data.GuestBattleUIInfo"), AFLambdaS301S0000000_5.get$arr$(909));
        meta_ui_info = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("dress_id", 10, c260390A2g, null);
        meta_dress_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("threshold", 13, c0a2z, null);
        meta_threshold = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("sprint_duration", 14, c0a2z, null);
        meta_sprint_duration = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("battle_stage", 15, C260330A2a.LIZJ, null);
        meta_battle_stage = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("ui_type", 16, c0a2z, null);
        meta_ui_type = c21247917yk17;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk14, c21247917yk9, c21247917yk12, c21247917yk8, c21247917yk11, c21247917yk17, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk16, c21247917yk13, c21247917yk6, c21247917yk15, c21247917yk7, c21247917yk10, c21247917yk5};
        GuestBattleInfo__ProtoDecoder$Companion$META$1 guestBattleInfo__ProtoDecoder$Companion$META$1 = new GuestBattleInfo__ProtoDecoder$Companion$META$1(c265560AMd);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GuestBattleInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 17);
        META = new C21247817yj(GuestBattleInfo.class, c21247617yh, arrayList, arrayList2, guestBattleInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265560AMd.LIZ(flexDataNode);
    }
}
