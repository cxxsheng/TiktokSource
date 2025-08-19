package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchTuningEffectContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09z6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2592509z6 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchTuningEffectContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchTuningEffectContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchTuningEffectContent switchTuningEffectContent = new LinkMicBigEventMessage.SwitchTuningEffectContent();
        ((ReflectiveFlexDataNode) switchTuningEffectContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchTuningEffectContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchTuningEffectContent__ProtoDecoder.meta_to_effect_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchTuningEffectContent.to_effect_name = (String) dataNode.get(interfaceC21252217zR);
        }
        return switchTuningEffectContent;
    }
}
