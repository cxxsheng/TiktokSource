package X;

import com.bytedance.android.livesdk.message.model.ActivityInteractiveMessage;
import com.bytedance.android.livesdk.message.model.ActivityInteractiveMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2436009Zr {
    public static InterfaceC21248117ym LIZIZ() {
        return ActivityInteractiveMessage__ProtoDecoder.META;
    }

    public static ActivityInteractiveMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ActivityInteractiveMessage activityInteractiveMessage = new ActivityInteractiveMessage();
        ((ReflectiveFlexDataNode) activityInteractiveMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        ActivityInteractiveMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ActivityInteractiveMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR)) {
            activityInteractiveMessage.extra = (JsonObject) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ActivityInteractiveMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            activityInteractiveMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return activityInteractiveMessage;
    }
}
