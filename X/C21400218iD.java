package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.CouponFetcherService;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.service.ICommercializeService;
import com.ss.android.ugc.aweme.commercialize.service.ICouponFetcherService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.TrueViewPlayRecorder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18iD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21400218iD {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final InterfaceC1331650keG LIZ() {
        LJFF().LJI();
        return C21431218nD.LIZ;
    }

    @JvmStatic
    public static final IAdLogService LIZIZ() {
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Intrinsics.checkNotNullExpressionValue(iAdLogServiceLJI, "getService(...)");
        return iAdLogServiceLJI;
    }

    @JvmStatic
    public static final InterfaceC877590YOc LIZJ() {
        LJFF().LJII();
        return C1554350qRS.LIZ;
    }

    @JvmStatic
    public static final IAdRouterTaskFactoryService LIZLLL() {
        return LJFF().LJIIIIZZ();
    }

    @JvmStatic
    public static final InterfaceC1079360e5L LJ() {
        return LJFF().LIZIZ();
    }

    public static ICommercializeService LJFF() {
        ICommercializeService iCommercializeServiceLJIIL = CommercializeServiceImpl.LJIIL();
        Intrinsics.checkNotNullExpressionValue(iCommercializeServiceLJIIL, "getService(...)");
        return iCommercializeServiceLJIIL;
    }

    public static C0YUB LJII() {
        return LJFF().LIZJ();
    }

    @JvmStatic
    public static final ISendTrackService LJIIIIZZ() {
        return LJFF().LJIIIZ();
    }

    @JvmStatic
    public static final InterfaceC21400418iF LJIIIZ() {
        LJFF().LIZLLL();
        return TrueViewPlayRecorder.LIZ;
    }

    @JvmStatic
    public static final ICouponFetcherService LJI() {
        ICouponFetcherService iCouponFetcherServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICouponFetcherService.class, false);
        if (serviceFromMap != null) {
            iCouponFetcherServiceLIZJ = (ICouponFetcherService) serviceFromMap;
        } else {
            iCouponFetcherServiceLIZJ = CouponFetcherService.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(iCouponFetcherServiceLIZJ, "getService(...)");
        return iCouponFetcherServiceLIZJ;
    }
}
