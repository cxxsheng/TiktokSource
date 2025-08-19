package X;

import com.bytedance.android.livesdk.message.model.RoomTicketMessage;

/* renamed from: X.1HlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2371261HlJ {
    public final String LIZ;
    public final RoomTicketMessage LIZIZ;
    public final C1893507Na LIZJ;

    public AbstractC2371261HlJ(String str, RoomTicketMessage roomTicketMessage, C1893507Na c1893507Na, int i) {
        roomTicketMessage = (i & 2) != 0 ? null : roomTicketMessage;
        c1893507Na = (i & 4) != 0 ? null : c1893507Na;
        this.LIZ = str;
        this.LIZIZ = roomTicketMessage;
        this.LIZJ = c1893507Na;
    }
}
