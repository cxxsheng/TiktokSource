package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.room.api.IRoomInteractionLifecycleObserver;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1568805yN {
    public final DataCenter LIZ;
    public final RoomContext LIZIZ;
    public final Room LIZJ;
    public final EnterRoomExtra LIZLLL;
    public final LiveMode LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final AbstractC1554105w0 LJII;
    public final IRoomInteractionLifecycleObserver LJIIIIZZ;
    public final C1116204Ib LJIIIZ;
    public final C04R9 LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1568805yN)) {
            return false;
        }
        C1568805yN c1568805yN = (C1568805yN) obj;
        return Intrinsics.areEqual(this.LIZ, c1568805yN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1568805yN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1568805yN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1568805yN.LIZLLL) && this.LJ == c1568805yN.LJ && this.LJFF == c1568805yN.LJFF && this.LJI == c1568805yN.LJI && Intrinsics.areEqual(this.LJII, c1568805yN.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1568805yN.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1568805yN.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1568805yN.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        EnterRoomExtra enterRoomExtra = this.LIZLLL;
        int iHashCode2 = (((((((iHashCode + (enterRoomExtra == null ? 0 : enterRoomExtra.hashCode())) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        AbstractC1554105w0 abstractC1554105w0 = this.LJII;
        int iHashCode3 = (iHashCode2 + (abstractC1554105w0 == null ? 0 : abstractC1554105w0.hashCode())) * 31;
        IRoomInteractionLifecycleObserver iRoomInteractionLifecycleObserver = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (iRoomInteractionLifecycleObserver == null ? 0 : iRoomInteractionLifecycleObserver.hashCode())) * 31;
        C1116204Ib c1116204Ib = this.LJIIIZ;
        return ((iHashCode4 + (c1116204Ib != null ? c1116204Ib.hashCode() : 0)) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "InitParams(dataCenter=" + this.LIZ + ", roomContext=" + this.LIZIZ + ", room=" + this.LIZJ + ", roomExtra=" + this.LIZLLL + ", liveMode=" + this.LJ + ", isNestedOutside=" + this.LJFF + ", isPortraitView=" + this.LJI + ", liveStatusListener=" + this.LJII + ", interactionObserver=" + this.LJIIIIZZ + ", liveRoomContext=" + this.LJIIIZ + ", roomLogger=" + this.LJIIJ + ')';
    }

    public C1568805yN(DataCenter dataCenter, RoomContext roomContext, Room room, EnterRoomExtra enterRoomExtra, LiveMode liveMode, boolean z, boolean z2, AbstractC1554105w0 abstractC1554105w0, C1184704dW c1184704dW, C1116204Ib c1116204Ib, C04MP roomLogger) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(roomLogger, "roomLogger");
        this.LIZ = dataCenter;
        this.LIZIZ = roomContext;
        this.LIZJ = room;
        this.LIZLLL = enterRoomExtra;
        this.LJ = liveMode;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = abstractC1554105w0;
        this.LJIIIIZZ = c1184704dW;
        this.LJIIIZ = c1116204Ib;
        this.LJIIJ = roomLogger;
    }
}
