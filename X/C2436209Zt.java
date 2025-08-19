package X;

import com.bytedance.android.livesdk.message.model.VSInteractiveMessage;
import com.bytedance.android.livesdk.message.model.VSInteractiveMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2436209Zt {
    public static InterfaceC21248117ym LIZIZ() {
        return VSInteractiveMessage__ProtoDecoder.META;
    }

    public static VSInteractiveMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSInteractiveMessage vSInteractiveMessage = new VSInteractiveMessage();
        ((ReflectiveFlexDataNode) vSInteractiveMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        VSInteractiveMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSInteractiveMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSInteractiveMessage.extra = (JsonObject) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSInteractiveMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSInteractiveMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return vSInteractiveMessage;
    }
}
