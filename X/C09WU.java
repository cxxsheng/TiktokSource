package X;

import com.bytedance.android.livesdk.message.model.PopularCardMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09WU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WU {
    public static InterfaceC21248117ym LIZIZ() {
        return PopularCardMessage__ProtoDecoder.META;
    }

    public static C09WV LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09WV c09wv = new C09WV();
        PopularCardMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PopularCardMessage__ProtoDecoder.meta_popular_card_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c09wv.a = (C09Y7) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PopularCardMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c09wv.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c09wv;
    }
}
