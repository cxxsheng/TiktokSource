package X;

import com.bytedance.android.livesdk.message.model.DouPlusMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2442409at {
    public static InterfaceC21248117ym LIZIZ() {
        return DouPlusMessage__ProtoDecoder.META;
    }

    public static C2442509au LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2442509au c2442509au = new C2442509au();
        DouPlusMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DouPlusMessage__ProtoDecoder.meta_promotion;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2442509au.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DouPlusMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2442509au.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2442509au;
    }
}
