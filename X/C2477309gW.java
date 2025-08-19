package X;

import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage__ProtoDecoder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2477309gW {
    public static LiveLocalLifeMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveLocalLifeMessage liveLocalLifeMessage = new LiveLocalLifeMessage();
        LiveLocalLifeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveLocalLifeMessage__ProtoDecoder.meta_body;
        if (dataNode.contains(interfaceC21252217zR)) {
            liveLocalLifeMessage.body = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveLocalLifeMessage__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            liveLocalLifeMessage.type = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LiveLocalLifeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            liveLocalLifeMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return liveLocalLifeMessage;
    }
}
