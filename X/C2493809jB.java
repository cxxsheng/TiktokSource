package X;

import com.bytedance.android.livesdk.message.model.WelfareProjectOperateMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.WelfareProjectInfo;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09jB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2493809jB {
    public static InterfaceC21248117ym LIZIZ() {
        return WelfareProjectOperateMessage__ProtoDecoder.META;
    }

    public static C2493909jC LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2493909jC c2493909jC = new C2493909jC();
        WelfareProjectOperateMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WelfareProjectOperateMessage__ProtoDecoder.meta_op_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2493909jC.a = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WelfareProjectOperateMessage__ProtoDecoder.meta_project;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2493909jC.b = (WelfareProjectInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WelfareProjectOperateMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2493909jC.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2493909jC;
    }
}
