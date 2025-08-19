package com.bytedance.android.live.profit.fansclub.transfer;

import X.C17XP;
import X.C17XV;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FansClubMeResult__ProtoDecoder implements IProtoDecoder<C17XP> {
    public static final C17XV Companion;
    public static final InterfaceC21248117ym<C17XP> META;
    public static final InterfaceC21252217zR meta_anchor_info;
    public static final InterfaceC21252217zR meta_club_info;
    public static final InterfaceC21252217zR meta_fansclub_schema;
    public static final InterfaceC21252217zR meta_participate_incentive;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_user_fansclub_info;
    public final long __Kcp__timeStamp = 1754645358937L;

    static {
        C17XV c17xv = new C17XV();
        Companion = c17xv;
        C21247917yk c21247917yk = new C21247917yk("fansclub_schema", 7, C260390A2g.LIZJ, null);
        meta_fansclub_schema = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("club_info", 1, new C21247617yh("webcast.data.ClubInfo"), AFLambdaS341S0000000_43.get$arr$(19));
        meta_club_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_fansclub_info", 2, new C21247617yh("webcast.data.UserFansclubInfo"), AFLambdaS341S0000000_43.get$arr$(21));
        meta_user_fansclub_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(Scene.SCENE_SERVICE, 17, C260330A2a.LIZJ, null);
        meta_scene = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("participate_incentive", 22, new C21247617yh("webcast.data.FansclubParticipateIncentive"), AFLambdaS341S0000000_43.get$arr$(20));
        meta_participate_incentive = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("anchor_info", 8, new C21247617yh("webcast.data.User"), AFLambdaS341S0000000_43.get$arr$(18));
        meta_anchor_info = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk6, c21247917yk, c21247917yk4};
        FansClubMeResult__ProtoDecoder$Companion$META$1 fansClubMeResult__ProtoDecoder$Companion$META$1 = new FansClubMeResult__ProtoDecoder$Companion$META$1(c17xv);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.fansclub.FansclubMeResult.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C17XP.class, c21247617yh, arrayList, fansClubMeResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C17XP decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C17XV.LIZ(flexDataNode);
    }
}
