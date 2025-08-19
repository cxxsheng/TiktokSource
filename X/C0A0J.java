package X;

import com.bytedance.android.live.base.model.message.LowPcuGuideMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.LowPcuGuideData;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0J, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0J {
    public static InterfaceC21248117ym LIZIZ() {
        return LowPcuGuideMessage__ProtoDecoder.META;
    }

    public static C0A0K LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0A0K c0a0k = new C0A0K();
        LowPcuGuideMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LowPcuGuideMessage__ProtoDecoder.meta_low_pcu_guide_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0a0k.a = (LowPcuGuideData) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LowPcuGuideMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0a0k.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c0a0k;
    }
}
