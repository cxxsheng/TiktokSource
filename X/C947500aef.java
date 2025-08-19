package X;

import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947500aef {
    public final Function0<? extends ArrayList<Room>> LIZ;
    public final Function0<LiveEndInfo> LIZIZ;
    public final InterfaceC947430aeY LIZJ;
    public final InterfaceC947270aeI LIZLLL;
    public final InterfaceC947210aeC LJ;
    public final InterfaceC947260aeH LJFF;
    public final Function0<Boolean> LJI;
    public final boolean LJII;
    public final double LJIIIIZZ;
    public final double LJIIIZ;
    public final String LJIIJ;
    public final Function0<Boolean> LJIIJJI;

    public C947500aef(Function0<? extends ArrayList<Room>> recommendRooms, Function0<LiveEndInfo> liveEndInfo, InterfaceC947430aeY endLiveInfo, InterfaceC947270aeI liveBaseService, InterfaceC947210aeC liveBaseInfo, InterfaceC947260aeH endLiveService, Function0<Boolean> isPaidRoom, boolean z, double d, double d2, String roomServiceIdx, Function0<Boolean> liveTabGuideHide) {
        Intrinsics.checkNotNullParameter(recommendRooms, "recommendRooms");
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(endLiveInfo, "endLiveInfo");
        Intrinsics.checkNotNullParameter(liveBaseService, "liveBaseService");
        Intrinsics.checkNotNullParameter(liveBaseInfo, "liveBaseInfo");
        Intrinsics.checkNotNullParameter(endLiveService, "endLiveService");
        Intrinsics.checkNotNullParameter(isPaidRoom, "isPaidRoom");
        Intrinsics.checkNotNullParameter(roomServiceIdx, "roomServiceIdx");
        Intrinsics.checkNotNullParameter(liveTabGuideHide, "liveTabGuideHide");
        this.LIZ = recommendRooms;
        this.LIZIZ = liveEndInfo;
        this.LIZJ = endLiveInfo;
        this.LIZLLL = liveBaseService;
        this.LJ = liveBaseInfo;
        this.LJFF = endLiveService;
        this.LJI = isPaidRoom;
        this.LJII = z;
        this.LJIIIIZZ = d;
        this.LJIIIZ = d2;
        this.LJIIJ = roomServiceIdx;
        this.LJIIJJI = liveTabGuideHide;
    }
}
