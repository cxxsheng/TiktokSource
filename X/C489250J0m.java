package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.BdpMenuService;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489250J0m implements BdpMenuService {
    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuService
    public final List<BdpMenuItem<BdpAppContext>> createMenuItems(BdpAppContext appContext, MenuItemStyle style, List<BdpMenuItem<BdpAppContext>> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(style, "style");
        ArrayList arrayList = new ArrayList();
        if (!((MiniGameLiveCastService) appContext.getService(MiniGameLiveCastService.class)).isLiveAnchor() && !((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            z = false;
        } else {
            z = true;
        }
        if (!C491400J8t.LIZJ(appContext, UGCMonitor.TYPE_VIDEO) && !z) {
            arrayList.add(new C489240J0l(appContext, style));
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuService
    public final List createMenuItems(BdpAppContext appContext, MenuItemStyle style, List list, Boolean bool) {
        boolean z;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(style, "style");
        ArrayList arrayList = new ArrayList();
        if (!((MiniGameLiveCastService) appContext.getService(MiniGameLiveCastService.class)).isLiveAnchor() && !((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            z = false;
        } else {
            z = true;
        }
        if (!C491400J8t.LIZJ(appContext, UGCMonitor.TYPE_VIDEO) && !z) {
            arrayList.add(new C489240J0l(appContext, style, zBooleanValue));
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }
}
