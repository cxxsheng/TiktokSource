package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.constant.MonitorGlobalSp;
import com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.net.TTNetSettingRequestService;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1GWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337871GWo implements IHybridSettingManager {
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public PthreadTimer LJ;
    public AbstractC2337781GWf LJFF;
    public final HybridSettingInitConfig LJI;
    public final ExecutorService LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public volatile C2337881GWp LIZ = new C2337881GWp();

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final HybridSettingInitConfig getInitConfig() {
        return this.LJI;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void loopUpdate() {
        LIZIZ(false);
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final int getDuration() {
        if (this.LIZ != null) {
            return this.LIZ.LIZLLL;
        }
        return 600;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final long getSettingId() {
        if (this.LIZ != null) {
            return this.LIZ.LJ;
        }
        return 0L;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final long getUpdateTime() {
        if (this.LIZ != null) {
            return this.LIZ.LIZJ;
        }
        return 0L;
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final Map<String, Integer> getAllEventSample() {
        if (this.LIZ.LJFF != null) {
            return this.LIZ.LJFF;
        }
        return new HashMap();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final BidInfo getBidInfo() {
        if (this.LIZ != null && this.LIZ.LIZ != null) {
            return this.LIZ.LIZ;
        }
        return new BidInfo();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final CheckFilter getCheckFilter() {
        if (this.LIZ.LJII != null) {
            return this.LIZ.LJII;
        }
        return new CheckFilter();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final Set<String> getHostWhiteSet() {
        if (this.LIZ.LJI != null) {
            return this.LIZ.LJI;
        }
        return new HashSet();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final List<C2338481GYx> getRexList() {
        if (this.LIZ != null && this.LIZ.LIZ != null && this.LIZ.LIZ.regexList != null) {
            return this.LIZ.LIZ.regexList;
        }
        return new ArrayList();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final SwitchConfig getSwitch() {
        if (this.LIZ != null && this.LIZ.LIZIZ != null) {
            return this.LIZ.LIZIZ;
        }
        return new SwitchConfig();
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void parseSettings() {
        try {
            this.LIZLLL.submit(new Runnable() { // from class: X.1GWs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2337881GWp c2337881GWpLIZIZ = this.a.LJFF.LIZIZ();
                    if (c2337881GWpLIZIZ != null) {
                        this.a.LIZ = c2337881GWpLIZIZ;
                    }
                    C2337811GWi.LIZ.getClass();
                    C2337801GWh.LIZIZ();
                    this.a.LIZJ = false;
                    MonitorLog.i("HybridSettingRequestService", "host parse settings");
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.hyb9", "paset1", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void LIZ() {
        if (this.LJFF == null) {
            HybridSettingInitConfig hybridSettingInitConfig = this.LJI;
            try {
                Field declaredField = TTNetInit.class.getDeclaredField("sNotifiedColdStartFinsish");
                declaredField.setAccessible(true);
                if (declaredField.getBoolean(null)) {
                    this.LJFF = new TTNetSettingRequestService(hybridSettingInitConfig);
                    MonitorLog.i("HybridSettingRequestService_init", "setting request use ttnet");
                } else {
                    this.LJFF = new C2337771GWe(hybridSettingInitConfig);
                    MonitorLog.i("HybridSettingRequestService_init", "setting request use default cause by ttnet not init");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.hyb9", "det8reser", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException("startup_handle", th);
                this.LJFF = new C2337771GWe(hybridSettingInitConfig);
                MonitorLog.e("HybridSettingRequestService_init", "setting request use default cause by Throwable");
            }
        }
    }

    public C2337871GWo(HybridSettingInitConfig hybridSettingInitConfig) {
        this.LJI = hybridSettingInitConfig;
    }

    public final void LIZIZ(final boolean z) {
        try {
            this.LIZLLL.submit(new Runnable() { // from class: X.1GWl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.LIZ();
                    C2337881GWp c2337881GWpLIZ = this.b.LJFF.LIZ();
                    if (c2337881GWpLIZ != null) {
                        this.b.LIZ = c2337881GWpLIZ;
                        C2337811GWi.LIZ.getClass();
                        C2337801GWh.LIZ();
                        MonitorLog.d("HybridSettingRequestService", this.b.LIZ.LIZIZ.toString());
                        MonitorLog.i("HybridSettingRequestService_update", "monitor setting update succeeded");
                        C2337871GWo c2337871GWo = this.b;
                        c2337871GWo.updateForDuration(c2337871GWo.LIZ.LIZLLL);
                    } else {
                        MonitorLog.e("HybridSettingRequestService_update", "monitor setting update failed");
                        this.b.updateForDuration(600);
                    }
                    if (!this.b.LIZJ) {
                        C2337881GWp c2337881GWpLIZIZ = this.b.LJFF.LIZIZ();
                        if (c2337881GWpLIZIZ != null) {
                            this.b.LIZ = c2337881GWpLIZIZ;
                        }
                        C2337811GWi.LIZ.getClass();
                        C2337801GWh.LIZIZ();
                    }
                    if (z) {
                        HashMap map = new HashMap();
                        map.put("setting_id", String.valueOf(this.b.LIZ.LJ));
                        InternalWatcher.LIZ(null, "startup_init", map, null);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("_loopUpdate JsonOptConfig.isJsonOptEnable(): ");
                    sb.append(C1563820qgj.LIZ);
                    MonitorLog.d("HybridSettingRequestService", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("_loopUpdate cost: ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    MonitorLog.d("HybridSettingRequestService", StringBuilderCache.release(sb2));
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.hyb9", "loou", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void updateForDuration(int i) {
        if (i > 0) {
            if (this.LJ == null) {
                this.LJ = new PthreadTimer("HybridSettingManagerImpl");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor setting update after ");
            sb.append(i);
            sb.append(" secs");
            MonitorLog.i("HybridSettingRequestService_update", StringBuilderCache.release(sb));
            this.LJ.schedule(new TransmitTimerTask() { // from class: X.1A92
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        this.b.LIZIZ(false);
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, i * 1000);
        }
    }

    @Override // com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager
    public final void init(Context context, boolean z) {
        if (context == null) {
            MonitorLog.e("HybridSettingRequestService_init", "init error, no context");
            return;
        }
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LIZJ = z;
        try {
            this.LIZLLL.submit(new Runnable() { // from class: X.1GWk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLIZIZ;
                    C2337881GWp c2337881GWpLIZIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.a.LIZ();
                    AbstractC2337781GWf abstractC2337781GWf = this.a.LJFF;
                    abstractC2337781GWf.getClass();
                    try {
                        String strLIZLLL = MonitorGlobalSp.LIZLLL("monitor_setting_response", "");
                        C2337881GWp c2337881GWpResToResponseStepOne = ConvertUtil.resToResponseStepOne(strLIZLLL);
                        MonitorGlobalSp.LIZIZ("monitor_setting_response_fetch_time");
                        if (!C1563820qgj.LIZ) {
                            abstractC2337781GWf.LIZJ = strLIZLLL;
                            abstractC2337781GWf.LIZIZ = c2337881GWpResToResponseStepOne;
                        }
                        if (c2337881GWpResToResponseStepOne != null) {
                            this.a.LIZ = c2337881GWpResToResponseStepOne;
                            C2337811GWi.LIZ.getClass();
                            C2337801GWh.LIZ();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.abs10", "steonefloc", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException("startup_handle", th);
                    }
                    if (!this.a.LIZJ && (c2337881GWpLIZIZ = this.a.LJFF.LIZIZ()) != null) {
                        this.a.LIZ = c2337881GWpLIZIZ;
                        C2337811GWi.LIZ.getClass();
                        C2337801GWh.LIZIZ();
                    }
                    MonitorLog.i("HybridSettingRequestService", "_init from local");
                    if (this.a.LIZ.LJ != 0) {
                        this.a.LJFF.getClass();
                        iLIZIZ = (int) ((MonitorGlobalSp.LIZIZ("monitor_setting_response_fetch_time") + this.a.LIZ.LIZLLL) - (System.currentTimeMillis() / 1000));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("_init local is not null, and durationUntilUpdate is");
                        sb.append(iLIZIZ);
                        sb.append(" secs");
                        MonitorLog.i("HybridSettingRequestService", StringBuilderCache.release(sb));
                    } else {
                        iLIZIZ = 0;
                    }
                    if (iLIZIZ <= 0) {
                        MonitorLog.i("HybridSettingRequestService_init", "monitor setting init right now");
                        this.a.LIZIZ(true);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("monitor setting init after ");
                        sb2.append(iLIZIZ);
                        sb2.append(" secs");
                        MonitorLog.i("HybridSettingRequestService_init", StringBuilderCache.release(sb2));
                        HashMap map = new HashMap();
                        map.put("setting_id", String.valueOf(this.a.LIZ.LJ));
                        InternalWatcher.LIZ(null, "startup_init", map, null);
                        this.a.updateForDuration(iLIZIZ);
                    }
                    HashMap map2 = new HashMap();
                    map2.put("setting_init_type", "HybridSettingRequestService");
                    HashMap map3 = new HashMap();
                    map3.put("setting_init_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    InternalWatcher.LIZ(null, "setting_init_perf", map2, map3);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("HybridSettingManagerImpl init JsonOptConfig.isJsonOptEnable(): ");
                    sb3.append(C1563820qgj.LIZ);
                    MonitorLog.d("HybridSettingRequestService", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("HybridSettingManagerImpl init cost: ");
                    sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    MonitorLog.d("HybridSettingRequestService", StringBuilderCache.release(sb4));
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.hyb9", "in", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }
}
