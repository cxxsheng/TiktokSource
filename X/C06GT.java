package X;

import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.06GT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06GT {
    public static boolean LIZ(boolean z) {
        boolean z2;
        InterfaceC1620900sAn sceneState;
        if (z) {
            return true;
        }
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpMiddlewareService != null && (sceneState = iLiveExpMiddlewareService.getSceneState(null, C1611140rv3.LJ)) != null && sceneState.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        return !z2;
    }
}
