package X;

import com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting_ApplicationReasonContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A06, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A06 {
    public static LinkmicSetting.ApplicationReasonContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkmicSetting.ApplicationReasonContent applicationReasonContent = new LinkmicSetting.ApplicationReasonContent();
        ((ReflectiveFlexDataNode) applicationReasonContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkmicSetting_ApplicationReasonContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkmicSetting_ApplicationReasonContent__ProtoDecoder.meta_ApplicationReasonExample;
        if (dataNode.contains(interfaceC21252217zR)) {
            applicationReasonContent.manualReason = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkmicSetting_ApplicationReasonContent__ProtoDecoder.meta_DefaultApplicationReasonExample;
        if (dataNode.contains(interfaceC21252217zR2)) {
            applicationReasonContent.defaultReason = (String) dataNode.get(interfaceC21252217zR2);
        }
        return applicationReasonContent;
    }
}
