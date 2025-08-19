package X;

import com.bytedance.android.livesdk.message.model.AdminRecordHandleResultMessage;
import com.bytedance.android.livesdk.message.model.AdminRecordHandleResultMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2425909Vu {
    public static InterfaceC21248117ym LIZIZ() {
        return AdminRecordHandleResultMessage__ProtoDecoder.META;
    }

    public static AdminRecordHandleResultMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AdminRecordHandleResultMessage adminRecordHandleResultMessage = new AdminRecordHandleResultMessage();
        AdminRecordHandleResultMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AdminRecordHandleResultMessage__ProtoDecoder.meta_handle_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            adminRecordHandleResultMessage.handleType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AdminRecordHandleResultMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            adminRecordHandleResultMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return adminRecordHandleResultMessage;
    }
}
