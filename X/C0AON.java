package X;

import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.Appointment_LiveFragments__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AON, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AON {
    public static InterfaceC21248117ym LIZIZ() {
        return Appointment_LiveFragments__ProtoDecoder.META;
    }

    public static Appointment.LiveFragments LIZ(FlexDataNode dataNode) {
        List<Long> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Appointment.LiveFragments liveFragments = new Appointment.LiveFragments();
        Appointment_LiveFragments__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Appointment_LiveFragments__ProtoDecoder.meta_item_ids;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (liveFragments.extractItemIds == null) {
                arrayList = new ArrayList<>();
            }
            return liveFragments;
        }
        liveFragments.extractItemIds = arrayList;
        return liveFragments;
    }
}
