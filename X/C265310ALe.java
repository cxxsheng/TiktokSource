package X;

import com.bytedance.android.livesdkapi.depend.message.LiveStreamControlMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265310ALe {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveStreamControlMessage__ProtoDecoder.META;
    }

    public static C1871207El LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1871207El c1871207El = new C1871207El();
        LiveStreamControlMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveStreamControlMessage__ProtoDecoder.meta_control_params;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1871207El.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveStreamControlMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1871207El.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1871207El;
    }
}
