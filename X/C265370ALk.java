package X;

import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo_GuestBattleUserGradeInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265370ALk {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleInfo_GuestBattleUserGradeInfo__ProtoDecoder.META;
    }

    public static GuestBattleInfo.GuestBattleUserGradeInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleInfo.GuestBattleUserGradeInfo guestBattleUserGradeInfo = new GuestBattleInfo.GuestBattleUserGradeInfo();
        ((ReflectiveFlexDataNode) guestBattleUserGradeInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleInfo_GuestBattleUserGradeInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleInfo_GuestBattleUserGradeInfo__ProtoDecoder.meta_cur_grade;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleUserGradeInfo.curGrade = (GuestBattleInfo.GuestBattleGradeItem) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuestBattleInfo_GuestBattleUserGradeInfo__ProtoDecoder.meta_next_grade;
        if (dataNode.contains(interfaceC21252217zR2)) {
            guestBattleUserGradeInfo.nextGrade = (GuestBattleInfo.GuestBattleGradeItem) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GuestBattleInfo_GuestBattleUserGradeInfo__ProtoDecoder.meta_upgrade_score;
        if (dataNode.contains(interfaceC21252217zR3)) {
            guestBattleUserGradeInfo.upgradeScore = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GuestBattleInfo_GuestBattleUserGradeInfo__ProtoDecoder.meta_upgrade_score_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            guestBattleUserGradeInfo.upgradeScoreStr = (String) dataNode.get(interfaceC21252217zR4);
        }
        return guestBattleUserGradeInfo;
    }
}
