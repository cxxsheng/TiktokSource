package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra;
import com.bytedance.android.livesdk.message.model.RoomNotifyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09q7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2536809q7 {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomNotifyMessage__ProtoDecoder.META;
    }

    public static C2536909q8 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2536909q8 c2536909q8 = new C2536909q8();
        RoomNotifyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomNotifyMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2536909q8.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomNotifyMessage__ProtoDecoder.meta_notify_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2536909q8.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomNotifyMessage__ProtoDecoder.meta_notify_class;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2536909q8.c = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomNotifyMessage__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2536909q8.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomNotifyMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2536909q8.e = (RoomNotifyMessageExtra) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomNotifyMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2536909q8.f = (User) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomNotifyMessage__ProtoDecoder.meta_biz_scene;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2536909q8.g = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RoomNotifyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2536909q8.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR8);
        }
        return c2536909q8;
    }
}
