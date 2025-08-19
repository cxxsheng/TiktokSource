package Y;

import X.C0YUX;
import X.C1514090pOW;
import X.C1565780qjt;
import X.C1565790qju;
import X.C1891780zDh;
import X.InterfaceC537170KvI;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.model.appoint.LiveCancelAppointmentResp;
import com.ss.android.ugc.aweme.live.model.appoint.LiveMakeAppointmentResp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.functions.Consumer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AConsumerS14S0200100_31 implements Consumer {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS14S0200100_31 aConsumerS14S0200100_31, Object obj) throws JSONException {
        C1565790qju c1565790qjuLJJLIIIJLJLI;
        LiveMakeAppointmentResp liveMakeAppointmentResp = (LiveMakeAppointmentResp) obj;
        int i = 0;
        ((C1514090pOW) aConsumerS14S0200100_31.l0).a = false;
        if (liveMakeAppointmentResp != null && (c1565790qjuLJJLIIIJLJLI = liveMakeAppointmentResp.LJJLIIIJLJLI()) != null) {
            InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aConsumerS14S0200100_31.l1;
            long j = aConsumerS14S0200100_31.j2;
            Integer numLIZ = c1565790qjuLJJLIIIJLJLI.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 1) {
                DmtToast.makeNeutralToast(C1891780zDh.LIZ(), R.string.__res_0x7f1151c4).show();
            }
            JSONObject jSONObject = new JSONObject();
            Integer numLIZ2 = c1565790qjuLJJLIIIJLJLI.LIZ();
            if (numLIZ2 != null && numLIZ2.intValue() == 1) {
                i = 1;
            }
            jSONObject.put("appoint_status", i);
            interfaceC537170KvI.onSuccess(jSONObject);
            EventBusWrapper.post(new C0YUX(true, j));
        }
    }

    public static final void accept$1(AConsumerS14S0200100_31 aConsumerS14S0200100_31, Object obj) throws JSONException {
        C1565780qjt c1565780qjtLJJLIIIJLJLI;
        LiveCancelAppointmentResp liveCancelAppointmentResp = (LiveCancelAppointmentResp) obj;
        ((C1514090pOW) aConsumerS14S0200100_31.l0).a = false;
        if (liveCancelAppointmentResp != null && (c1565780qjtLJJLIIIJLJLI = liveCancelAppointmentResp.LJJLIIIJLJLI()) != null) {
            InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aConsumerS14S0200100_31.l1;
            long j = aConsumerS14S0200100_31.j2;
            Integer numLIZ = c1565780qjtLJJLIIIJLJLI.LIZ();
            int i = 1;
            if (numLIZ != null && numLIZ.intValue() == 1) {
                DmtToast.makeNeutralToast(C1891780zDh.LIZ(), R.string.__res_0x7f1151c3).show();
            }
            JSONObject jSONObject = new JSONObject();
            Integer numLIZ2 = c1565780qjtLJJLIIIJLJLI.LIZ();
            if (numLIZ2 != null && numLIZ2.intValue() == 1) {
                i = 0;
            }
            jSONObject.put("appoint_status", i);
            interfaceC537170KvI.onSuccess(jSONObject);
            EventBusWrapper.post(new C0YUX(false, j));
        }
    }

    public AConsumerS14S0200100_31(C1514090pOW c1514090pOW, InterfaceC537170KvI interfaceC537170KvI, long j, int i) {
        this.$t = i;
        this.l0 = c1514090pOW;
        this.l1 = interfaceC537170KvI;
        this.j2 = j;
    }
}
