package X;

import com.bytedance.android.livesdk.message.model.AdminPrivilegeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VE {
    public static InterfaceC21248117ym LIZIZ() {
        return AdminPrivilegeMessage__ProtoDecoder.META;
    }

    public static C1870807Eh LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1870807Eh c1870807Eh = new C1870807Eh();
        AdminPrivilegeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AdminPrivilegeMessage__ProtoDecoder.meta_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1870807Eh.a = (C07J1) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AdminPrivilegeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1870807Eh.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1870807Eh;
    }
}
