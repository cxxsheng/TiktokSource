package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0ANZ;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
public final class AdventureUserInfo__ProtoDecoder implements IProtoDecoder<AdventureUserInfo> {
    public static final C0ANZ Companion;
    public static final InterfaceC21248117ym<AdventureUserInfo> META;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_call_status;
    public static final InterfaceC21252217zR meta_invite_users;
    public static final InterfaceC21252217zR meta_invited_count;
    public static final InterfaceC21252217zR meta_is_mvp;
    public static final InterfaceC21252217zR meta_new_im_icon_with_level;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_user_id;
    public static final InterfaceC21252217zR meta_user_status;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANZ c0anz = new C0ANZ();
        Companion = c0anz;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar_thumb", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(870));
        meta_avatar_thumb = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 3, c260390A2g, null);
        meta_nick_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("score", 4, c0a2z, null);
        meta_score = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rank", 5, c0a2z, null);
        meta_rank = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("is_mvp", 8, C260360A2d.LIZJ, null);
        meta_is_mvp = c21247917yk6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("user_status", 9, c260330A2a, null);
        meta_user_status = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("invited_count", 10, c0a2z, null);
        meta_invited_count = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("invite_users", 11, new C1607280rop(c0a2z), null);
        meta_invite_users = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("call_status", 12, c260330A2a, null);
        meta_call_status = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("new_im_icon_with_level", 13, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(871));
        meta_new_im_icon_with_level = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk8, c21247917yk10, c21247917yk, c21247917yk12, c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk11, c21247917yk9};
        AdventureUserInfo__ProtoDecoder$Companion$META$1 adventureUserInfo__ProtoDecoder$Companion$META$1 = new AdventureUserInfo__ProtoDecoder$Companion$META$1(c0anz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AdventureUserInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247817yj(AdventureUserInfo.class, c21247617yh, arrayList, arrayList2, adventureUserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdventureUserInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANZ.LIZ(flexDataNode);
    }
}
