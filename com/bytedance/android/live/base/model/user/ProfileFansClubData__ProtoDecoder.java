package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C957280auR;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileFansClubData__ProtoDecoder implements IProtoDecoder<ProfileFansClubData> {
    public static final C957280auR Companion;
    public static final InterfaceC21248117ym<ProfileFansClubData> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_available_gift_ids;
    public static final InterfaceC21252217zR meta_badge;
    public static final InterfaceC21252217zR meta_club_name;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_user_fans_club_status;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957280auR c957280auR = new C957280auR();
        Companion = c957280auR;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_id", 6, c0a2z, null);
        meta_anchor_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("club_name", 1, C260390A2g.LIZJ, null);
        meta_club_name = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("level", 2, c260330A2a, null);
        meta_level = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user_fans_club_status", 3, c260330A2a, null);
        meta_user_fans_club_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("badge", 4, new C21247617yh("webcast.api.user.FansClub.FansClubData.UserBadge"), AFLambdaS320S0000000_22.get$arr$(256));
        meta_badge = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("available_gift_ids", 5, new C1607280rop(c0a2z), null);
        meta_available_gift_ids = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        ProfileFansClubData__ProtoDecoder$Companion$META$1 profileFansClubData__ProtoDecoder$Companion$META$1 = new ProfileFansClubData__ProtoDecoder$Companion$META$1(c957280auR);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.FansClub.FansClubData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ProfileFansClubData.class, c21247617yh, arrayList, profileFansClubData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileFansClubData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957280auR.LIZ(flexDataNode);
    }
}
