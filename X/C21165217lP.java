package X;

import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17lP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21165217lP implements C07VH, InterfaceC21186917ou {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZ(C21174517mu order) throws JSONException {
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(order, "order");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        JSONObject jSONObject = order.LIZIZ.LJIIIIZZ;
        if (!jSONObject.has("multi_stream_log_pb")) {
            C17O1 c17o1 = (C17O1) C658270Pl8.LIZ(C17O1.class);
            if (interfaceC1642330sjM != null) {
                dataCenter = interfaceC1642330sjM.getDataCenter();
            } else {
                dataCenter = null;
            }
            String strJL0 = c17o1.JL0(dataCenter);
            if (strJL0 != null) {
                jSONObject.put("multi_stream_log_pb", strJL0);
            }
        }
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZIZ(Order order, C21174417mt handle) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(handle, "handle");
        throw new UnsupportedOperationException();
    }
}
