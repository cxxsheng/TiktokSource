package X;

import android.app.Activity;
import android.content.Intent;
import android.content.ServiceConnection;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import kotlin.Lazy;

/* renamed from: X.0jtw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302930jtw {
    public static InterfaceC460630Hv8 LIZ;

    public static void LIZIZ(Activity activity, String str) {
        Lazy lazy = ServiceCache.LIZ;
        IBaseBroadcastService iBaseBroadcastService = (IBaseBroadcastService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IBaseBroadcastService.class);
        if (iBaseBroadcastService == null) {
            try {
                LiveOuterService.LLLLLLIL().LJJIJLIJ();
                C819710Vyw.LIZ.LIZ();
                IBaseBroadcastService iBaseBroadcastService2 = (IBaseBroadcastService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IBaseBroadcastService.class);
                if (iBaseBroadcastService2 != null) {
                    iBaseBroadcastService2.startMultiProcessContinueBroadcastActivity(activity, str);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.multiprocess.MultiProcessActivityHelper", "restartMultiProcessInitLive", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("MultiprocessActivityHelper", e.toString());
                activity.finish();
                return;
            }
        }
        iBaseBroadcastService.startMultiProcessContinueBroadcastActivity(activity, str);
    }

    public static void LIZ(Activity activity, Intent intent, ServiceConnection serviceConnection) {
        if (serviceConnection != null) {
            CallbackContextCarrier.captureAndSet(serviceConnection);
        }
        if (!HeliosOptimize.shouldSkip(101401, activity)) {
            Object[] objArr = {intent, serviceConnection, 1};
            if (!HeliosOptimize.shouldSkip(101401, activity, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
                extraInfo.setHashTokenValue(1172457773);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(101401, "android/app/Activity", "bindService", activity, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                    return;
                }
            }
        }
        activity.bindService(intent, serviceConnection, 1);
    }
}
