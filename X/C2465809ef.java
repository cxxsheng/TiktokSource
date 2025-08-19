package X;

import com.bytedance.android.livesdk.message.model.RealTimePlayBackMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2465809ef {
    public static InterfaceC21248117ym LIZIZ() {
        return RealTimePlayBackMessage__ProtoDecoder.META;
    }

    public static C2465909eg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2465909eg c2465909eg = new C2465909eg();
        RealTimePlayBackMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RealTimePlayBackMessage__ProtoDecoder.meta_realtime_playback_enabled;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2465909eg.a = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RealTimePlayBackMessage__ProtoDecoder.meta_reason;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2465909eg.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RealTimePlayBackMessage__ProtoDecoder.meta_message_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2465909eg.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RealTimePlayBackMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2465909eg.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2465909eg;
    }
}
