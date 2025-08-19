package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.livesdk.chatroom.RoomContext;

/* renamed from: X.17J1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17J1 {
    public static long LIZ() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        AbstractC20956016sl abstractC20956016sl;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            LiveData liveDataLIZ = C17IG.LIZ();
            if (liveDataLIZ == null || (abstractC20956016sl = (AbstractC20956016sl) liveDataLIZ.getValue()) == null) {
                return 0L;
            }
            return abstractC20956016sl.LIZ;
        }
        InterfaceC1456630ntq.f2.getClass();
        InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
        if (interfaceC1456630ntqLIZ == null) {
            return 0L;
        }
        return interfaceC1456630ntqLIZ.getChannelId();
    }
}
