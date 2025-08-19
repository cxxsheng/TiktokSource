package X;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.IBDAccountCallback;
import com.bytedance.applog.compress.CompressManager;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.applog.params.CommonParamsWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.AppContext;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.ApplogServiceImpl;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.common.applog.GlobalEventCallback;
import com.ss.android.common.applog.LogReaper;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.deviceregister.DeviceCategory;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21649719hM implements InterfaceC21649519hK {
    public SharedPreferences LIZ;
    public int LIZIZ;
    public final C21652619hp LIZJ = new C0H2N<CommonParamsWrapper>() { // from class: X.19hp
        @Override // X.C0H2N
        public final CommonParamsWrapper LIZ(Object[] objArr) {
            return new CommonParamsWrapper("old_applog");
        }
    };

    @Override // X.InterfaceC21649519hK
    public final void LJIILL(int i) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIJI(long j) {
    }

    @Override // X.InterfaceC21649519hK
    public final C0IC3 LJIIZILJ() {
        return AppLog.logCompressor;
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJJLIIJ() {
        return AppLog.sBatchEventFlushEnabled;
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJJLJLI() {
        return AppLog.sGroupPriorityEnable;
    }

    @Override // X.InterfaceC21649519hK
    public final String LJLJL() {
        return AppLog.sUserUniqueId;
    }

    @Override // X.InterfaceC21649519hK
    public final InterfaceC21652419hn LJLJLJ() {
        return AppLog.sIHeaderCustomTimelyCallback;
    }

    @Override // X.InterfaceC21649519hK
    public final String getSessionKey() {
        return AppLog.sSessionKey;
    }

    @Override // X.InterfaceC21649519hK
    public final String LJJLIIIJ() {
        return DeviceRegisterManager.getAppVersionMinor();
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLL() {
        boolean z = AppLog.lazyLoadEventSampling;
        DeviceRegisterManager.setCustomMonitor(null);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLLL() {
        AppLog.sAppCount++;
    }

    @Override // X.InterfaceC21649519hK
    public final void onAppQuit() {
        AppLog.sFetchActiveTime = 0L;
    }

    @Override // X.InterfaceC21649519hK
    public final int LJIJ() {
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            return appLog.mHttpMonitorPort;
        }
        return 0;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIIZ() {
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            appLog.enqueue(new C21650919hY(AppLog.ActionQueueType.INIT_PRIORITY));
        }
    }

    @Override // X.InterfaceC21649519hK
    public final synchronized JSONObject LJJJJI() {
        return C12ZC.LJFF(AppLog.sHeaderCopy);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJLZIJ() {
        AppLog appLog;
        if (!AppLog.sStopped && (appLog = AppLog.sInstance) != null) {
            appLog.incImageSuccessCount();
        }
    }

    @Override // X.InterfaceC21649519hK
    public final int LJJLIIIJJI() {
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences == null) {
            return 0;
        }
        return sharedPreferences.getInt("content_encode_method", 0);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJLJLI() {
        AppLog appLog;
        if (!AppLog.sStopped && (appLog = AppLog.sInstance) != null) {
            appLog.incImageFailureCount();
        }
    }

    @Override // X.InterfaceC21649519hK
    public final long LJJLJ() {
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            return appLog.doGetLastActivteTime();
        }
        return 0L;
    }

    @Override // X.InterfaceC21649519hK
    public final String LJLJI() {
        if (AppLog.sInstance != null) {
            return DeviceRegisterManager.getClientUDID();
        }
        return null;
    }

    @Override // X.InterfaceC21649519hK
    public final JSONObject LJLJJL() {
        LogReaper logReaper;
        AppLog appLog = AppLog.sInstance;
        if (appLog != null && (logReaper = appLog.mLogReaper) != null) {
            return logReaper.G;
        }
        return null;
    }

    @Override // X.InterfaceC21649519hK
    public final String getCurrentSessionId() {
        C21650819hX c21650819hX;
        AppLog appLog = AppLog.sInstance;
        if (appLog != null && (c21650819hX = appLog.mSession) != null) {
            return c21650819hX.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC21649519hK
    public final String getInstallId() {
        if (AppLog.sInstance != null) {
            return DeviceRegisterManager.getInstallId();
        }
        return null;
    }

    @Override // X.InterfaceC21649519hK
    public final String getServerDeviceId() {
        if (AppLog.sInstance != null) {
            return DeviceRegisterManager.getDeviceId();
        }
        return null;
    }

    @Override // X.InterfaceC21649519hK
    public final String getSubChannel() {
        AppContext appContext = C466210I9w.LIZIZ;
        if (appContext != null) {
            return appContext.getSubChannel();
        }
        return "";
    }

    @Override // X.InterfaceC21649519hK
    public final String getUserId() {
        return String.valueOf(AppLog.sUserId.get());
    }

    @Override // X.InterfaceC21649519hK
    public final void LIZIZ() {
        synchronized (AppLog.sLock) {
            if (AppLog.sStopped) {
                return;
            }
            AppLog.sStopped = true;
            if (AppLog.sInstance != null) {
                AppLog.sInstance.stop();
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJILLIZJL() {
        AppLog appLog = AppLog.sInstance;
        if (appLog != null && appLog.mContext != null) {
            String serverDeviceId = getServerDeviceId();
            int appId = AppLog.getAppId();
            String strUSER_PROFILE_URL = AppLog.USER_PROFILE_URL();
            if (!TextUtils.isEmpty(serverDeviceId) && appId != 0) {
                TextUtils.isEmpty(strUSER_PROFILE_URL);
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void flush() {
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            appLog.enqueue(new C21650919hY(AppLog.ActionQueueType.FLUSH_EVENT));
        }
        C20469114wQ c20469114wQ = C21657319ia.LIZ;
        c20469114wQ.LJ(StatsCountKeys.FLUSH_COUNT, 1);
        if (this.LIZIZ <= 0) {
            c20469114wQ.LIZIZ();
        }
    }

    @Override // X.InterfaceC21649519hK
    public final InterfaceC1152100fyf getCommonParams() {
        if (AppLog.sCommonParamsEnabled) {
            return LIZIZ(new Object[0]);
        }
        return C21674219lJ.LIZ;
    }

    @Override // X.InterfaceC21649519hK
    public final String LJLIIIL() {
        InterfaceC1270690j3w interfaceC1270690j3w = AppLog.sIAbSdkVersion;
        if (interfaceC1270690j3w != null) {
            long jLongValue = AppLog.sUserId.get();
            IBDAccountCallback iBDAccountCallback = AppLog.sIBDAccountCallback;
            if (iBDAccountCallback != null) {
                jLongValue = ((Long) iBDAccountCallback.getOdinUserInfo().second).longValue();
            }
            return ((C1270710j3y) interfaceC1270690j3w).LIZ(String.valueOf(jLongValue));
        }
        return AppLog.sAbSDKVersion;
    }

    @Override // X.InterfaceC21649519hK
    public final String LJJJJLL() {
        LogReaper logReaper;
        JSONObject jSONObject;
        AppLog appLog = AppLog.sInstance;
        if (appLog == null || (logReaper = appLog.mLogReaper) == null) {
            return null;
        }
        synchronized (logReaper) {
            try {
                jSONObject = new JSONObject();
                synchronized (logReaper) {
                    C466210I9w.LIZ(logReaper.w, jSONObject);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.log2", "getHeaderCopyJsonString", "java/lang/Throwable", ProfileManager.VERSION);
                C21657319ia.LIZ.LJIIJJI("getHeaderCopyJsonString error", th, true);
                return null;
            }
        }
        InterfaceC21652419hn iHeaderCustomTimelyCallback = AppLog.getIHeaderCustomTimelyCallback();
        if (iHeaderCustomTimelyCallback != null) {
            iHeaderCustomTimelyCallback.LIZ(jSONObject);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // X.InterfaceC21649519hK
    public final void LIZLLL(DeviceCategory deviceCategory) {
        DeviceRegisterManager.setDeviceCategory(deviceCategory);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJFF(boolean z) {
        AppLog.sGroupPriorityEnable = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIIZ(boolean z) {
        AppLog.sEnableEventInTouristMode = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIJ(boolean z) {
        AppLog.sChildMode = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIL(boolean z) {
        AppLog.sServerFilterByNativeEnable = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIJJ(IBDAccountCallback iBDAccountCallback) {
        AppLog.sIBDAccountCallback = iBDAccountCallback;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIFFI(boolean z) {
        AppLog.sNewMonitorEnabled = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIII(boolean z) {
        AppLog.sGroupPriorityAutoStartEnable = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJIL(boolean z) {
        AppLog.sBatchEventFlushEnabled = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJ(InterfaceC1756900vi9 interfaceC1756900vi9) {
        C1761190vp4.LIZ = interfaceC1756900vi9;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJI(long j) {
        C466210I9w.LJIJJLI = j;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJZI(InterfaceC1270690j3w interfaceC1270690j3w) {
        AppLog.sIAbSdkVersion = interfaceC1270690j3w;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJLL(String str) {
        AppLog.sSessionKey = str;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJL(GlobalEventCallback globalEventCallback) {
        AppLog.sGlobalEventCallback = globalEventCallback;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIIJ(boolean z) {
        AppLog.sEventForwardEnable = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJL(String str) {
        DeviceRegisterManager.setAppVersionMinor(str);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLJLLL(boolean z) {
        AppLog.sMyPushInclude = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLLLL(C0IC6 c0ic6) {
        NetUtil.setAliYunHanlder(c0ic6);
    }

    @Override // X.InterfaceC21649519hK
    public final void registerHeaderCustomCallback(InterfaceC21652419hn interfaceC21652419hn) {
        AppLog.sIHeaderCustomTimelyCallback = interfaceC21652419hn;
    }

    @Override // X.InterfaceC21649519hK
    public final void setAbSDKVersion(String str) {
        AppLog.sAbSDKVersion = str;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJI(AppContext appContext) {
        AppLog.sAppContext = appContext;
        DeviceRegisterManager.setAppContext(appContext);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJ(boolean z) {
        AppLog.sIsTouristMode = z;
        DeviceRegisterManager.setTouristMode(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJIIJIL(boolean z) {
        C21657319ia.LIZ.a.LIZJ(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJIZL(InterfaceC1137080faR interfaceC1137080faR) {
        AppLog.logSessionHookNotifier.LIZ = interfaceC1137080faR;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJJL(InterfaceC21655219iF interfaceC21655219iF) {
        AppLog.logSessionHookNotifier.LIZIZ.add(interfaceC21655219iF);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJZ(boolean z) {
        AppLog.mCollectFreeSpace = z;
        boolean z2 = AppLog.lazyLoadEventSampling;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJZ(boolean z) {
        AppLog.pageHolder.LIZ = z;
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJLIL(String str) {
        return NetUtil.isBadId(str);
    }

    @Override // X.InterfaceC21649519hK
    public final String LJLJJI(Context context) {
        return DeviceRegisterManager.getSigHash(context);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLLILLLL(InterfaceC21655219iF interfaceC21655219iF) {
        AppLog.logSessionHookNotifier.LIZIZ.remove(interfaceC21655219iF);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJ(boolean z) throws InterruptedException {
        AppLog.clearOrResetWhenSwitchChildMode(z, AppLog.ActionQueueType.CLEAR_WHEN_SWITCH_CHILD_MODE, 0L, null);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIIIZZ(String id) {
        C21651119ha c21651119ha = AppLog.pageHolder;
        c21651119ha.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        c21651119ha.LIZIZ = id;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIILJJIL(boolean z) {
        AppLog.sEnableEventUserId = z;
        C21657319ia.LIZ.LJIILIIL("event_uid_enable", z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIILLIIL(boolean z) {
        AppLog.sEventParamControlled = z;
        C21657319ia.LIZ.LJIILIIL("event_param_control_enable", z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJ(boolean z) {
        AppLog.sCustomHeaderControlled = z;
        C21657319ia.LIZ.LJIILIIL("custom_header_control_enable", z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIIJ(boolean z) {
        AppLog.sAdjustTerminate = z;
        C21657319ia.LIZ.LJIILIIL("dau_fix", z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIL(int i) {
        AppLog.sEventFilterEnable = i;
        C21657319ia.LIZ.LJIIL(i, "event_filter_enable");
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJJ(InterfaceC21652219hl interfaceC21652219hl) {
        if (interfaceC21652219hl == null) {
            AppLog.sConfigUpdateListener = null;
        } else {
            AppLog.sConfigUpdateListener = new WeakReference<>(interfaceC21652219hl);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJLIIL(String str) {
        if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str)) {
            C0I8S.LIZ = str;
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLL(String str) {
        if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str)) {
            C466730IBw.LJIIIIZZ = str;
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJZZI(AppLog.ConfigUpdateListenerEnhanced configUpdateListenerEnhanced) {
        if (configUpdateListenerEnhanced == null) {
            AppLog.sConfigUpdateListener = null;
        } else {
            AppLog.sConfigUpdateListener = new WeakReference<>(configUpdateListenerEnhanced);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJL(Context context) {
        AppLog.sHasManualInvokeActiveUser = true;
        AppLog.activeUserInvokeInternal(context.getApplicationContext());
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLI(String str) {
        if (!StringUtils.isEmpty(str)) {
            DBHelper.setDBName(str);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLIIL(boolean z) {
        if (!AppLog.sInitGuard) {
            DeviceRegisterManager.setUseGoogleAdId(z);
            return;
        }
        throw new IllegalStateException("please call before init");
    }

    @Override // X.InterfaceC21649519hK
    public final void setAnonymous(boolean z) {
        if (!AppLog.sInitGuard) {
            AppLog.sAnonymous = z;
            return;
        }
        throw new IllegalStateException("please call before init");
    }

    @Override // X.InterfaceC21649519hK
    public final void setPageName(String name) {
        C21651119ha c21651119ha = AppLog.pageHolder;
        c21651119ha.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        c21651119ha.LIZJ = name;
    }

    @Override // X.InterfaceC21649519hK
    public final void setUserId(long j) {
        AppLog.sUserId.set(j);
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            appLog.notifyConfigUpdate();
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIJJI(boolean z) {
        AppLog.sCommonParamsEnabled = z;
        if (!AppLog.sCommonParamsEnabled) {
            LIZIZ(new Object[0]).LIZJ();
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIIZI(int i) {
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            synchronized (AppLog.sLock) {
                if (appLog.mHttpMonitorPort != i) {
                    appLog.mHttpMonitorPort = i;
                    appLog.notifyConfigUpdate();
                }
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJZ(InterfaceC21651419hd interfaceC21651419hd) {
        AppLog.sLogEncryptCfg = interfaceC21651419hd;
        if (interfaceC21651419hd != null) {
            C20469114wQ c20469114wQ = C21657319ia.LIZ;
            c20469114wQ.LJIILIIL("encrypt_enable", interfaceC21651419hd.LIZ());
            c20469114wQ.LJIILIIL("congestion_enable", interfaceC21651419hd.LIZJ());
        }
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJLJJLL(String str) {
        if (AppLog.sEventSampling != null && AppLog.sInstance != null && AppLog.getEventSamplingValue() > 0) {
            return AppLog.sEventSampling.LIZIZ(AppLog.sInstance.buildSamplingUser(), str, null);
        }
        return false;
    }

    @Override // X.InterfaceC21649519hK
    public final void LIZ(Context context) {
        if (context instanceof Activity) {
            onResume(context, context.getClass().getName(), context.hashCode());
        }
        if (!AppLog.sHasManualInvokeActiveUser) {
            AppLog.activeUserInvokeInternal(context.getApplicationContext());
        }
        this.LIZIZ++;
    }

    @Override // X.InterfaceC21649519hK
    public final void LIZJ(Context context) {
        C21651119ha c21651119ha = AppLog.pageHolder;
        c21651119ha.getClass();
        c21651119ha.LIZLLL = "";
        if (context instanceof Activity) {
            onPause(context, context.getClass().getName(), context.hashCode());
        }
        this.LIZIZ = Math.max(0, this.LIZIZ - 1);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJII(JSONObject jSONObject) {
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            synchronized (AppLog.sLock) {
                if (jSONObject == null) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = appLog.mHeader;
                    if (jSONObject2 != null) {
                        jSONObject2.put("app_track", jSONObject);
                    }
                    appLog.saveAppTrack(jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog$OldAppLogImpl", "seapptra", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final AppLog LJIJJLI(Context context) {
        AppLog.enableEarlyRegisterNewUserModeService(context, DeviceRegisterManager.getChannel(context));
        if (AppLog.sInstance == null) {
            synchronized (AppLog.sLock) {
                if (AppLog.sStopped) {
                    return null;
                }
                if (AppLog.sInstance == null) {
                    AppLog.sInstance = new AppLog(context);
                    Logger.debug();
                }
            }
        }
        return AppLog.sInstance;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJI(boolean z) {
        if (z) {
            AppLog.sEventSamplingValue.set(AppLog.sEventSamplingValue.get() | 2);
        } else {
            AppLog.sEventSamplingValue.set(AppLog.sEventSamplingValue.get() & (-3));
        }
        C21657319ia.LIZ.LJIILIIL("tea_sample_enable", z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIIJZLJL(boolean z) {
        if (z) {
            AppLog.sEventSamplingValue.set(AppLog.sEventSamplingValue.get() | 1);
        } else {
            AppLog.sEventSamplingValue.set(AppLog.sEventSamplingValue.get() & (-2));
        }
        C21657319ia.LIZ.LJIILIIL("normal_sample_enable", z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJL(Map<String, String> map) {
        AppLog appLog;
        synchronized (AppLog.sLock) {
            if (!AppLog.sStopped) {
                appLog = AppLog.sInstance;
            } else {
                appLog = null;
            }
        }
        if (appLog == null) {
            return;
        }
        DeviceRegisterManager.getSSIDs(map);
        String strValueOf = String.valueOf(AppLog.sUserId.get());
        if (strValueOf != null) {
            map.put("user_id", strValueOf);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJIL(String str) {
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            String userAgent = appLog.getUserAgent();
            if (!StringUtils.isEmpty(str) && !str.equals(userAgent)) {
                C21650919hY c21650919hY = new C21650919hY(AppLog.ActionQueueType.UA_UPDATE);
                c21650919hY.LIZIZ = str;
                appLog.enqueue(c21650919hY);
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final String LJJJJL(Context context) {
        String str;
        if (AppLog.sInstance != null) {
            str = C466210I9w.LIZJ;
        } else {
            str = null;
        }
        if (StringUtils.isEmpty(str) && context != null) {
            try {
                str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog$OldAppLogImpl", "gve", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLI(String str) {
        if ((TextUtils.isEmpty(str) && !TextUtils.isEmpty(AppLog.sUserUniqueId)) || (!TextUtils.isEmpty(str) && !TextUtils.equals(str, AppLog.sUserUniqueId))) {
            AppLog.sUserUniqueId = str;
            AppLog appLog = AppLog.sInstance;
            if (appLog != null) {
                C21650919hY c21650919hY = new C21650919hY(AppLog.ActionQueueType.UPDATE_USER_UNIQUE_ID);
                c21650919hY.LIZIZ = str;
                appLog.enqueue(c21650919hY);
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJJIZ(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.size() > 0) {
                    AppLog appLog = AppLog.sInstance;
                    if (appLog != null) {
                        appLog.addCustomerHeader(bundle);
                    } else {
                        Bundle bundle2 = AppLog.sCustomBundle;
                        synchronized (bundle2) {
                            bundle2.putAll(bundle);
                        }
                    }
                    DeviceRegisterManager.addCustomerHeaser(bundle);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog$OldAppLogImpl", "setCustomerHeader", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJLLLLLLLZ(Context context) {
        if (context instanceof Activity) {
            AppLog.sLastCreateActivityName = context.getClass().getName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AppLog.sLastCreateActivityName);
            sb.append("(");
            sb.append(String.valueOf(System.currentTimeMillis()));
            sb.append(")");
            AppLog.sLastCreateActivityNameAndTime = StringBuilderCache.release(sb);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJZZIII(final InterfaceC21656119iO interfaceC21656119iO) {
        CommonParamsWrapper commonParamsWrapperLIZIZ;
        C21655719iK.LIZ = interfaceC21656119iO;
        C21675219lT.LIZ.add(new C466700IBt(new C0I9R() { // from class: X.19iL
            @Override // X.C0I9R
            public final void LIZ(String str, Throwable th) {
                interfaceC21656119iO.d(str);
            }

            @Override // X.C0I9R
            public final void LIZIZ(String str, Throwable th) {
                interfaceC21656119iO.i(str);
            }

            @Override // X.C0I9R
            public final void LIZJ(String str, Throwable th) {
                interfaceC21656119iO.v(str);
            }

            @Override // X.C0I9R
            public final void e(String str, Throwable th) {
                interfaceC21656119iO.e(str, th);
            }

            @Override // X.C0I9R
            public final void w(String str, Throwable th) {
                interfaceC21656119iO.w(str, th);
            }
        }));
        if (C21655719iK.LJ()) {
            if (AppLog.sCommonParamsEnabled) {
                commonParamsWrapperLIZIZ = LIZIZ(new Object[0]);
            } else {
                commonParamsWrapperLIZIZ = C21674219lJ.LIZ;
            }
            commonParamsWrapperLIZIZ.LIZIZ();
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void onActivityCreate(String str) {
        AppLog.sLastCreateActivityName = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppLog.sLastCreateActivityName);
        sb.append("(");
        sb.append(String.valueOf(System.currentTimeMillis()));
        sb.append(")");
        AppLog.sLastCreateActivityNameAndTime = StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21649519hK
    public final int checkHttpRequestException(Throwable th, String[] strArr) {
        return NetUtil.checkHttpRequestException(th, strArr);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIILIIL(Context context, JSONObject jSONObject) throws JSONException {
        Object obj = C0I92.LJIJ;
        if (jSONObject != null && jSONObject.length() != 0) {
            C12ZC.LJ(C0I92.LJJIIJ, jSONObject);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJIIJI(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str2 == null) {
            RunnableC21655519iI.f.remove(str);
        } else {
            RunnableC21655519iI.f.put(str, str2);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJJLIL(String str, JSONObject jSONObject) {
        if (AppLog.sEventSampling != null && AppLog.sInstance != null && AppLog.getEventSamplingValue() > 0) {
            return AppLog.sEventSampling.LIZIZ(AppLog.sInstance.buildSamplingUser(), str, jSONObject);
        }
        return false;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJII(List<String> list, boolean z) {
        AbstractC20463614vX c20463814vZ;
        AbstractC20463614vX abstractC20463614vX = null;
        if (list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                if (z) {
                    c20463814vZ = new C20463714vY(null, hashSet);
                } else {
                    c20463814vZ = new C20463814vZ(null, hashSet);
                }
                abstractC20463614vX = c20463814vZ;
            }
        }
        AppLog.sEventFilterFromClient = abstractC20463614vX;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIL(String str, String str2) throws JSONException {
        if (StringUtils.isEmpty(str) && StringUtils.isEmpty(str2)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (!StringUtils.isEmpty(str)) {
            if (!StringUtils.isEmpty(str) && !str.equals(C466620IBl.LIZIZ)) {
                C466620IBl.LIZIZ = str;
            }
            try {
                jSONObject.put("app_language", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog$OldAppLogImpl", "setAppLanguageAndRegion", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (!StringUtils.isEmpty(str2)) {
            if (!StringUtils.isEmpty(str2) && !str2.equals(C466620IBl.LIZJ)) {
                C466620IBl.LIZJ = str2;
            }
            try {
                jSONObject.put("app_region", str2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.AppLog$OldAppLogImpl", "setAppLanguageAndRegion", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            C21650919hY c21650919hY = new C21650919hY(AppLog.ActionQueueType.UPDATE_APP_LANGUAGE_REGION);
            c21650919hY.LIZIZ = jSONObject;
            appLog.enqueue(c21650919hY);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJ(int i, int i2) {
        AppLog appLog = AppLog.sInstance;
        if (appLog != null) {
            if (i2 != 1 && i2 != 0) {
                return;
            }
            synchronized (AppLog.sLock) {
                if (appLog.mAllowPushSet.contains(Integer.valueOf(i)) && i2 == 0) {
                    appLog.mAllowPushSet.remove(Integer.valueOf(i));
                } else if (!appLog.mAllowPushSet.contains(Integer.valueOf(i)) && i2 == 1) {
                    appLog.mAllowPushSet.add(Integer.valueOf(i));
                }
                appLog.notifyConfigUpdate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00de  */
    @Override // X.InterfaceC21649519hK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(java.lang.String r19, org.json.JSONObject r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21649719hM.LJJIJLIJ(java.lang.String, org.json.JSONObject):void");
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLILLLLZI(String str, int i, long j) {
        AppLog appLog;
        if (!AppLog.sStopped && (appLog = AppLog.sInstance) != null) {
            appLog.doOnImageSample(str, i, j);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJLI(String str, int i, int i2) throws JSONException {
        AppLog appLog;
        if (!AppLog.sStopped && (appLog = AppLog.sInstance) != null && appLog.mAllowOldImageSample) {
            appLog.onEvent("image", "fail", str, i, i2, true, (JSONObject) null);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void onPause(Context context, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C21651119ha c21651119ha = AppLog.pageHolder;
        c21651119ha.getClass();
        c21651119ha.LIZLLL = "";
        C21651819hh c21651819hh = new C21651819hh(str, i);
        AppLog appLogLJIJJLI = LJIJJLI(context);
        if (appLogLJIJJLI != null) {
            appLogLJIJJLI.onActivityPause(c21651819hh);
        }
        DeviceRegisterManager.onPause(context);
        this.LIZIZ = Math.max(0, this.LIZIZ - 1);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLLI(final Context context, boolean z, C21659019ir c21659019ir) {
        if (c21659019ir != null) {
            AppLog.urlConfig = c21659019ir;
            AppLog.setDeviceRegisterURL(c21659019ir.LIZLLL, c21659019ir.LIZJ);
            AppLog.sInitGuard = true;
            if (context instanceof Activity) {
                AppLog.sInitWithActivity = true;
            }
            LJIJJLI(context);
            if (!AppLog.mHasHandledCache) {
                AppLog.mHasHandledCache = true;
                final C21651019hZ c21651019hZLIZ = C21651019hZ.LIZ();
                c21651019hZLIZ.getClass();
                new ThreadPlus() { // from class: X.19hS
                    public CallbackRunnable _d_p;

                    @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                    public final void run() {
                        super.run();
                        AppLog.tryWaitDeviceInit();
                        try {
                            LinkedList linkedList = new LinkedList();
                            synchronized (c21651019hZLIZ.LIZ) {
                                linkedList.addAll(c21651019hZLIZ.LIZ);
                                c21651019hZLIZ.LIZ.clear();
                            }
                            while (!linkedList.isEmpty()) {
                                C21650719hW c21650719hW = (C21650719hW) linkedList.poll();
                                GlobalProxyLancet.com_bytedance_android_btm_aop_BtmEventLancet_onEvent_com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(null, c21650719hW.LIZ, c21650719hW.LIZIZ, c21650719hW.LIZJ, c21650719hW.LIZLLL, c21650719hW.LJ, c21650719hW.LJFF, c21650719hW.LJI);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLogCache$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }

                    {
                        super("handle_cached_events");
                    }
                }.start();
            }
            AppLog.sHasManualInvokeActiveUser = !z;
            AppLog.mLaunchFrom = 1;
            AppLog.logCompressor = new C0IC3(context) { // from class: X.19jL
                public final CompressManager LIZ;

                {
                    this.LIZ = new CompressManager(context, null, new InterfaceC21662319jO() { // from class: X.19jN
                    }, null);
                }

                @Override // X.C0IC3
                public final C21660019j1 LIZ(byte[] bArr) {
                    C21660019j1 c21660019j1 = new C21660019j1();
                    C21662419jP c21662419jP = new C21662419jP();
                    try {
                        c21660019j1.LIZ = this.LIZ.compress(bArr, AppLog.getEncodeType(), c21662419jP);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.com.app1.DefaultCompress", "com3", "java/lang/Throwable", ProfileManager.VERSION);
                        C21655719iK.LIZIZ("Compress do compress failed", th);
                    }
                    c21660019j1.LIZIZ = c21662419jP.LIZJ;
                    HashMap map = new HashMap(4);
                    int i = c21662419jP.LIZJ;
                    if (i == 0) {
                        map.put("log-encode-type", "gzip");
                        map.put("Content-Encoding", "gzip");
                        map.put("Content-Type", "application/octet-stream;tt-data=b");
                    } else if (i != 1 && i != 2) {
                        if (i == -1) {
                            map.put("Content-Type", "application/json;charset=utf-8");
                        }
                    } else {
                        map.put("log-encode-type", "zstd");
                        map.put("log-encode-token", String.valueOf(0));
                        map.put("Content-Type", "application/octet-stream;tt-data=b");
                    }
                    c21660019j1.LIZJ = map;
                    return c21660019j1;
                }
            };
            this.LIZ = KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZ, 0);
            ApplogServiceImpl.isServicePrepared = true;
            ApplogServiceImpl.handleCachedData();
            return;
        }
        throw new IllegalArgumentException("urlConfig must not be null");
    }

    @Override // X.InterfaceC21649519hK
    public final void onResume(Context context, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C21651119ha c21651119ha = AppLog.pageHolder;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("___");
        sb.append(i);
        String id = StringBuilderCache.release(sb);
        c21651119ha.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        c21651119ha.LIZLLL = id;
        AppLog.sLastResumeActivityName = str;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(AppLog.sLastResumeActivityName);
        sb2.append("(");
        sb2.append(String.valueOf(System.currentTimeMillis()));
        sb2.append(")");
        AppLog.sLastResumeActivityNameAndTime = StringBuilderCache.release(sb2);
        C21651819hh c21651819hh = new C21651819hh(str, i);
        AppLog appLogLJIJJLI = LJIJJLI(context);
        if (appLogLJIJJLI != null) {
            appLogLJIJJLI.onActivityResume(c21651819hh);
        }
        DeviceRegisterManager.onResume(context);
        this.LIZIZ++;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLLJ(Context context, boolean z, long j, InterfaceC466570IBg interfaceC466570IBg) throws InterruptedException {
        AppLog.clearOrResetWhenSwitchChildMode(z, AppLog.ActionQueueType.RESET_WHEN_SWITCH_CHILD_MODE, j, interfaceC466570IBg);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIZ(boolean z, boolean z2, boolean z3, boolean z4) {
        AppLog.sMiPushInclude = z;
        AppLog.sHwPushInclude = z2;
        AppLog.sMzPushInclude = z3;
        AppLog.sAliyunPushInclude = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
    @Override // X.InterfaceC21649519hK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(android.content.Context r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, long r21, long r23, boolean r25, org.json.JSONObject r26) throws org.json.JSONException {
        /*
            r16 = this;
            r15 = r26
            java.lang.String r0 = "event_v3"
            r7 = r18
            boolean r0 = r0.equals(r7)
            r8 = r19
            if (r0 != 0) goto L44
            if (r15 != 0) goto L15
            org.json.JSONObject r15 = new org.json.JSONObject
            r15.<init>()
        L15:
            java.lang.String r0 = "_applog_sdk_monitor_id"
            boolean r0 = r15.has(r0)     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L26
            java.lang.String r2 = "_applog_sdk_monitor_id"
            long r0 = X.C20468414wJ.LIZ()     // Catch: java.lang.Throwable -> L38
            r15.put(r2, r0)     // Catch: java.lang.Throwable -> L38
        L26:
            java.lang.String r0 = "_applog_sdk_event_stained"
            boolean r0 = r15.has(r0)     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L44
            java.lang.String r1 = "_applog_sdk_event_stained"
            int r0 = X.C21657319ia.LIZIZ(r8)     // Catch: java.lang.Throwable -> L38
            r15.put(r1, r0)     // Catch: java.lang.Throwable -> L38
            goto L44
        L38:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.com.app1.AppLog$OldAppLogImpl"
            java.lang.String r2 = "com_ss_android_common_applog_AppLog$OldAppLogImpl__onEvent$___twin___"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L44:
            com.ss.android.common.applog.AppLog r6 = com.ss.android.common.applog.AppLog.sInstance
            r2 = 1
            r3 = 0
            r14 = r25
            r10 = r21
            r9 = r20
            r12 = r23
            if (r6 != 0) goto L9f
            X.19hZ r6 = X.C21651019hZ.LIZ()
            java.util.LinkedList<X.19hW> r4 = r6.LIZ
            monitor-enter(r4)
            java.util.LinkedList<X.19hW> r0 = r6.LIZ     // Catch: java.lang.Throwable -> L9c
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L9c
            int r0 = X.C21651019hZ.LIZJ     // Catch: java.lang.Throwable -> L9c
            if (r1 <= r0) goto L8b
            java.util.LinkedList<X.19hW> r0 = r6.LIZ     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r5 = r0.poll()     // Catch: java.lang.Throwable -> L9c
            X.19hW r5 = (X.C21650719hW) r5     // Catch: java.lang.Throwable -> L9c
            X.C1761190vp4.LIZ(r2, r2, r3)     // Catch: java.lang.Throwable -> L9c
            if (r5 == 0) goto L8b
            X.14wQ r1 = X.C21657319ia.LIZ     // Catch: java.lang.Throwable -> L9c
            com.bytedance.applog.monitor.v3.StatsCountKeys r0 = com.bytedance.applog.monitor.v3.StatsCountKeys.CACHE_DROP_EVENT_COUNT     // Catch: java.lang.Throwable -> L9c
            r1.LJ(r0, r2)     // Catch: java.lang.Throwable -> L9c
            com.bytedance.applog.monitor.v3.EventStage r3 = com.bytedance.applog.monitor.v3.EventStage.CACHE_DROP_BEFORE_HANDLE     // Catch: java.lang.Throwable -> L9c
            java.lang.String r2 = r5.LIZ     // Catch: java.lang.Throwable -> L9c
            java.lang.String r1 = r5.LIZIZ     // Catch: java.lang.Throwable -> L9c
            org.json.JSONObject r0 = r5.LJI     // Catch: java.lang.Throwable -> L9c
            X.C21650619hV.LIZ(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L9c
            X.14wX r1 = X.C20469814wX.LIZJ     // Catch: java.lang.Throwable -> L9c
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L9c
            r1.LIZ(r0)     // Catch: java.lang.Throwable -> L9c
        L8b:
            java.util.LinkedList<X.19hW> r0 = r6.LIZ     // Catch: java.lang.Throwable -> L9c
            X.19hW r6 = new X.19hW     // Catch: java.lang.Throwable -> L9c
            r6.<init>(r7, r8, r9, r10, r12, r14, r15)     // Catch: java.lang.Throwable -> L9c
            r0.add(r6)     // Catch: java.lang.Throwable -> L9c
            com.bytedance.applog.monitor.v3.EventStage r0 = com.bytedance.applog.monitor.v3.EventStage.CACHED_BEFORE_HANDLE     // Catch: java.lang.Throwable -> L9c
            X.C21650619hV.LIZ(r0, r7, r8, r15)     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9c
            goto Lb3
        L9c:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9c
            throw r0
        L9f:
            com.bytedance.applog.monitor.v3.EventStage r0 = com.bytedance.applog.monitor.v3.EventStage.PRE_PROCESS_END
            X.C21650619hV.LIZ(r0, r7, r8, r15)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r7)
            if (r0 != 0) goto Ld0
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r8)
            if (r0 != 0) goto Ld0
            r6.onEvent(r7, r8, r9, r10, r12, r14, r15)
        Lb3:
            if (r8 == 0) goto Ld8
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<X.03RJ>> r0 = X.C958503i8.LIZ
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<X.03RJ>> r0 = X.C958503i8.LIZ
            java.util.Iterator r1 = r0.iterator()
        Lbd:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Ld5
            java.lang.Object r0 = r1.next()
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto Lbd
            goto Lbd
        Ld0:
            r0 = 0
            X.C1761190vp4.LIZ(r2, r0, r3)
            goto Lb3
        Ld5:
            X.C958503i8.LIZIZ(r8)
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21649719hM.onEvent(android.content.Context, java.lang.String, java.lang.String, java.lang.String, long, long, boolean, org.json.JSONObject):void");
    }
}
