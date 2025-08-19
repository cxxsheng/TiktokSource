package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07OW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07OW {
    public static final void LIZ(Room room, Map<String, String> map) {
        PaidLiveData paidLiveData;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(map, "map");
        if (room == null || (paidLiveData = room.paidLiveData) == null) {
            return;
        }
        map.put("is_paidlive", String.valueOf(paidLiveData.paidType));
        if (paidLiveData.paidType != 0) {
            ITicketData ticketSession = paidLiveData.getTicketSession();
            String title = null;
            if (ticketSession != null) {
                lValueOf = Long.valueOf(ticketSession.getTicketId());
            } else {
                lValueOf = null;
            }
            map.put("ticket_id", String.valueOf(lValueOf));
            ITicketData ticketSession2 = paidLiveData.getTicketSession();
            if (ticketSession2 != null) {
                title = ticketSession2.getTitle();
            }
            map.put("ticket_name", String.valueOf(title));
        }
    }
}
