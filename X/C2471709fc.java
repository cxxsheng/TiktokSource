package X;

import com.bytedance.android.livesdk.message.model.InteractOpenAppStatusMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2471709fc {
    public static InterfaceC21248117ym LIZIZ() {
        return InteractOpenAppStatusMessage__ProtoDecoder.META;
    }

    public static C2471809fd LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2471809fd c2471809fd = new C2471809fd();
        InteractOpenAppStatusMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InteractOpenAppStatusMessage__ProtoDecoder.meta_app_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2471809fd.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InteractOpenAppStatusMessage__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2471809fd.b = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InteractOpenAppStatusMessage__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2471809fd.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = InteractOpenAppStatusMessage__ProtoDecoder.meta_anchor_text;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2471809fd.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = InteractOpenAppStatusMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2471809fd.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c2471809fd;
    }
}
