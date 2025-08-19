package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.fansclub.transfer.FansClubMeResult__ProtoDecoder;
import com.bytedance.android.live.profit.fansclub.transfer.IParticipateIncentive;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17XV, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17XV {
    public static C17XP LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C17XP c17xp = new C17XP();
        FansClubMeResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FansClubMeResult__ProtoDecoder.meta_fansclub_schema;
        if (dataNode.contains(interfaceC21252217zR)) {
            c17xp.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FansClubMeResult__ProtoDecoder.meta_club_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c17xp.LIZLLL = (C21087017Xd) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FansClubMeResult__ProtoDecoder.meta_user_fansclub_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c17xp.LIZJ = (C17XK) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FansClubMeResult__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c17xp.LJFF = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FansClubMeResult__ProtoDecoder.meta_participate_incentive;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c17xp.LJ = (IParticipateIncentive) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FansClubMeResult__ProtoDecoder.meta_anchor_info;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c17xp.LIZIZ = (IBaseUser) dataNode.get(interfaceC21252217zR6);
        }
        return c17xp;
    }
}
