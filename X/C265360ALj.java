package X;

import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265360ALj {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder.META;
    }

    public static GuestBattleInfo.GuestBattleGradeItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleInfo.GuestBattleGradeItem guestBattleGradeItem = new GuestBattleInfo.GuestBattleGradeItem();
        ((ReflectiveFlexDataNode) guestBattleGradeItem.getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleGradeItem.level = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder.meta_level_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            guestBattleGradeItem.levelStr = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR3)) {
            guestBattleGradeItem.score = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder.meta_score_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            guestBattleGradeItem.scoreStr = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder.meta_is_full_level;
        if (dataNode.contains(interfaceC21252217zR5)) {
            guestBattleGradeItem.isFullLevel = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        return guestBattleGradeItem;
    }
}
