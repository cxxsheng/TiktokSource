package X;

import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUserInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266670AQk {
    public static InterfaceC21248117ym LIZIZ() {
        return WaitingListUserInfo__ProtoDecoder.META;
    }

    public static WaitingListUserInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        WaitingListUserInfo waitingListUserInfo = new WaitingListUserInfo();
        ((ReflectiveFlexDataNode) waitingListUserInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        WaitingListUserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WaitingListUserInfo__ProtoDecoder.meta_application_has_expired;
        if (dataNode.contains(interfaceC21252217zR)) {
            waitingListUserInfo.hasExpired = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WaitingListUserInfo__ProtoDecoder.meta_apply_time_sec;
        if (dataNode.contains(interfaceC21252217zR2)) {
            waitingListUserInfo.applyTimeSec = (Long) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WaitingListUserInfo__ProtoDecoder.meta_last_7_days_gift_count_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            waitingListUserInfo.last7DaysGiftCountTxt = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = WaitingListUserInfo__ProtoDecoder.meta_fuzzy_fan_ticket_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            waitingListUserInfo.fuzzyFanTicketStr = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = WaitingListUserInfo__ProtoDecoder.meta_application_reason;
        if (dataNode.contains(interfaceC21252217zR5)) {
            waitingListUserInfo.applyReason = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = WaitingListUserInfo__ProtoDecoder.meta_is_mutual_following;
        if (dataNode.contains(interfaceC21252217zR6)) {
            waitingListUserInfo.isMutualFollow = ((Boolean) dataNode.get(interfaceC21252217zR6)).booleanValue();
        }
        return waitingListUserInfo;
    }
}
