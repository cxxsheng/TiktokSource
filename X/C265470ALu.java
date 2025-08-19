package X;

import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo_BattleBonusInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265470ALu {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleInfo_BattleBonusInfo__ProtoDecoder.META;
    }

    public static GuestBattleInfo.BattleBonusInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleInfo.BattleBonusInfo battleBonusInfo = new GuestBattleInfo.BattleBonusInfo();
        ((ReflectiveFlexDataNode) battleBonusInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleInfo_BattleBonusInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleInfo_BattleBonusInfo__ProtoDecoder.meta_gift_from_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            battleBonusInfo._giftFromUserId = (Long) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuestBattleInfo_BattleBonusInfo__ProtoDecoder.meta_gift_from_user_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            battleBonusInfo._giftFromUserOpenId = (String) dataNode.get(interfaceC21252217zR2);
        }
        return battleBonusInfo;
    }
}
