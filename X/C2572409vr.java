package X;

import com.bytedance.android.livesdk.message.model.ProfileViewMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2572409vr {
    public static InterfaceC21248117ym LIZIZ() {
        return ProfileViewMessage__ProtoDecoder.META;
    }

    public static C2572509vs LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2572509vs c2572509vs = new C2572509vs();
        ProfileViewMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileViewMessage__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2572509vs.a = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileViewMessage__ProtoDecoder.meta_sub_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2572509vs.b = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileViewMessage__ProtoDecoder.meta_show_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2572509vs.c = (Long) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileViewMessage__ProtoDecoder.meta_source;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2572509vs.d = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ProfileViewMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2572509vs.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c2572509vs;
    }
}
