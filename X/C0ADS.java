package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.message.model.DoodleGiftMessage__ProtoDecoder;
import com.bytedance.android.livesdk.message.model.GiftIMPriority;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADS {
    public static InterfaceC21248117ym LIZIZ() {
        return DoodleGiftMessage__ProtoDecoder.META;
    }

    public static C0ADT LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ADT c0adt = new C0ADT();
        DoodleGiftMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DoodleGiftMessage__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0adt.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DoodleGiftMessage__ProtoDecoder.meta_fan_ticket_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0adt.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DoodleGiftMessage__ProtoDecoder.meta_room_fan_ticket_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0adt.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = DoodleGiftMessage__ProtoDecoder.meta_compose;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0adt.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = DoodleGiftMessage__ProtoDecoder.meta_priority;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0adt.e = (GiftIMPriority) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = DoodleGiftMessage__ProtoDecoder.meta_tray_display_text;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0adt.f = (Text) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = DoodleGiftMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0adt.g = (PublicAreaCommon) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = DoodleGiftMessage__ProtoDecoder.meta_tray_info;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c0adt.h = (GiftTrayInfo) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = DoodleGiftMessage__ProtoDecoder.meta_log_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c0adt.mLogId = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = DoodleGiftMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c0adt.mFromUser = (User) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = DoodleGiftMessage__ProtoDecoder.meta_to_user;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c0adt.mToUser = (User) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = DoodleGiftMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c0adt.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR12);
        }
        return c0adt;
    }
}
