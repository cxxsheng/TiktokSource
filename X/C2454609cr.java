package X;

import com.bytedance.android.livesdk.message.model.AnchorBoostMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2454609cr {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorBoostMessage__ProtoDecoder.META;
    }

    public static C2454709cs LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2454709cs c2454709cs = new C2454709cs();
        AnchorBoostMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorBoostMessage__ProtoDecoder.meta_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2454709cs.a = (C2451309cK) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorBoostMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2454709cs.b = (PublicAreaCommon) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorBoostMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2454709cs.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2454709cs;
    }
}
