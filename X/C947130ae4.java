package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ae4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947130ae4 implements InterfaceC947220aeD {
    public final Room LIZ;
    public final DataCenter LIZIZ;
    public final Room LIZJ;
    public boolean LIZLLL;
    public int LJ;

    @Override // X.InterfaceC947220aeD
    public final boolean LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC947220aeD
    public final int LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC947220aeD
    public final Room getRoom() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC947220aeD
    public final long getRoomId() {
        return this.LIZ.getRoomId();
    }

    @Override // X.InterfaceC947220aeD
    public final long getFirstFrameTime() {
        Long l;
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter == null || (l = (Long) dataCenter.get("room_first_frame_time", (String) (-1L))) == null) {
            return -1L;
        }
        return l.longValue();
    }

    public C947130ae4(Room roomBase, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomBase, "roomBase");
        this.LIZ = roomBase;
        this.LIZIZ = dataCenter;
        this.LIZJ = roomBase;
        roomBase.getRoomId();
    }
}
