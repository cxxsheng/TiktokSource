package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePairInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePairInfo__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureStageInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265640AMl {
    public static InterfaceC21248117ym LIZIZ() {
        return AdventurePairInfo__ProtoDecoder.META;
    }

    public static AdventurePairInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AdventurePairInfo adventurePairInfo = new AdventurePairInfo();
        ((ReflectiveFlexDataNode) adventurePairInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        AdventurePairInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AdventurePairInfo__ProtoDecoder.meta_pair_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            adventurePairInfo.pairId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AdventurePairInfo__ProtoDecoder.meta_pair_id_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            adventurePairInfo.pairIdStr = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AdventurePairInfo__ProtoDecoder.meta_from_user;
        if (dataNode.contains(interfaceC21252217zR3)) {
            adventurePairInfo.fromUser = (AdventureUserInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AdventurePairInfo__ProtoDecoder.meta_to_user;
        if (dataNode.contains(interfaceC21252217zR4)) {
            adventurePairInfo.toUser = (AdventureUserInfo) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AdventurePairInfo__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR5)) {
            adventurePairInfo.score = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AdventurePairInfo__ProtoDecoder.meta_next_stage_score;
        if (dataNode.contains(interfaceC21252217zR6)) {
            adventurePairInfo.nextStageScore = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = AdventurePairInfo__ProtoDecoder.meta_stage_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            adventurePairInfo.stageId = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = AdventurePairInfo__ProtoDecoder.meta_stage_info;
        if (dataNode.contains(interfaceC21252217zR8)) {
            adventurePairInfo.stageInfo = (AdventureStageInfo) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = AdventurePairInfo__ProtoDecoder.meta_pair_status;
        if (dataNode.contains(interfaceC21252217zR9)) {
            adventurePairInfo.pairStatus = ((Integer) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = AdventurePairInfo__ProtoDecoder.meta_call_status;
        if (dataNode.contains(interfaceC21252217zR10)) {
            adventurePairInfo.callStatus = ((Integer) dataNode.get(interfaceC21252217zR10)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = AdventurePairInfo__ProtoDecoder.meta_caller_user_id;
        if (dataNode.contains(interfaceC21252217zR11)) {
            adventurePairInfo.callerUserId = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = AdventurePairInfo__ProtoDecoder.meta_caller_user_open_id;
        if (dataNode.contains(interfaceC21252217zR12)) {
            adventurePairInfo.callerUserOpenId = (String) dataNode.get(interfaceC21252217zR12);
        }
        return adventurePairInfo;
    }
}
