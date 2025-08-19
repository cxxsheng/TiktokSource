package X;

import com.bytedance.android.livesdk.message.model.OChannelLastestShowMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2427409Wj {
    public static InterfaceC21248117ym LIZIZ() {
        return OChannelLastestShowMessage__ProtoDecoder.META;
    }

    public static C1871107Ek LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1871107Ek c1871107Ek = new C1871107Ek();
        OChannelLastestShowMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OChannelLastestShowMessage__ProtoDecoder.meta_start_ts;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1871107Ek.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OChannelLastestShowMessage__ProtoDecoder.meta_showlist_schema;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1871107Ek.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OChannelLastestShowMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1871107Ek.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c1871107Ek;
    }
}
