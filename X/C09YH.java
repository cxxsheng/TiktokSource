package X;

import com.bytedance.android.livesdk.message.model.FansclubMessage_UpgradePrivilege__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09YH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09YH {
    public static InterfaceC21248117ym LIZIZ() {
        return FansclubMessage_UpgradePrivilege__ProtoDecoder.META;
    }

    public static C09YI LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09YI c09yi = new C09YI();
        FansclubMessage_UpgradePrivilege__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FansclubMessage_UpgradePrivilege__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c09yi.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FansclubMessage_UpgradePrivilege__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c09yi.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FansclubMessage_UpgradePrivilege__ProtoDecoder.meta_button_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c09yi.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return c09yi;
    }
}
