package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IBDAccountCallback;
import com.bytedance.applog.IDataObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.AppContext;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.GlobalEventCallback;
import com.ss.android.common.lib.AppLogNewUtils;
import com.ss.android.deviceregister.DeviceCategory;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.lang.ref.WeakReference;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.19ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21658819ip implements InterfaceC21649519hK {
    public static volatile boolean LIZIZ = false;
    public static volatile C21658919iq LIZJ = null;
    public static volatile AppContext LIZLLL = null;
    public static volatile InterfaceC21651419hd LJ = null;
    public static volatile String LJFF = null;
    public static volatile InterfaceC21652419hn LJI = null;
    public static volatile String LJII = "";
    public static volatile String LJIIIIZZ = null;
    public static volatile String LJIIIZ = null;
    public static volatile String LJIIJ = null;
    public static volatile String LJIIJJI = "";
    public static volatile String LJIIL;
    public static volatile String LJIILIIL;
    public static volatile C0IC6 LJIILJJIL;
    public static volatile int LJIILL;
    public static WeakReference<InterfaceC21652219hl> LJIILLIIL;
    public static volatile boolean LJIIZILJ;
    public static volatile DeviceCategory LJIJ;
    public static long LJIJI;
    public static InterfaceC1270690j3w LJIJJ;
    public static GlobalEventCallback LJIJJLI;
    public static volatile boolean LJIL;
    public static final Bundle LJJ = new Bundle();
    public static final ConcurrentHashMap<InterfaceC21655219iF, InterfaceC21672819l5> LJJI = new ConcurrentHashMap<>();
    public InterfaceC21656119iO LIZ;

    @Override // X.InterfaceC21649519hK
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC21649519hK
    public final C0IC3 LJIIZILJ() {
        return null;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIZ(boolean z, boolean z2, boolean z3, boolean z4) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJ(InterfaceC1756900vi9 interfaceC1756900vi9) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJI(long j) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJLI(String str, int i, int i2) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJZ(boolean z) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJLZIJ() {
    }

    @Override // X.InterfaceC21649519hK
    public final int LJJLIIIJJI() {
        return 0;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJLJLI() {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJLLLLLLLZ(Context context) {
    }

    @Override // X.InterfaceC21649519hK
    public final long LJJLJ() {
        return 0L;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLL(String str) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLIIL(boolean z) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLILLLLZI(String str, int i, long j) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLJLLL(boolean z) {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLL() {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLLL() {
    }

    @Override // X.InterfaceC21649519hK
    public final int checkHttpRequestException(Throwable th, String[] strArr) {
        return 1;
    }

    @Override // X.InterfaceC21649519hK
    public final String getSubChannel() {
        return "";
    }

    @Override // X.InterfaceC21649519hK
    public final void onActivityCreate(String str) {
    }

    @Override // X.InterfaceC21649519hK
    public final void onAppQuit() {
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIIZ() {
        AppLog.initGroupPriority();
    }

    @Override // X.InterfaceC21649519hK
    public final String LJJLIIIJ() {
        return LJII;
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJJLIIJ() {
        return LJIL;
    }

    @Override // X.InterfaceC21649519hK
    public final String LJLJL() {
        return LJIIIIZZ;
    }

    @Override // X.InterfaceC21649519hK
    public final InterfaceC21652419hn LJLJLJ() {
        return LJI;
    }

    @Override // X.InterfaceC21649519hK
    public final void flush() {
        AppLog.flush();
    }

    @Override // X.InterfaceC21649519hK
    public final String getSessionKey() {
        return LJIIJJI;
    }

    @Override // X.InterfaceC21649519hK
    public final int LJIJ() {
        return AppLog.getHttpMonitorPort();
    }

    @Override // X.InterfaceC21649519hK
    public final JSONObject LJJJJI() {
        return AppLog.getHeader();
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJJLJLI() {
        return AppLog.isGroupPriorityEnabled();
    }

    @Override // X.InterfaceC21649519hK
    public final String LJLJI() {
        return AppLog.getClientUdid();
    }

    @Override // X.InterfaceC21649519hK
    public final InterfaceC1152100fyf getCommonParams() {
        return AppLog.getCommonParams();
    }

    @Override // X.InterfaceC21649519hK
    public final String getCurrentSessionId() {
        return AppLog.getSessionId();
    }

    @Override // X.InterfaceC21649519hK
    public final String getInstallId() {
        return AppLog.getIid();
    }

    @Override // X.InterfaceC21649519hK
    public final String getServerDeviceId() {
        return AppLog.getDid();
    }

    @Override // X.InterfaceC21649519hK
    public final String getUserId() {
        return AppLog.getUserID();
    }

    @Override // X.InterfaceC21649519hK
    public final String LJLIIIL() {
        String abSdkVersion = AppLog.getAbSdkVersion();
        if (!TextUtils.isEmpty(abSdkVersion)) {
            return abSdkVersion;
        }
        return LJFF;
    }

    @Override // X.InterfaceC21649519hK
    public final JSONObject LJLJJL() {
        return ((C21664919jo) AppLog.getInstance()).LJ.LIZ;
    }

    public static void LJLLLLLL() {
        InterfaceC21652219hl interfaceC21652219hl;
        WeakReference<InterfaceC21652219hl> weakReference = LJIILLIIL;
        if (weakReference != null && (interfaceC21652219hl = weakReference.get()) != null) {
            try {
                interfaceC21652219hl.onConfigUpdate();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.NewAppLogBdtrackerImpl", "notifyConfigUpdate", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final String LJJJJLL() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AppLog.getHeader());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.NewAppLogBdtrackerImpl", "getLogReaperHeaderCopyString", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static void LJLZ() {
        Bundle bundle = LJJ;
        if (bundle.size() > 0) {
            Bundle bundle2 = new Bundle();
            synchronized (bundle) {
                bundle2.putAll(bundle);
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                map.put(str, bundle2.get(str));
            }
            AppLog.setHeaderInfo(map);
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJILLIZJL() {
        if (AppLog.hasStarted()) {
            AppLog.getContext();
            String did = AppLog.getDid();
            String aid = AppLog.getAid();
            if (!TextUtils.isEmpty(did) && !TextUtils.isEmpty(aid)) {
                TextUtils.isEmpty("");
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LIZ(Context context) {
        AppLog.onResume(context);
    }

    @Override // X.InterfaceC21649519hK
    public final void LIZJ(Context context) {
        AppLog.onPause(context);
    }

    @Override // X.InterfaceC21649519hK
    public final void LIZLLL(DeviceCategory deviceCategory) {
        LJIJ = deviceCategory;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJ(boolean z) {
        AppLog.clearWhenSwitchChildMode(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJFF(boolean z) {
        AppLog.setGroupPriorityEnable(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJII(JSONObject jSONObject) {
        AppLog.setAppTrack(jSONObject);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIIIZZ(String str) {
        AppLog.setPageId(str);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIIZ(boolean z) {
        AppLog.setEnableEventInTouristMode(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIJ(boolean z) {
        LJIIZILJ = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIJJI(boolean z) {
        AppLog.setCommonParamsEnabled(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIIL(boolean z) {
        AppLog.setServerFilterByNative(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIILJJIL(boolean z) {
        AppLog.setEnableEventUserId(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIILL(int i) {
        AppLog.setDisablePersonalization(i);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIILLIIL(boolean z) {
        AppLog.setEventParamControlEnabled(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIJI(long j) {
        LJIJI = j;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIJJ(IBDAccountCallback iBDAccountCallback) {
        AppLog.setBDAccountCallback(iBDAccountCallback);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJ(boolean z) {
        AppLog.setCustomHeaderControlEnabled(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJI(boolean z) {
        AppLog.setTeaEventSamplingEnable(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIFFI(boolean z) {
        AppLog.setNewMonitorEnabled(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIII(boolean z) {
        AppLog.setAutoStartGroupPriority(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIIJ(boolean z) {
        AppLog.setAdjustTerminate(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIIJZLJL(boolean z) {
        AppLog.setEventSamplingEnable(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJ(boolean z) {
        AppLog.setTouristMode(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJIIJIL(boolean z) {
        AppLog.setNewMonitorInDebugMode(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJIL(boolean z) {
        LJIL = z;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIL(int i) {
        LJIILL = i;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJIL(String str) {
        AppLog.setUserAgent(str);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJLIIL(String str) {
        LJIIJ = str;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJLL(String str) {
        LJIIJJI = str;
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJZ(boolean z) {
        AppLog.setPageInfoEnabled(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIIJ(boolean z) {
        AppLog.setEventForwardEnabled(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJL(Context context) {
        AppLog.manualActivate();
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLI(String str) {
        LJIIIZ = str;
    }

    @Override // X.InterfaceC21649519hK
    public final void setPageName(String str) {
        AppLog.setPageName(str);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJI(AppContext appContext) {
        LIZLLL = appContext;
        DeviceRegisterManager.setAppContext(appContext);
    }

    @Override // X.InterfaceC21649519hK
    public final com.ss.android.common.applog.AppLog LJIJJLI(Context context) {
        return com.ss.android.common.applog.AppLog.getInstance(context, true);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIIZI(int i) {
        AppLog.setHttpMonitorPort(i);
        LJLLLLLL();
    }

    @Override // X.InterfaceC21649519hK
    public final String LJJJJL(Context context) {
        return DeviceRegisterManager.getVersionName();
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLI(String str) {
        LJIIIIZZ = str;
        AppLog.setUserUniqueID(str);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJL(String str) {
        LJII = str;
        DeviceRegisterManager.setAppVersionMinor(str);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJZ(InterfaceC21651419hd interfaceC21651419hd) {
        if (LIZIZ) {
            return;
        }
        LJ = interfaceC21651419hd;
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJLIL(String str) {
        return !C12ZC.LIZ(str);
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJLJJLL(String str) {
        return AppLog.isEventHitStickySamplingDrop(str);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLLLL(C0IC6 c0ic6) {
        if (LIZIZ) {
            return;
        }
        LJIILJJIL = c0ic6;
    }

    @Override // X.InterfaceC21649519hK
    public final void setAbSDKVersion(String str) {
        LJFF = str;
        AppLog.setExternalAbVersion(str);
    }

    @Override // X.InterfaceC21649519hK
    public final void setUserId(long j) {
        AppLog.setUserID(j);
        LJLLLLLL();
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJZI(InterfaceC1270690j3w interfaceC1270690j3w) {
        LJIJJ = interfaceC1270690j3w;
        AppLog.registerAbSdkVersionCallback(new InterfaceC21659719iy() { // from class: X.19ix
        });
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJZZIII(InterfaceC21656119iO interfaceC21656119iO) {
        this.LIZ = interfaceC21656119iO;
        if (interfaceC21656119iO == null) {
            return;
        }
        AppLog.setLogger(new C0I9R() { // from class: X.19iM
            @Override // X.C0I9R
            public final void LIZ(String str, Throwable th) {
                this.LIZ.LIZ.d(str);
            }

            @Override // X.C0I9R
            public final void LIZIZ(String str, Throwable th) {
                this.LIZ.LIZ.i(str);
            }

            @Override // X.C0I9R
            public final void LIZJ(String str, Throwable th) {
                this.LIZ.LIZ.v(str);
            }

            @Override // X.C0I9R
            public final void e(String str, Throwable th) {
                this.LIZ.LIZ.e(str, th);
            }

            @Override // X.C0I9R
            public final void w(String str, Throwable th) {
                this.LIZ.LIZ.w(str, th);
            }
        });
    }

    @Override // X.InterfaceC21649519hK
    public final String LJLJJI(Context context) {
        return (String) AppLog.getHeaderValue("sig_hash", "", String.class);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLLILLLL(InterfaceC21655219iF interfaceC21655219iF) {
        if (interfaceC21655219iF == null) {
            return;
        }
        AppLog.removeSessionHook(LJJI.remove(interfaceC21655219iF));
    }

    @Override // X.InterfaceC21649519hK
    public final void registerHeaderCustomCallback(InterfaceC21652419hn interfaceC21652419hn) {
        LJI = interfaceC21652419hn;
        AppLog.registerHeaderCustomCallback(new C21659319iu());
    }

    @Override // X.InterfaceC21649519hK
    public final void setAnonymous(boolean z) {
        if (LIZIZ) {
            return;
        }
        DeviceRegisterManager.setAnonymous(z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJJ(final InterfaceC21652219hl interfaceC21652219hl) {
        if (interfaceC21652219hl == null) {
            LJIILLIIL = null;
        } else {
            LJIILLIIL = new WeakReference<>(interfaceC21652219hl);
            AppLog.addDataObserver(new IDataObserver() { // from class: X.19hf
                @Override // com.bytedance.applog.IDataObserver
                public final void onAbVidsChange(String str, String str2) {
                }

                @Override // com.bytedance.applog.IDataObserver
                public final void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
                }

                @Override // com.bytedance.applog.IDataObserver
                public final void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
                }

                @Override // com.bytedance.applog.IDataObserver
                public final void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
                    boolean z2;
                    interfaceC21652219hl.onConfigUpdate();
                    InterfaceC21652219hl interfaceC21652219hl2 = interfaceC21652219hl;
                    if (jSONObject != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    interfaceC21652219hl2.onRemoteConfigUpdate(z2);
                }

                @Override // com.bytedance.applog.IDataObserver
                public final void onIdLoaded(String str, String str2, String str3) {
                    interfaceC21652219hl.onConfigUpdate();
                }
            });
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJJL(final InterfaceC21655219iF interfaceC21655219iF) {
        if (interfaceC21655219iF == null) {
            return;
        }
        InterfaceC21672819l5 interfaceC21672819l5 = new InterfaceC21672819l5() { // from class: X.19ik
            @Override // X.InterfaceC21672819l5
            public final void LJ(long j, String str) {
                interfaceC21655219iF.LIZIZ(j);
            }

            @Override // X.InterfaceC21672819l5
            public final void LIZLLL(long j, String str, JSONObject jSONObject) {
                interfaceC21655219iF.LIZ(j, str, jSONObject);
            }

            @Override // X.InterfaceC21672819l5
            public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
                interfaceC21655219iF.onLogSessionBatchEvent(j, str, jSONObject);
            }
        };
        LJJI.put(interfaceC21655219iF, interfaceC21672819l5);
        AppLog.addSessionHook(interfaceC21672819l5);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJL(GlobalEventCallback globalEventCallback) {
        boolean z;
        if (globalEventCallback == null) {
            return;
        }
        if (LJIJJLI != null) {
            z = true;
        } else {
            z = false;
        }
        LJIJJLI = globalEventCallback;
        if (z) {
            return;
        }
        AppLog.addEventObserver(new InterfaceC21673319lA() { // from class: X.19iv
            @Override // X.InterfaceC21673319lA
            public void onMiscEvent(String str, String str2) {
            }

            @Override // X.InterfaceC21673319lA
            public final void LIZ(String str, String str2) {
                C21658819ip.LJIJJLI.onEvent("event_v3", str, null, 0L, 0L, false, str2);
            }

            @Override // X.InterfaceC21673319lA
            public void onEvent(String str, String str2, String str3, long j, long j2, String str4) {
                C21658819ip.LJIJJLI.onEvent(str, str2, str3, j, j2, false, str4);
            }
        });
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJZZI(final AppLog.ConfigUpdateListenerEnhanced configUpdateListenerEnhanced) {
        if (configUpdateListenerEnhanced == null) {
            LJIILLIIL = null;
        } else {
            LJIILLIIL = new WeakReference<>(configUpdateListenerEnhanced);
            com.bytedance.applog.AppLog.addDataObserver(new IDataObserver() { // from class: X.19he
                @Override // com.bytedance.applog.IDataObserver
                public final void onAbVidsChange(String str, String str2) {
                }

                @Override // com.bytedance.applog.IDataObserver
                public final void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
                }

                @Override // com.bytedance.applog.IDataObserver
                public final void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
                }

                @Override // com.bytedance.applog.IDataObserver
                public final void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
                    boolean z2;
                    configUpdateListenerEnhanced.handleConfigUpdate(jSONObject);
                    configUpdateListenerEnhanced.onConfigUpdate();
                    AppLog.ConfigUpdateListenerEnhanced configUpdateListenerEnhanced2 = configUpdateListenerEnhanced;
                    if (jSONObject != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    configUpdateListenerEnhanced2.onRemoteConfigUpdate(z2);
                }

                @Override // com.bytedance.applog.IDataObserver
                public final void onIdLoaded(String str, String str2, String str3) {
                    configUpdateListenerEnhanced.onConfigUpdate();
                }
            });
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJIZL(InterfaceC1137080faR interfaceC1137080faR) {
        List<InterfaceC21655219iF> listLIZ = interfaceC1137080faR.LIZ();
        if (listLIZ == null) {
            return;
        }
        for (final InterfaceC21655219iF interfaceC21655219iF : listLIZ) {
            com.bytedance.applog.AppLog.addSessionHook(new InterfaceC21672819l5() { // from class: X.19il
                @Override // X.InterfaceC21672819l5
                public final void LJ(long j, String str) {
                    interfaceC21655219iF.LIZIZ(j);
                }

                @Override // X.InterfaceC21672819l5
                public final void LIZLLL(long j, String str, JSONObject jSONObject) {
                    interfaceC21655219iF.LIZ(j, str, jSONObject);
                }

                @Override // X.InterfaceC21672819l5
                public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
                    interfaceC21655219iF.onLogSessionBatchEvent(j, str, jSONObject);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    @Override // X.InterfaceC21649519hK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(java.util.Map r8) {
        /*
            r7 = this;
            boolean r0 = com.ss.android.ugc.aweme.lancet.AppLogLancet.hadInit
            if (r0 != 0) goto L58
            android.app.Application r6 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            if (r6 == 0) goto L58
            java.lang.String r0 = X.C0I8S.LIZ
            r5 = 0
            android.content.SharedPreferences r4 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r6, r0, r5)
            java.lang.String r2 = "device_id"
            java.lang.String r3 = ""
            java.lang.String r1 = r4.getString(r2, r3)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L22
            r8.put(r2, r1)
        L22:
            java.lang.String r2 = "install_id"
            java.lang.String r1 = r4.getString(r2, r3)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L31
            r8.put(r2, r1)
        L31:
            java.lang.String r0 = X.C0I8S.LIZIZ()
            android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r6, r0, r5)
            java.lang.String r2 = "openudid"
            r0 = 0
            java.lang.String r1 = r1.getString(r2, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L58
            r8.put(r2, r1)
        L49:
            com.bytedance.applog.AppLog.getSsidGroup(r8)
            java.lang.String r1 = com.bytedance.applog.AppLog.getUserID()
            if (r1 == 0) goto L57
            java.lang.String r0 = "user_id"
            r8.put(r0, r1)
        L57:
            return
        L58:
            if (r8 == 0) goto L57
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21658819ip.LJJIJL(java.util.Map):void");
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJLIIIJJIZ(Bundle bundle) {
        if (bundle != null && bundle.size() > 0) {
            try {
                if (com.bytedance.applog.AppLog.hasStarted()) {
                    HashMap map = new HashMap();
                    for (String str : bundle.keySet()) {
                        map.put(str, bundle.get(str));
                    }
                    com.bytedance.applog.AppLog.setHeaderInfo(map);
                    return;
                }
                Bundle bundle2 = LJJ;
                synchronized (bundle2) {
                    bundle2.putAll(bundle);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.NewAppLogBdtrackerImpl", "setCustomerHeader", "java/lang/Throwable", ProfileManager.VERSION);
                C21655719iK.LIZIZ("NewAppLogBdtrackerImpl setCustomerHeader", th);
            }
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIILIIL(Context context, JSONObject jSONObject) {
        com.bytedance.applog.AppLog.addRegisterCustomHeader(context, jSONObject);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJII(List<String> list, boolean z) {
        com.bytedance.applog.AppLog.setEventFilterByClient(list, z);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJIIJI(String str, String str2) {
        com.bytedance.applog.AppLog.setEventForwardHttpHeader(str, str2);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJIJLIJ(String str, JSONObject jSONObject) {
        com.bytedance.applog.AppLog.onMiscEvent(str, jSONObject);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJJJJ(int i, int i2) {
        LJLLLLLL();
    }

    @Override // X.InterfaceC21649519hK
    public final boolean LJJLIL(String str, JSONObject jSONObject) {
        return com.bytedance.applog.AppLog.isEventHitStickySamplingDrop(str, jSONObject);
    }

    @Override // X.InterfaceC21649519hK
    public final void LJIL(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return;
        }
        if (com.bytedance.applog.AppLog.hasStarted()) {
            com.bytedance.applog.AppLog.setAppLanguageAndRegion(str, str2);
        } else {
            LJIIL = str;
            LJIILIIL = str2;
        }
    }

    @Override // X.InterfaceC21649519hK
    public final void onPause(Context context, String str, int i) {
        com.bytedance.applog.AppLog.onActivityPause();
    }

    @Override // X.InterfaceC21649519hK
    public final void onResume(Context context, String str, int i) {
        com.bytedance.applog.AppLog.onActivityResumed(str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0094 A[EDGE_INSN: B:184:0x0094->B:39:0x0094 BREAK  A[LOOP:1: B:35:0x0089->B:52:0x00d1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0116  */
    @Override // X.InterfaceC21649519hK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLI(android.content.Context r15, boolean r16, X.C21659019ir r17) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21658819ip.LJLLI(android.content.Context, boolean, X.19ir):void");
    }

    @Override // X.InterfaceC21649519hK
    public final void LJLLJ(Context context, boolean z, long j, final InterfaceC466570IBg interfaceC466570IBg) {
        com.bytedance.applog.AppLog.resetDidWhenSwitchChildMode(context, z, j, new InterfaceC466510IBa() { // from class: X.0IBW
            @Override // X.InterfaceC466510IBa
            public final void onTimeout() {
                interfaceC466570IBg.onTimeout();
            }

            @Override // X.InterfaceC466510IBa
            public final void LIZ(C466030I9e c466030I9e) {
                if (c466030I9e != null) {
                    interfaceC466570IBg.LIZ();
                } else {
                    interfaceC466570IBg.LIZ();
                }
            }
        });
    }

    @Override // X.InterfaceC21649519hK
    public void onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (!"event_v3".equalsIgnoreCase(str)) {
            if (jSONObject != null) {
                if (jSONObject.optInt("_event_v3") != 1) {
                    try {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } catch (ConcurrentModificationException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.com.app1.NewAppLogBdtrackerImpl", "oe", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                        try {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AppLogNewUtils.copyJson(jSONObject));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.NewAppLogBdtrackerImpl", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.NewAppLogBdtrackerImpl", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            com.bytedance.applog.AppLog.getInstance().LJZI(j, j2, str, str2, str3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return;
        }
        jSONObject.remove("_event_v3");
        jSONObject.remove("event_v3_reserved_field_time_stamp");
        jSONObject.remove("ab_sdk_version");
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (ConcurrentModificationException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.NewAppLogBdtrackerImpl", "oe", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
            try {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AppLogNewUtils.copyJson(jSONObject));
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.com.app1.NewAppLogBdtrackerImpl", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.com.app1.NewAppLogBdtrackerImpl", "oe", "java/lang/Throwable", ProfileManager.VERSION);
        }
        com.bytedance.applog.AppLog.getInstance().LJJIJL(str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
