package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1901407Qb implements InterfaceC18549078e {
    public final DataCenter LIZ;
    public final long LIZIZ;
    public final RoomContext LIZJ;

    @Override // X.InterfaceC18549078e
    public final Boolean LIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPn1;
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPn12 = roomContext.Pn1();
            if (interfaceC1162204ZtPn12 == null) {
                return null;
            }
            return interfaceC1162204ZtPn12.getValue();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null || (interfaceC1162204ZtPn1 = roomContextLIZ.Pn1()) == null) {
            return null;
        }
        return interfaceC1162204ZtPn1.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1901407Qb(C1627510sLS dataContext) {
        this(0L, null);
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZJ = (RoomContext) dataContext;
    }

    public C1901407Qb(long j, DataCenter dataCenter) {
        this.LIZ = dataCenter;
        this.LIZIZ = j;
    }
}
