package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07O9, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07O9 {
    @JvmStatic
    public static C07OU LIZ(DataCenter dataCenter, InterfaceC1950507dk ability) {
        boolean z;
        long ticketId;
        String title;
        ITicketData ticketSession;
        ITicketData ticketSession2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Room room = DataCenterExtensionsKt.room(dataCenter);
        if (DataCenterExtensionsKt.getLiveMode(dataCenter) == LiveMode.MEDIA) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsPaidRoom = room.isPaidRoom();
        PaidLiveData paidLiveData = room.paidLiveData;
        if (paidLiveData != null && (ticketSession2 = paidLiveData.getTicketSession()) != null) {
            ticketId = ticketSession2.getTicketId();
        } else {
            ticketId = 0;
        }
        PaidLiveData paidLiveData2 = room.paidLiveData;
        if (paidLiveData2 == null || (ticketSession = paidLiveData2.getTicketSession()) == null || (title = ticketSession.getTitle()) == null) {
            title = "";
        }
        return new C07OU(false, z, dataCenter, ability, zIsPaidRoom, ticketId, title);
    }
}
