package X;

import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfoResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALT {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleInfoResponse__ProtoDecoder.META;
    }

    public static GuestBattleInfoResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleInfoResponse guestBattleInfoResponse = new GuestBattleInfoResponse();
        ((ReflectiveFlexDataNode) guestBattleInfoResponse.getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleInfoResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleInfoResponse__ProtoDecoder.meta_guest_battle_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleInfoResponse.battleInfo = (GuestBattleInfo) dataNode.get(interfaceC21252217zR);
        }
        return guestBattleInfoResponse;
    }
}
