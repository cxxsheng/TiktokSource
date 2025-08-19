package X;

import com.bytedance.android.livesdk.message.model.RcmUser__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2427209Wh {
    public static InterfaceC21248117ym LIZIZ() {
        return RcmUser__ProtoDecoder.META;
    }

    public static C07PZ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C07PZ c07pz = new C07PZ();
        RcmUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RcmUser__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c07pz.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RcmUser__ProtoDecoder.meta_text_before_action;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c07pz.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RcmUser__ProtoDecoder.meta_text_after_action;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c07pz.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RcmUser__ProtoDecoder.meta_authentication_info;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c07pz.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RcmUser__ProtoDecoder.meta_edit_script;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c07pz.LJ = (String) dataNode.get(interfaceC21252217zR5);
        }
        return c07pz;
    }
}
