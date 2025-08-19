package X;

import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947460aeb {
    public final Function0<LiveEndInfo> LIZ;
    public final Function0<C0B27> LIZIZ;
    public final InterfaceC947260aeH LIZJ;
    public final ArrayList<InterfaceC949680aiB> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function1<? super String, Unit> LJFF;
    public final Function1<? super InterfaceC774630UKc, Unit> LJI;
    public final String LJII;

    public C947460aeb(Function0<LiveEndInfo> liveEndInfo, Function0<C0B27> tabliveGuideData, InterfaceC947270aeI liveBaseService, InterfaceC947260aeH endLiveService, InterfaceC947430aeY endLiveInfo, ArrayList<InterfaceC949680aiB> arrayList, Function0<Unit> handleHideTabLive, Function1<? super String, Unit> handleXTabClick, Function1<? super InterfaceC774630UKc, Unit> ref, String roomServiceIdx) {
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(tabliveGuideData, "tabliveGuideData");
        Intrinsics.checkNotNullParameter(liveBaseService, "liveBaseService");
        Intrinsics.checkNotNullParameter(endLiveService, "endLiveService");
        Intrinsics.checkNotNullParameter(endLiveInfo, "endLiveInfo");
        Intrinsics.checkNotNullParameter(handleHideTabLive, "handleHideTabLive");
        Intrinsics.checkNotNullParameter(handleXTabClick, "handleXTabClick");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(roomServiceIdx, "roomServiceIdx");
        this.LIZ = liveEndInfo;
        this.LIZIZ = tabliveGuideData;
        this.LIZJ = endLiveService;
        this.LIZLLL = arrayList;
        this.LJ = handleHideTabLive;
        this.LJFF = handleXTabClick;
        this.LJI = ref;
        this.LJII = roomServiceIdx;
    }
}
