package X;

import android.app.Activity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934570aJo {
    public static C2260608mf LIZ;

    public static void LIZ() {
        C2260608mf c2260608mf = LIZ;
        if (c2260608mf != null) {
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService != null) {
                iLiveVideoFloatWindowService.removeVideoFloatManagerListener(c2260608mf);
            }
            LIZ = null;
        }
    }

    public static void LIZIZ(InnerContextEntity.InnerFloatExtra floatExtra) {
        Intrinsics.checkNotNullParameter(floatExtra, "floatExtra");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService == null || !iLiveVideoFloatWindowService.isFloatWindowShowing()) {
            HashMap<String, String> map = new HashMap<>();
            map.put("is_life", ProfileManager.VERSION);
            floatExtra.setMobParams(map);
            floatExtra.setBusinessLine(FloatWindowBusinessLine.Life);
            if (currentActivity != null) {
                LIZ();
                LIZ = new C2260608mf();
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService2 != null) {
                    iLiveVideoFloatWindowService2.addVideoFloatManagerListener(LIZ);
                }
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService3 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService3 != null) {
                    iLiveVideoFloatWindowService3.startShowFloat(currentActivity, floatExtra);
                }
            }
        }
    }

    public static void LIZJ(int i, String requestPage) {
        boolean zIsFloatWindowShowing;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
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
                LIZ = new C2260608mf();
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
