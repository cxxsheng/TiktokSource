package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266450APo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RivalsSearchAnchorInfo__ProtoDecoder implements IProtoDecoder<RivalsSearchAnchorInfo> {
    public static final C266450APo Companion;
    public static final InterfaceC21248117ym<RivalsSearchAnchorInfo> META;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_battle_attached_info;
    public static final InterfaceC21252217zR meta_custom_verify;
    public static final InterfaceC21252217zR meta_display_id;
    public static final InterfaceC21252217zR meta_extra_info;
    public static final InterfaceC21252217zR meta_fans_num;
    public static final InterfaceC21252217zR meta_follow_type;
    public static final InterfaceC21252217zR meta_gender;
    public static final InterfaceC21252217zR meta_link_status;
    public static final InterfaceC21252217zR meta_link_text;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_room;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_sec_user_id;
    public static final InterfaceC21252217zR meta_short_id;
    public static final InterfaceC21252217zR meta_sign_extra;
    public static final InterfaceC21252217zR meta_status_reason;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266450APo c266450APo = new C266450APo();
        Companion = c266450APo;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sec_user_id", 2, c260390A2g, null);
        meta_sec_user_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("avatar_thumb", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(963));
        meta_avatar_thumb = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("nick_name", 5, c260390A2g, null);
        meta_nick_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("short_id", 6, c0a2z, null);
        meta_short_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("fans_num", 7, c0a2z, null);
        meta_fans_num = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("link_status", 9, c0a2z, null);
        meta_link_status = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("status_reason", 21, c260390A2g, null);
        meta_status_reason = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("custom_verify", 8, c260390A2g, null);
        meta_custom_verify = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("display_id", 10, c260390A2g, null);
        meta_display_id = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("room", 14, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(965));
        meta_room = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("follow_type", 17, C260330A2a.LIZJ, null);
        meta_follow_type = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("sign_extra", 16, c260390A2g, null);
        meta_sign_extra = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("extra_info", 18, new C21247617yh("webcast.data.RivalExtraInfo"), AFLambdaS301S0000000_5.get$arr$(964));
        meta_extra_info = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("gender", 20, c0a2z, null);
        meta_gender = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("link_text", 19, c260390A2g, null);
        meta_link_text = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("battle_attached_info", 23, c260390A2g, null);
        meta_battle_attached_info = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("tags", 11, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(966));
        meta_tags = c21247917yk20;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk14, c21247917yk17, c21247917yk2, c21247917yk12, c21247917yk5, c21247917yk9, c21247917yk7, c21247917yk8, c21247917yk19, c21247917yk13, c21247917yk20, c21247917yk16, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk15, c21247917yk11, c21247917yk10, c21247917yk18};
        RivalsSearchAnchorInfo__ProtoDecoder$Companion$META$1 rivalsSearchAnchorInfo__ProtoDecoder$Companion$META$1 = new RivalsSearchAnchorInfo__ProtoDecoder$Companion$META$1(c266450APo);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsSearchResponse.AnchorInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 20);
        META = new C21247817yj(RivalsSearchAnchorInfo.class, c21247617yh, arrayList, arrayList2, rivalsSearchAnchorInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RivalsSearchAnchorInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266450APo.LIZ(flexDataNode);
    }
}
