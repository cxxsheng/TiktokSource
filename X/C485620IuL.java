package X;

import Y.ARunnableS15S2000000_11;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C485620IuL {
    public static final Map<Class<? extends IpcInterface>, WeakReference<? extends IpcInterface>> LIZ = new ConcurrentHashMap();
    public static List<String> LIZIZ;

    public static MainCustomIpcProvider LIZLLL() {
        return (MainCustomIpcProvider) LJFF(MainCustomIpcProvider.class);
    }

    public static String LIZIZ() {
        try {
            return LIZLLL().getLoginCookie();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.hos6", "glogcoo", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getLoginCookie ipc error", e);
            return null;
        }
    }

    public static void LIZJ() {
        try {
            LIZLLL().getXTTToken();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.hos6", "glogxtttok", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getLoginXTTToken ipc error", e);
        }
    }

    public static JSONObject LJ() {
        try {
            String netCommonParams = LIZLLL().getNetCommonParams();
            if (TextUtils.isEmpty(netCommonParams)) {
                return null;
            }
            try {
                return new JSONObject(netCommonParams);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.hos6", "gnet1comp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        } catch (IpcException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.min1.pro3.hos6", "gnet1comp", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getNetCommonParams ipc fail", e2);
            return null;
        }
    }

    public static Bundle LJI() {
        Bundle userInfo = null;
        try {
            userInfo = LIZLLL().getUserInfo(null);
            return userInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.pro3.hos6", "gusi", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getUserInfo ipc fail", th);
            return userInfo;
        }
    }

    public static void LJIIIZ(long j) {
        Runnable runnable = new Runnable() { // from class: X.0IuM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpLogger.i("HostProcessBridge", "preloadGameEnv start");
                C485620IuL.LIZLLL().preloadGameEnv();
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.delayedMillis(j);
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static <T extends IpcInterface> T LJFF(Class<T> cls) {
        Map<Class<? extends IpcInterface>, WeakReference<? extends IpcInterface>> map = LIZ;
        synchronized (map) {
            WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) map).get(cls);
            if (weakReference != null && weakReference.get() != null) {
                return (T) weakReference.get();
            }
            T t2 = (T) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(cls);
            ((ConcurrentHashMap) map).put(cls, new WeakReference(t2));
            return t2;
        }
    }

    public static void LIZ(Activity activity, final String str) {
        final String className;
        if (activity.getComponentName() != null) {
            className = activity.getComponentName().getClassName();
        } else {
            className = null;
        }
        final int iHashCode = activity.hashCode();
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IuN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C485620IuL.LIZLLL().callHostLifecycleAction(str, className, iHashCode);
            }
        });
    }

    public static void LJII(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        BdpPoolUtils.postEventTask(new ARunnableS15S2000000_11(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 1));
    }

    public static void LJIIIIZZ(final GameAppInfo gameAppInfo, final Integer num, final String str, final String str2, final boolean z) {
        if (gameAppInfo == null) {
            AppBrandLogger.e("HostProcessBridge", "onMiniAppLifeCycleChange appInfo == null");
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IuK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("isGame", z);
                        jSONObject.put("miniAppId", gameAppInfo.getAppId());
                        jSONObject.put("miniAppIcon", gameAppInfo.getIcon());
                        jSONObject.put("miniAppName", gameAppInfo.getAppName());
                        jSONObject.put("miniAppType", gameAppInfo.getType());
                        jSONObject.put("miniAppLaunchFrom", gameAppInfo.getLaunchFrom());
                        jSONObject.put("miniAppScene", gameAppInfo.getScene());
                        jSONObject.put("miniAppSubScene", gameAppInfo.getSubScene());
                        jSONObject.put("shareTicket", gameAppInfo.getShareTicket());
                        jSONObject.put("ttId", gameAppInfo.getTtId());
                        jSONObject.put("miniAppOrientation", num);
                        jSONObject.put("miniAppStopReason", str2);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.HostProcessBridge$7", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.e("HostProcessBridge", e);
                    }
                    C485620IuL.LIZLLL().onMiniAppLifeCycleChange(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            });
        }
    }
}
