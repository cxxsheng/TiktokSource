package X;

import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2477209gV {
    public static LiveLocalLifeMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveLocalLifeMessage liveLocalLifeMessage = new LiveLocalLifeMessage();
        LiveLocalLifeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveLocalLifeMessage__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            liveLocalLifeMessage.type = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveLocalLifeMessage__ProtoDecoder.meta_body;
        if (dataNode.contains(interfaceC21252217zR2)) {
            liveLocalLifeMessage.body = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LiveLocalLifeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            liveLocalLifeMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return liveLocalLifeMessage;
    }
}
