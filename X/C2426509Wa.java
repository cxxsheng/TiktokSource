package X;

import com.bytedance.android.livesdk.message.model.ag.ActivityMagicMessage;
import com.bytedance.android.livesdk.message.model.ag.ActivityMagicMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2426509Wa {
    public static InterfaceC21248117ym LIZIZ() {
        return ActivityMagicMessage__ProtoDecoder.META;
    }

    public static ActivityMagicMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ActivityMagicMessage activityMagicMessage = new ActivityMagicMessage();
        ActivityMagicMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ActivityMagicMessage__ProtoDecoder.meta_push_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            activityMagicMessage.push_id = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ActivityMagicMessage__ProtoDecoder.meta_push_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            activityMagicMessage.push_content = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ActivityMagicMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            activityMagicMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return activityMagicMessage;
    }
}
