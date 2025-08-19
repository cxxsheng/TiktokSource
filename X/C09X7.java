package X;

import com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage;
import com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09X7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X7 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder.META;
    }

    public static LinkSettingNotifyMessage.PaidOrTimeLimitChangeContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkSettingNotifyMessage.PaidOrTimeLimitChangeContent paidOrTimeLimitChangeContent = new LinkSettingNotifyMessage.PaidOrTimeLimitChangeContent();
        ((ReflectiveFlexDataNode) paidOrTimeLimitChangeContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder.meta_need_leave;
        if (dataNode.contains(interfaceC21252217zR)) {
            paidOrTimeLimitChangeContent.needLeave = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            paidOrTimeLimitChangeContent.toast = (String) dataNode.get(interfaceC21252217zR2);
        }
        return paidOrTimeLimitChangeContent;
    }
}
