package X;

import com.bytedance.android.livesdk.message.model.CommonPopupMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463109eE {
    public static InterfaceC21248117ym LIZIZ() {
        return CommonPopupMessage__ProtoDecoder.META;
    }

    public static C2463209eF LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2463209eF c2463209eF = new C2463209eF();
        CommonPopupMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommonPopupMessage__ProtoDecoder.meta_schema_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2463209eF.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommonPopupMessage__ProtoDecoder.meta_anchor_pop_up;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2463209eF.b = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommonPopupMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2463209eF.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2463209eF;
    }
}
