package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1569305yS {
    public final DataCenter LIZ;
    public final RoomContext LIZIZ;
    public final Room LIZJ;
    public final EnterRoomExtra LIZLLL;
    public final LiveMode LJ;
    public final InterfaceC639450Ovs LJFF;
    public final InterfaceC316240CLb LJI;
    public final AbstractC1554105w0 LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1569305yS)) {
            return false;
        }
        C1569305yS c1569305yS = (C1569305yS) obj;
        return Intrinsics.areEqual(this.LIZ, c1569305yS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1569305yS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1569305yS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1569305yS.LIZLLL) && this.LJ == c1569305yS.LJ && Intrinsics.areEqual(this.LJFF, c1569305yS.LJFF) && Intrinsics.areEqual(this.LJI, c1569305yS.LJI) && Intrinsics.areEqual(this.LJII, c1569305yS.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        EnterRoomExtra enterRoomExtra = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (enterRoomExtra == null ? 0 : enterRoomExtra.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LJFF;
        int iHashCode3 = (iHashCode2 + (interfaceC639450Ovs == null ? 0 : interfaceC639450Ovs.hashCode())) * 31;
        InterfaceC316240CLb interfaceC316240CLb = this.LJI;
        int iHashCode4 = (iHashCode3 + (interfaceC316240CLb == null ? 0 : interfaceC316240CLb.hashCode())) * 31;
        AbstractC1554105w0 abstractC1554105w0 = this.LJII;
        return iHashCode4 + (abstractC1554105w0 != null ? abstractC1554105w0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitParams(dataCenter=");
        sb.append(this.LIZ);
        sb.append(", roomContext=");
        sb.append(this.LIZIZ);
        sb.append(", room=");
        sb.append(this.LIZJ);
        sb.append(", roomExtra=");
        sb.append(this.LIZLLL);
        sb.append(", liveMode=");
        sb.append(this.LJ);
        sb.append(", liveStream=");
        sb.append(this.LJFF);
        sb.append(", videoClientFactory=");
        sb.append(this.LJI);
        sb.append(", liveStatusListener=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1569305yS(DataCenter dataCenter, RoomContext roomContext, Room room, LiveMode liveMode, InterfaceC639450Ovs interfaceC639450Ovs, InterfaceC316240CLb interfaceC316240CLb, AbstractC1554105w0 abstractC1554105w0) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        this.LIZ = dataCenter;
        this.LIZIZ = roomContext;
        this.LIZJ = room;
        this.LIZLLL = null;
        this.LJ = liveMode;
        this.LJFF = interfaceC639450Ovs;
        this.LJI = interfaceC316240CLb;
        this.LJII = abstractC1554105w0;
    }
}
