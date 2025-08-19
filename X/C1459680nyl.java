package X;

import android.content.Context;
import android.graphics.Rect;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459680nyl {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String appId, C1HIP c1hip) {
        List<String> runningPluginIds;
        Intrinsics.checkNotNullParameter(appId, "appId");
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null && (runningPluginIds = iInteractPluginService.getRunningPluginIds()) != null && runningPluginIds.contains(appId)) {
            return false;
        }
        c1hip.LIZ(C1459980nzF.LIZ(170303, 170303, "F", "live card is not create"));
        return true;
    }

    public static boolean LIZ(int i, int i2, Context context) {
        Rect rect;
        Intrinsics.checkNotNullParameter(context, "context");
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService == null || (rect = iInteractPluginService.getCardViewMaxRect()) == null) {
            rect = new Rect(0, 0, 0, 0);
        }
        int iWidth = (int) ((rect.width() / context.getResources().getDisplayMetrics().density) + 0.5f);
        int iHeight = (int) ((rect.height() / context.getResources().getDisplayMetrics().density) + 0.5f);
        if (iWidth >= i - 1 && iHeight >= i2 - 1 && i >= 0 && i2 >= 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String appId, C1HIP c1hip, int i, int i2, String errMsg) {
        List<String> runningPluginIds;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null && (runningPluginIds = iInteractPluginService.getRunningPluginIds()) != null && runningPluginIds.contains(appId)) {
            return false;
        }
        c1hip.LIZ(C1459980nzF.LIZ(i, i2, "D", errMsg));
        return true;
    }
}
