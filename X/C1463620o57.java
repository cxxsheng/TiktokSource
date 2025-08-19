package X;

import com.bytedance.android.live.broadcast.api.model.AnchorApplyDetail;
import com.bytedance.android.live.broadcast.api.model.AnchorPermissionResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o57, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463620o57 {
    public static C1448410nga LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1448410nga c1448410nga = new C1448410nga();
        AnchorPermissionResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorPermissionResponse__ProtoDecoder.meta_apply_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1448410nga.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorPermissionResponse__ProtoDecoder.meta_apply_detail;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1448410nga.LIZJ = (AnchorApplyDetail) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorPermissionResponse__ProtoDecoder.meta_desc;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1448410nga.LIZIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c1448410nga;
    }
}
