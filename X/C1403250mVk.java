package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403250mVk {
    public final void LJIIIZ(InterfaceC1403230mVi pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        pageContext.LJIILIIL().FL(null);
    }

    public final InterfaceC1402950mVG LIZ(InterfaceC1403230mVi pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        ActivityResultCaller activityResultCallerLIZLLL = LIZLLL(pageContext, MomentPageFloorFloorType.AGGREGATION);
        if (activityResultCallerLIZLLL instanceof InterfaceC1402950mVG) {
            return (InterfaceC1402950mVG) activityResultCallerLIZLLL;
        }
        return null;
    }

    public final IMomentCameraFragment LIZIZ(InterfaceC1403230mVi pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        ActivityResultCaller activityResultCallerLIZLLL = LIZLLL(pageContext, MomentPageFloorFloorType.CAMERA);
        if (activityResultCallerLIZLLL instanceof IMomentCameraFragment) {
            return (IMomentCameraFragment) activityResultCallerLIZLLL;
        }
        return null;
    }

    public final InterfaceC1403340mVt LIZJ(InterfaceC1403230mVi pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        ActivityResultCaller activityResultCallerLIZLLL = LIZLLL(pageContext, MomentPageFloorFloorType.FEED);
        if (activityResultCallerLIZLLL instanceof InterfaceC1403340mVt) {
            return (InterfaceC1403340mVt) activityResultCallerLIZLLL;
        }
        return null;
    }

    public final boolean LJ(InterfaceC1403230mVi pageContext) {
        MomentPageFloorFloorType momentPageFloorFloorTypeLIZIZ;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        InterfaceC1403590mWI interfaceC1403590mWISL0 = pageContext.LJIILIIL().sL0();
        if (interfaceC1403590mWISL0 != null) {
            momentPageFloorFloorTypeLIZIZ = interfaceC1403590mWISL0.LIZIZ();
        } else {
            momentPageFloorFloorTypeLIZIZ = null;
        }
        if (momentPageFloorFloorTypeLIZIZ == MomentPageFloorFloorType.AGGREGATION) {
            return true;
        }
        return false;
    }

    public final boolean LJFF(InterfaceC1403230mVi pageContext) {
        MomentPageFloorFloorType momentPageFloorFloorTypeLIZIZ;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        InterfaceC1403590mWI interfaceC1403590mWISL0 = pageContext.LJIILIIL().sL0();
        if (interfaceC1403590mWISL0 != null) {
            momentPageFloorFloorTypeLIZIZ = interfaceC1403590mWISL0.LIZIZ();
        } else {
            momentPageFloorFloorTypeLIZIZ = null;
        }
        if (momentPageFloorFloorTypeLIZIZ == MomentPageFloorFloorType.CAMERA) {
            return true;
        }
        return false;
    }

    public final boolean LJI(InterfaceC1403230mVi pageContext) {
        MomentPageFloorFloorType momentPageFloorFloorTypeLIZIZ;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        InterfaceC1403590mWI interfaceC1403590mWIBs = pageContext.LJIILIIL().bs(IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR);
        if (interfaceC1403590mWIBs != null) {
            momentPageFloorFloorTypeLIZIZ = interfaceC1403590mWIBs.LIZIZ();
        } else {
            momentPageFloorFloorTypeLIZIZ = null;
        }
        if (momentPageFloorFloorTypeLIZIZ == MomentPageFloorFloorType.FEED) {
            return true;
        }
        return false;
    }

    public final void LJII(InterfaceC1403230mVi pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        C1403290mVo c1403290mVo = new C1403290mVo(pageContext);
        pageContext.LJIILIIL().sp(IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR, c1403290mVo.LIZIZ(MomentPageFloorFloorType.AGGREGATION), true);
    }

    public final Fragment LIZLLL(InterfaceC1403230mVi pageContext, MomentPageFloorFloorType floorType) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(floorType, "floorType");
        InterfaceC1403590mWI interfaceC1403590mWINi1 = pageContext.LJIILIIL().Ni1(floorType);
        if (interfaceC1403590mWINi1 != null) {
            return interfaceC1403590mWINi1.getFragment();
        }
        return null;
    }

    public final void LJIIIIZZ(InterfaceC1403230mVi pageContext, boolean z) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        C1403290mVo c1403290mVo = new C1403290mVo(pageContext);
        pageContext.LJIILIIL().sp(IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR, c1403290mVo.LIZIZ(MomentPageFloorFloorType.FEED), z);
    }
}
