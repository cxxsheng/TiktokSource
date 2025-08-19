package X;

import com.bytedance.android.live.base.model.data.DisplayControlInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.LikeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C259870A0g {
    public static InterfaceC21248117ym LIZIZ() {
        return LikeMessage__ProtoDecoder.META;
    }

    public static C259880A0h LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C259880A0h c259880A0h = new C259880A0h();
        LikeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LikeMessage__ProtoDecoder.meta_total;
        if (dataNode.contains(interfaceC21252217zR)) {
            c259880A0h.d = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LikeMessage__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c259880A0h.e = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LikeMessage__ProtoDecoder.meta_display_control_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c259880A0h.f = (DisplayControlInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LikeMessage__ProtoDecoder.meta_linkmic_guest_uid;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c259880A0h.g = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LikeMessage__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c259880A0h.h = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LikeMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c259880A0h.i = (PublicAreaCommon) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LikeMessage__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c259880A0h.a = ((Long) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LikeMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c259880A0h.b = (User) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LikeMessage__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c259880A0h.c = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LikeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c259880A0h.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR10);
        }
        return c259880A0h;
    }
}
