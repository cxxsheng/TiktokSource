package X;

import com.bytedance.android.live.base.model.user.Appointment;
import com.bytedance.android.live.base.model.user.Appointment__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956910atq {
    public static Appointment LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Appointment appointment = new Appointment();
        Appointment__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Appointment__ProtoDecoder.meta_push_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            appointment.PushStates = ((Integer) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return appointment;
    }
}
