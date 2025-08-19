package X;

import com.bytedance.android.livesdk.message.model.VerificationCodeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09g4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2474509g4 {
    public static InterfaceC21248117ym LIZIZ() {
        return VerificationCodeMessage__ProtoDecoder.META;
    }

    public static C2474609g5 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2474609g5 c2474609g5 = new C2474609g5();
        VerificationCodeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VerificationCodeMessage__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2474609g5.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VerificationCodeMessage__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2474609g5.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VerificationCodeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2474609g5.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2474609g5;
    }
}
