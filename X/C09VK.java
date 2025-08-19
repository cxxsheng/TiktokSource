package X;

import com.bytedance.android.livesdk.message.model.AdminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VK {
    public static InterfaceC21248117ym LIZIZ() {
        return AdminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder.META;
    }

    public static C07J1 LIZ(FlexDataNode dataNode) {
        List<Integer> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C07J1 c07j1 = new C07J1();
        AdminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AdminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder.meta_privilege;
        if (dataNode.contains(interfaceC21252217zR)) {
            c07j1.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AdminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder.meta_op;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c07j1.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AdminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder.meta_current_privileges;
        if (dataNode.contains(interfaceC21252217zR3)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR3);
        } else {
            if (c07j1.LIZJ == null) {
                arrayList = new ArrayList<>();
            }
            return c07j1;
        }
        c07j1.LIZJ = arrayList;
        return c07j1;
    }
}
