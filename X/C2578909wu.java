package X;

import com.bytedance.android.livesdkapi.depend.model.live.AdminRecordAdminInfo;
import com.bytedance.android.livesdkapi.depend.model.live.AdminRecordAdminInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2578909wu {
    public static InterfaceC21248117ym LIZIZ() {
        return AdminRecordAdminInfo__ProtoDecoder.META;
    }

    public static AdminRecordAdminInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AdminRecordAdminInfo adminRecordAdminInfo = new AdminRecordAdminInfo();
        AdminRecordAdminInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AdminRecordAdminInfo__ProtoDecoder.meta_uid;
        if (dataNode.contains(interfaceC21252217zR)) {
            adminRecordAdminInfo.uid = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AdminRecordAdminInfo__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            adminRecordAdminInfo.openId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AdminRecordAdminInfo__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            adminRecordAdminInfo.name = (String) dataNode.get(interfaceC21252217zR3);
        }
        return adminRecordAdminInfo;
    }
}
