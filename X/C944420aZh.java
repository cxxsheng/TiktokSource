package X;

import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0aZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944420aZh {
    public static boolean LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        ILiveExpMiddlewareService iLiveExpMiddlewareService;
        InterfaceC1620900sAn sceneState;
        if (LIZ || (iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class)) == null || (sceneState = iLiveExpMiddlewareService.getSceneState(null, C1611160rv5.LJ)) == null || !sceneState.LIZ()) {
            return false;
        }
        return true;
    }
}
