package X;

import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947450aea {
    public final int LIZ;
    public final Function0<? extends Room> LIZIZ;
    public final InterfaceC947430aeY LIZJ;
    public final InterfaceC947270aeI LIZLLL;
    public final InterfaceC947210aeC LJ;
    public final Function0<Boolean> LJFF;
    public final InterfaceC947260aeH LJI;
    public final Function0<LiveEndInfo> LJII;
    public final String LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;

    public C947450aea(int i, Function0<? extends Room> room, InterfaceC947430aeY endLiveInfo, InterfaceC947270aeI liveBaseService, InterfaceC947210aeC liveBaseInfo, Function0<Boolean> isPaidRoom, InterfaceC947260aeH endLiveService, Function0<LiveEndInfo> liveEndInfo, String roomServiceIdx, Function0<Boolean> liveTabGuideHide) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(endLiveInfo, "endLiveInfo");
        Intrinsics.checkNotNullParameter(liveBaseService, "liveBaseService");
        Intrinsics.checkNotNullParameter(liveBaseInfo, "liveBaseInfo");
        Intrinsics.checkNotNullParameter(isPaidRoom, "isPaidRoom");
        Intrinsics.checkNotNullParameter(endLiveService, "endLiveService");
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(roomServiceIdx, "roomServiceIdx");
        Intrinsics.checkNotNullParameter(liveTabGuideHide, "liveTabGuideHide");
        this.LIZ = i;
        this.LIZIZ = room;
        this.LIZJ = endLiveInfo;
        this.LIZLLL = liveBaseService;
        this.LJ = liveBaseInfo;
        this.LJFF = isPaidRoom;
        this.LJI = endLiveService;
        this.LJII = liveEndInfo;
        this.LJIIIIZZ = roomServiceIdx;
        this.LJIIIZ = liveTabGuideHide;
    }
}
