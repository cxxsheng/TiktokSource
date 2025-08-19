package X;

import com.bytedance.android.livesdk.message.model.CarBallShowMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ZK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZK {
    public static InterfaceC21248117ym LIZIZ() {
        return CarBallShowMessage__ProtoDecoder.META;
    }

    public static C09ZL LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09ZL c09zl = new C09ZL();
        CarBallShowMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CarBallShowMessage__ProtoDecoder.meta_is_show;
        if (dataNode.contains(interfaceC21252217zR)) {
            c09zl.a = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CarBallShowMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c09zl.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c09zl;
    }
}
