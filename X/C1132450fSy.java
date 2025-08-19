package X;

import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.business_priority.PendantBusinessType;

/* renamed from: X.0fSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132450fSy {
    public static PendantBusinessType LIZ() {
        if (C1132470fT0.LIZ()) {
            return PendantBusinessType.NEW_USER;
        }
        InterfaceC1132150fSU interfaceC1132150fSU = (InterfaceC1132150fSU) GoldPendantService.INSTANCE.query(InterfaceC1132150fSU.class);
        if (interfaceC1132150fSU != null && interfaceC1132150fSU.LLLLIILLL()) {
            return PendantBusinessType.SCHEDULE;
        }
        return PendantBusinessType.RED_PACKET_DEFAULT;
    }
}
