package X;

import android.app.Activity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340571Gcu {
    public static C2260708mg LIZ;

    public static void LIZ() {
        C2260708mg c2260708mg = LIZ;
        if (c2260708mg != null) {
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService != null) {
                iLiveVideoFloatWindowService.removeVideoFloatManagerListener(c2260708mg);
            }
            LIZ = null;
        }
    }

    public static void LIZIZ(int i, String requestPage) {
        boolean zIsFloatWindowShowing;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Activity currentActivity = LiveLifeSaaSUtil.LIZLLL().getCurrentActivity();
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            zIsFloatWindowShowing = iLiveVideoFloatWindowService.isFloatWindowShowing();
        } else {
            zIsFloatWindowShowing = false;
        }
        if (i == 1 && !zIsFloatWindowShowing) {
            InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
            HashMap<String, String> map = new HashMap<>();
            map.put("is_life", ProfileManager.VERSION);
            innerFloatExtra.setMobParams(map);
            innerFloatExtra.setRequestPage(requestPage);
            if (currentActivity != null) {
                LIZ();
                LIZ = new C2260708mg();
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService2 != null) {
                    iLiveVideoFloatWindowService2.addVideoFloatManagerListener(LIZ);
                }
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService3 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService3 != null) {
                    iLiveVideoFloatWindowService3.startShowFloatInNextLifecycle(currentActivity, innerFloatExtra);
                }
            }
        }
    }
}
