package X;

import com.bytedance.android.livesdk.message.model.ChijiNoticeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2462909eC {
    public static InterfaceC21248117ym LIZIZ() {
        return ChijiNoticeMessage__ProtoDecoder.META;
    }

    public static C2463009eD LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2463009eD c2463009eD = new C2463009eD();
        ChijiNoticeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ChijiNoticeMessage__ProtoDecoder.meta_message_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2463009eD.a = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ChijiNoticeMessage__ProtoDecoder.meta_banner_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2463009eD.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ChijiNoticeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2463009eD.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2463009eD;
    }
}
