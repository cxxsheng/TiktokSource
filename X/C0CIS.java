package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.floatview.inner.VideoWatchingInnerFloatWindowManager;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0CIS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CIS {
    public static final List<C0CIS> LIZLLL;
    public final IInnerFloatWindowManager LIZ;
    public final IInnerFloatWindowSceneInterceptor LIZIZ;
    public final int LIZJ;

    static {
        LinkmicApplyFloatWindowManager linkmicApplyFloatWindowManagerLIZ;
        LinkmicApplyFloatWindowManager linkmicApplyFloatWindowManagerLIZ2;
        LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManagerLIZ;
        LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManagerLIZ2;
        C0CIS[] c0cisArr = new C0CIS[3];
        Lazy<VideoWatchingInnerFloatWindowManager> lazy = VideoWatchingInnerFloatWindowManager.p;
        VideoWatchingInnerFloatWindowManager value = lazy.getValue();
        LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManager = null;
        if (!(value instanceof IInnerFloatWindowManager)) {
            value = null;
        }
        VideoWatchingInnerFloatWindowManager value2 = lazy.getValue();
        if (!(value2 instanceof IInnerFloatWindowSceneInterceptor)) {
            value2 = null;
        }
        c0cisArr[0] = new C0CIS(value, value2, 0);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.getInteractFloatWindowService() != null) {
            C315470CIc c315470CIc = LinkmicApplyFloatWindowManager.y;
            linkmicApplyFloatWindowManagerLIZ = C271020Acz.LIZ();
        } else {
            linkmicApplyFloatWindowManagerLIZ = null;
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && iInteractService2.getInteractFloatWindowService() != null) {
            C315470CIc c315470CIc2 = LinkmicApplyFloatWindowManager.y;
            linkmicApplyFloatWindowManagerLIZ2 = C271020Acz.LIZ();
        } else {
            linkmicApplyFloatWindowManagerLIZ2 = null;
        }
        if (!(linkmicApplyFloatWindowManagerLIZ2 instanceof IInnerFloatWindowSceneInterceptor)) {
            linkmicApplyFloatWindowManagerLIZ2 = null;
        }
        c0cisArr[1] = new C0CIS(linkmicApplyFloatWindowManagerLIZ, linkmicApplyFloatWindowManagerLIZ2, 1);
        IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService3 != null && iInteractService3.getInteractFloatWindowService() != null) {
            String str = LinkmicOnlineFloatWindowManager.W;
            linkmicOnlineFloatWindowManagerLIZ = C04OI.LIZ();
        } else {
            linkmicOnlineFloatWindowManagerLIZ = null;
        }
        IInteractService iInteractService4 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService4 != null && iInteractService4.getInteractFloatWindowService() != null) {
            String str2 = LinkmicOnlineFloatWindowManager.W;
            linkmicOnlineFloatWindowManagerLIZ2 = C04OI.LIZ();
        } else {
            linkmicOnlineFloatWindowManagerLIZ2 = null;
        }
        if (linkmicOnlineFloatWindowManagerLIZ2 instanceof IInnerFloatWindowSceneInterceptor) {
            linkmicOnlineFloatWindowManager = linkmicOnlineFloatWindowManagerLIZ2;
        }
        c0cisArr[2] = new C0CIS(linkmicOnlineFloatWindowManagerLIZ, linkmicOnlineFloatWindowManager, 2);
        LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(c0cisArr);
    }

    public C0CIS(IInnerFloatWindowManager iInnerFloatWindowManager, IInnerFloatWindowSceneInterceptor iInnerFloatWindowSceneInterceptor, int i) {
        this.LIZ = iInnerFloatWindowManager;
        this.LIZIZ = iInnerFloatWindowSceneInterceptor;
        this.LIZJ = i;
    }
}
