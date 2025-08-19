package X;

import com.bytedance.android.live.liveinteract.plantform.model.InviteListUserInfo;
import com.bytedance.android.live.liveinteract.plantform.model.InviteListUserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOZ {
    public static InterfaceC21248117ym LIZIZ() {
        return InviteListUserInfo__ProtoDecoder.META;
    }

    public static InviteListUserInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InviteListUserInfo inviteListUserInfo = new InviteListUserInfo();
        ((ReflectiveFlexDataNode) inviteListUserInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        InviteListUserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InviteListUserInfo__ProtoDecoder.meta_is_active;
        if (dataNode.contains(interfaceC21252217zR)) {
            inviteListUserInfo.isActive = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InviteListUserInfo__ProtoDecoder.meta_fuzzy_fan_ticket;
        if (dataNode.contains(interfaceC21252217zR2)) {
            inviteListUserInfo.fuzzyFanTicket = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InviteListUserInfo__ProtoDecoder.meta_last_7_days_gift_count_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            inviteListUserInfo.last7DaysGiftCountTxt = (String) dataNode.get(interfaceC21252217zR3);
        }
        return inviteListUserInfo;
    }
}
