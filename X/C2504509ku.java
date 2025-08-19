package X;

import com.bytedance.android.livesdk.message.model.KtvPlayModeStartMessage;
import com.bytedance.android.livesdk.message.model.KtvPlayModeStartMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2504509ku {
    public static InterfaceC21248117ym LIZIZ() {
        return KtvPlayModeStartMessage__ProtoDecoder.META;
    }

    public static KtvPlayModeStartMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        KtvPlayModeStartMessage ktvPlayModeStartMessage = new KtvPlayModeStartMessage();
        ((ReflectiveFlexDataNode) ktvPlayModeStartMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        KtvPlayModeStartMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = KtvPlayModeStartMessage__ProtoDecoder.meta_prompt;
        if (dataNode.contains(interfaceC21252217zR)) {
            ktvPlayModeStartMessage.prompt = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = KtvPlayModeStartMessage__ProtoDecoder.meta_play_mode_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            ktvPlayModeStartMessage.playModeType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = KtvPlayModeStartMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            ktvPlayModeStartMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return ktvPlayModeStartMessage;
    }
}
