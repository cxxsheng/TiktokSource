package X;

import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkcast.LinkScreenCastProfile;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LinkCastSettingConfig;
import java.util.Map;
import kotlin.Pair;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0CEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314530CEm {
    public static final Integer LIZLLL() {
        IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class);
        if (iMiddlewareBroadcastService != null) {
            return Integer.valueOf(iMiddlewareBroadcastService.getCastingType());
        }
        return null;
    }

    public static final boolean LJI() {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 7) {
            return true;
        }
        return false;
    }

    public static final boolean LJII() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || !iInteractService.isLinkCasting()) {
            return false;
        }
        return true;
    }

    public static final void LIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ = C309360Bxj.LJFF().LJ();
        if (interfaceC1162204ZtLJ != null && interfaceC1162204ZtLJ.getValue().booleanValue()) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ2 = C309360Bxj.LJFF().LJ();
            if (interfaceC1162204ZtLJ2 != null) {
                interfaceC1162204ZtLJ2.setValue(Boolean.FALSE);
            }
            ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).stopCast(0);
            C0CHC.LIZLLL(LinkScreenCastType.CAST_TYPE_MINI_APP, false, "force_stop_cast", true);
        }
    }

    public static final C1394005Qx LJ() {
        InterfaceC309910Byc interfaceC309910BycLIZ;
        C639220OvV c639220OvVH5;
        C639220OvV c639220OvVH52;
        C639220OvV c639220OvVH53;
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
        if ((interfaceC309910BycLIZ2 == null || (c639220OvVH53 = interfaceC309910BycLIZ2.h5()) == null || c639220OvVH53.LJIIL == null) && (interfaceC309910BycLIZ = C313420CAf.LIZ()) != null && (c639220OvVH5 = interfaceC309910BycLIZ.h5()) != null) {
            c639220OvVH5.LJIIL = new C1394005Qx();
        }
        InterfaceC309910Byc interfaceC309910BycLIZ3 = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ3 == null || (c639220OvVH52 = interfaceC309910BycLIZ3.h5()) == null) {
            return null;
        }
        return c639220OvVH52.LJIIL;
    }

    public static final void LJIIIZ() {
        Integer numLIZLLL;
        if (LJII() && (numLIZLLL = LIZLLL()) != null && numLIZLLL.intValue() == 2) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ = C309360Bxj.LJFF().LJ();
            if (interfaceC1162204ZtLJ != null) {
                interfaceC1162204ZtLJ.setValue(Boolean.TRUE);
            }
            ((IMiddlewareOpenPlatformAnchorService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAnchorService.class)).pauseLinkCastWhenSceneSwitched(0, new InterfaceC314650CEy() { // from class: X.0CEt
            });
        }
    }

    public static final int LIZIZ(Integer num) {
        int iLIZJ = LIZJ(num);
        if (iLIZJ == LinkScreenCastProfile.SCREEN_CAST_PROFILE_15FPS.ordinal() || iLIZJ != LinkScreenCastProfile.SCREEN_CAST_PROFILE_30FPS.ordinal()) {
            return 15;
        }
        return 30;
    }

    public static final int LIZJ(Integer num) {
        LinkCastSettingConfig linkCastSettingConfig;
        Map map = (Map) ((Map) C0Q6W.LLZZLLIL.getValue(null, C0Q6W.LIZ[229])).get(String.valueOf(num));
        if (map != null && (linkCastSettingConfig = (LinkCastSettingConfig) map.get("profile")) != null) {
            return linkCastSettingConfig.getPushProfile();
        }
        return LinkScreenCastProfile.SCREEN_CAST_PROFILE_15FPS.ordinal();
    }

    public static final void LJIIJ(int i) {
        Integer numLIZLLL;
        if (LJII() && (numLIZLLL = LIZLLL()) != null && numLIZLLL.intValue() == 2) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ = C309360Bxj.LJFF().LJ();
            if (interfaceC1162204ZtLJ != null) {
                interfaceC1162204ZtLJ.setValue(Boolean.TRUE);
            }
            ((IMiddlewareOpenPlatformAnchorService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAnchorService.class)).pauseLinkCastWhenSceneSwitched(i, new InterfaceC314650CEy() { // from class: X.0CEu
            });
        }
    }

    public static final void LJIIIIZZ(int i) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ = C309360Bxj.LJFF().LJ();
        if (interfaceC1162204ZtLJ != null && interfaceC1162204ZtLJ.getValue().booleanValue()) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ2 = C309360Bxj.LJFF().LJ();
            if (interfaceC1162204ZtLJ2 != null) {
                interfaceC1162204ZtLJ2.setValue(Boolean.FALSE);
            }
            if (i == 12 || i == 16 || i == 0 || i == 8) {
                ((IMiddlewareOpenPlatformAnchorService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAnchorService.class)).resumeLinkCastWhenSceneSwitched(new InterfaceC314650CEy() { // from class: X.0CEs
                });
            }
        }
    }

    public static final void LJFF(int i, boolean z) {
        Integer numLIZLLL;
        if (z && LJII() && (numLIZLLL = LIZLLL()) != null && numLIZLLL.intValue() == 2 && i > 0) {
            C1394005Qx c1394005QxLJIIJJI = LJIIJJI(i, 2);
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.Mc(c1394005QxLJIIJJI);
            }
        }
    }

    public static final C1394005Qx LJIIJJI(int i, int i2) {
        if (i2 != 1) {
            if (i2 != 2 || i == 1) {
                i = 2;
            }
        } else {
            i = 6;
        }
        Pair pair = new Pair(Double.valueOf(0.7638888888888888d), Double.valueOf(1.0d - ((((i - 1) + 1) * 0.1171875d) + 0.0875d)));
        Double d = (Double) pair.getFirst();
        Double d2 = (Double) pair.getSecond();
        C1394005Qx c1394005QxLJ = LJ();
        if (c1394005QxLJ != null) {
            c1394005QxLJ.LIZIZ = MathKt__MathJVMKt.roundToInt(C1621630sBy.LJJI() * 0.20833333333333334d);
            c1394005QxLJ.LIZJ = MathKt__MathJVMKt.roundToInt(C1621630sBy.LJIL() * 0.1171875d);
            c1394005QxLJ.LIZLLL = MathKt__MathJVMKt.roundToInt(d.doubleValue() * C1621630sBy.LJJI());
            c1394005QxLJ.LJ = MathKt__MathJVMKt.roundToInt(d2.doubleValue() * C1621630sBy.LJIL());
            c1394005QxLJ.LJFF = false;
            c1394005QxLJ.LIZ = true;
            return c1394005QxLJ;
        }
        return null;
    }
}
