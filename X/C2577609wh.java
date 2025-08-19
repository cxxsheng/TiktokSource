package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.SecretChatMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2577609wh {
    public static InterfaceC21248117ym LIZIZ() {
        return SecretChatMessage__ProtoDecoder.META;
    }

    public static C2577709wi LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2577709wi c2577709wi = new C2577709wi();
        SecretChatMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SecretChatMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2577709wi.a = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SecretChatMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2577709wi.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = SecretChatMessage__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2577709wi.c = (IText) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = SecretChatMessage__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2577709wi.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = SecretChatMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2577709wi.e = (PublicAreaCommon) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = SecretChatMessage__ProtoDecoder.meta_suffix_text;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2577709wi.f = (IText) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = SecretChatMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2577709wi.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return c2577709wi;
    }
}
