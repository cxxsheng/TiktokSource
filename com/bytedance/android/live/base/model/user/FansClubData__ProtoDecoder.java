package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0AR4;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class FansClubData__ProtoDecoder implements IProtoDecoder<FansClubData> {
    public static final C0AR4 Companion;
    public static final InterfaceC21248117ym<FansClubData> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_anchor_open_id;
    public static final InterfaceC21252217zR meta_available_gift_ids;
    public static final InterfaceC21252217zR meta_badge;
    public static final InterfaceC21252217zR meta_club_name;
    public static final InterfaceC21252217zR meta_guard_expired_time;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_user_fans_club_status;
    public static final InterfaceC21252217zR meta_user_guard_status;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AR4 c0ar4 = new C0AR4();
        Companion = c0ar4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("guard_expired_time", 9, c0a2z, null);
        meta_guard_expired_time = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_open_id", 5000, c260390A2g, null);
        meta_anchor_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("available_gift_ids", 5, new C1607280rop(c0a2z), null);
        meta_available_gift_ids = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_id", 6, c0a2z, null);
        meta_anchor_id = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("user_guard_status", 8, c260330A2a, null);
        meta_user_guard_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("club_name", 1, c260390A2g, null);
        meta_club_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("level", 2, c260330A2a, null);
        meta_level = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("user_fans_club_status", 3, c260330A2a, null);
        meta_user_fans_club_status = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("badge", 4, new C21247617yh("webcast.data.User.FansClub.FansClubData.UserBadge"), AFLambdaS301S0000000_5.get$arr$(337));
        meta_badge = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk3, c21247917yk4, c21247917yk7, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk8};
        FansClubData__ProtoDecoder$Companion$META$1 fansClubData__ProtoDecoder$Companion$META$1 = new FansClubData__ProtoDecoder$Companion$META$1(c0ar4);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.FansClub.FansClubData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(FansClubData.class, c21247617yh, arrayList, fansClubData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FansClubData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AR4.LIZ(flexDataNode);
    }
}
