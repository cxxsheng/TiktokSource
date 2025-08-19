package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.PromptMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Y8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09Y8 {
    public static InterfaceC21248117ym LIZIZ() {
        return PromptMessage__ProtoDecoder.META;
    }

    public static C1870907Ei LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1870907Ei c1870907Ei = new C1870907Ei();
        PromptMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PromptMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1870907Ei.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PromptMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1870907Ei.b = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PromptMessage__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1870907Ei.c = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PromptMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1870907Ei.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c1870907Ei;
    }
}
