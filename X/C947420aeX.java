package X;

import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947420aeX {
    public final Function0<Boolean> LIZ;
    public final Function0<LiveEndInfo> LIZIZ;
    public final Function1<? super Boolean, Unit> LIZJ;
    public final Function1<? super String, Unit> LIZLLL;
    public final Function1<? super ArrayList<String>, Unit> LJ;
    public final Function1<? super Map<String, String>, Unit> LJFF;
    public final ArrayList<InterfaceC949680aiB> LJI;
    public final Function1<? super InterfaceC774630UKc, Unit> LJII;
    public final String LJIIIIZZ;

    public C947420aeX(Function0 showXTabComp, Function0 liveEndInfo, InterfaceC947270aeI liveBaseService, Function1 handleShowDynamicCard, Function1 handleVipUpdateTitle, Function1 handleHideViews, Function1 handleSecurityVideoPlayParams, ArrayList arrayList, WeakReference liveEndService, Function1 ref, String roomServiceIdx) {
        Intrinsics.checkNotNullParameter(showXTabComp, "showXTabComp");
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(liveBaseService, "liveBaseService");
        Intrinsics.checkNotNullParameter(handleShowDynamicCard, "handleShowDynamicCard");
        Intrinsics.checkNotNullParameter(handleVipUpdateTitle, "handleVipUpdateTitle");
        Intrinsics.checkNotNullParameter(handleHideViews, "handleHideViews");
        Intrinsics.checkNotNullParameter(handleSecurityVideoPlayParams, "handleSecurityVideoPlayParams");
        Intrinsics.checkNotNullParameter(liveEndService, "liveEndService");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(roomServiceIdx, "roomServiceIdx");
        this.LIZ = showXTabComp;
        this.LIZIZ = liveEndInfo;
        this.LIZJ = handleShowDynamicCard;
        this.LIZLLL = handleVipUpdateTitle;
        this.LJ = handleHideViews;
        this.LJFF = handleSecurityVideoPlayParams;
        this.LJI = arrayList;
        this.LJII = ref;
        this.LJIIIIZZ = roomServiceIdx;
    }
}
