package X;

import com.bytedance.android.live.core.model.profit.DSLimitCalmPeriod__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21233517wQ {
    public static C21233617wR LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C21233617wR c21233617wR = new C21233617wR();
        DSLimitCalmPeriod__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DSLimitCalmPeriod__ProtoDecoder.meta_left_time_second;
        if (dataNode.contains(interfaceC21252217zR)) {
            c21233617wR.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DSLimitCalmPeriod__ProtoDecoder.meta_popup_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c21233617wR.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DSLimitCalmPeriod__ProtoDecoder.meta_need_face_recognition;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c21233617wR.LIZJ = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = DSLimitCalmPeriod__ProtoDecoder.meta_two_elements_verified;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c21233617wR.LIZLLL = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = DSLimitCalmPeriod__ProtoDecoder.meta_verify_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c21233617wR.LJ = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        return c21233617wR;
    }
}
