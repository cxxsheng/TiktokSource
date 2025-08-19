package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import com.ss.android.ugc.aweme.playlet.service.PlayletCinemaServiceImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uFN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700620uFN {
    public static final /* synthetic */ C1700620uFN LIZ = new C1700620uFN();

    @JvmStatic
    public static IPlayletCinemaService LIZ() {
        IPlayletCinemaService iPlayletCinemaServiceLJIJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletCinemaService.class, false);
        if (serviceFromMap != null) {
            iPlayletCinemaServiceLJIJI = (IPlayletCinemaService) serviceFromMap;
        } else {
            iPlayletCinemaServiceLJIJI = PlayletCinemaServiceImpl.LJIJI();
        }
        Intrinsics.checkNotNullExpressionValue(iPlayletCinemaServiceLJIJI, "getService(...)");
        return iPlayletCinemaServiceLJIJI;
    }
}
