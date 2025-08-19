package X;

import com.bytedance.android.livesdk.message.model.PullStreamUpdateMessage;
import com.bytedance.android.livesdk.message.model.PullStreamUpdateMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2472909fo {
    public static InterfaceC21248117ym LIZIZ() {
        return PullStreamUpdateMessage__ProtoDecoder.META;
    }

    public static PullStreamUpdateMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PullStreamUpdateMessage pullStreamUpdateMessage = new PullStreamUpdateMessage();
        PullStreamUpdateMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PullStreamUpdateMessage__ProtoDecoder.meta_push_stream_level;
        if (dataNode.contains(interfaceC21252217zR)) {
            pullStreamUpdateMessage.pushStreamLevel = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PullStreamUpdateMessage__ProtoDecoder.meta_random_seconds;
        if (dataNode.contains(interfaceC21252217zR2)) {
            pullStreamUpdateMessage.recommendSeconds = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PullStreamUpdateMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            pullStreamUpdateMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return pullStreamUpdateMessage;
    }
}
