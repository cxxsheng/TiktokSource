package X;

import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.salamander.endlive.ShowRecommendHeight;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947490aee {
    public final C947180ae9 LIZ;
    public final Function0<LiveEndInfo> LIZIZ;
    public final InterfaceC947430aeY LIZJ;
    public final InterfaceC947270aeI LIZLLL;
    public final InterfaceC947210aeC LJ;
    public final InterfaceC947260aeH LJFF;
    public final Function0<Boolean> LJI;
    public final Function0<? extends ShowRecommendHeight> LJII;
    public final Function1<? super Double, Unit> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Function0<Double> LJIIJ;
    public final Function0<Boolean> LJIIJJI;
    public final String LJIIL;
    public final Function0<Boolean> LJIILIIL;

    public C947490aee(C947180ae9 logService, Function0<LiveEndInfo> liveEndInfo, InterfaceC947430aeY endLiveInfo, InterfaceC947270aeI liveBaseService, InterfaceC947210aeC liveBaseInfo, InterfaceC947260aeH endLiveService, Function0<Boolean> isPaidRoom, Function0<? extends ShowRecommendHeight> showRecommendHeight, Function1<? super Double, Unit> handleRecommendHeight, boolean z, Function0<Double> excessHeight, Function0<Boolean> useIosScroll, String roomServiceIdx, Function0<Boolean> liveTabGuideHide) {
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(endLiveInfo, "endLiveInfo");
        Intrinsics.checkNotNullParameter(liveBaseService, "liveBaseService");
        Intrinsics.checkNotNullParameter(liveBaseInfo, "liveBaseInfo");
        Intrinsics.checkNotNullParameter(endLiveService, "endLiveService");
        Intrinsics.checkNotNullParameter(isPaidRoom, "isPaidRoom");
        Intrinsics.checkNotNullParameter(showRecommendHeight, "showRecommendHeight");
        Intrinsics.checkNotNullParameter(handleRecommendHeight, "handleRecommendHeight");
        Intrinsics.checkNotNullParameter(excessHeight, "excessHeight");
        Intrinsics.checkNotNullParameter(useIosScroll, "useIosScroll");
        Intrinsics.checkNotNullParameter(roomServiceIdx, "roomServiceIdx");
        Intrinsics.checkNotNullParameter(liveTabGuideHide, "liveTabGuideHide");
        this.LIZ = logService;
        this.LIZIZ = liveEndInfo;
        this.LIZJ = endLiveInfo;
        this.LIZLLL = liveBaseService;
        this.LJ = liveBaseInfo;
        this.LJFF = endLiveService;
        this.LJI = isPaidRoom;
        this.LJII = showRecommendHeight;
        this.LJIIIIZZ = handleRecommendHeight;
        this.LJIIIZ = z;
        this.LJIIJ = excessHeight;
        this.LJIIJJI = useIosScroll;
        this.LJIIL = roomServiceIdx;
        this.LJIILIIL = liveTabGuideHide;
    }
}
