package X;

import com.bytedance.android.livesdk.message.model.VsPanelMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2436109Zs {
    public static InterfaceC21248117ym LIZIZ() {
        return VsPanelMessage__ProtoDecoder.META;
    }

    public static C1870507Ee LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1870507Ee c1870507Ee = new C1870507Ee();
        VsPanelMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VsPanelMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1870507Ee.a = (JsonObject) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VsPanelMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1870507Ee.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1870507Ee;
    }
}
