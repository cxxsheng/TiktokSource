package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackLogHandler;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.util.StorageUtil;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492990JEw implements InterfaceC493170JFo {
    public static final String LJ;
    public final MiniAppContext LIZ;
    public BufferedWriter LIZIZ;
    public PerformanceService LIZJ;
    public TransmitHandler LIZLLL;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(StorageUtil.getExternalCacheDir(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()));
        sb.append("/TT/feedback/performance.txt");
        LJ = StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC493170JFo
    public final void log() {
        if (((FeedbackLogHandler) this.LIZ.getService(FeedbackLogHandler.class)).getSwitch() && this.LIZIZ != null) {
            if (this.LIZLLL == null) {
                TransmitHandler transmitHandler = new TransmitHandler(HandlerThreadUtil.getBackgroundHandlerThread().getLooper());
                QmiHandler.setName2(transmitHandler, "PerformanceLogger_log_mLoggerHandler");
                this.LIZLLL = transmitHandler;
            }
            PerformanceService performanceService = this.LIZJ;
            if (performanceService != null) {
                performanceService.openDebugMode();
                this.LIZLLL.post(new Runnable() { // from class: X.0JEx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException, IOException {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        PerformanceEntity lastPerformanceEntity = this.a.LIZJ.getLastPerformanceEntity();
                        C492990JEw c492990JEw = this.a;
                        c492990JEw.getClass();
                        if (lastPerformanceEntity == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        } else {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("mp_id", c492990JEw.LIZ.getAppInfo().getAppId());
                                jSONObject.put("_param_for_special", "micro_app");
                                jSONObject.put("lib_version", ((JsRuntimeService) c492990JEw.LIZ.getService(JsRuntimeService.class)).getBaseBundleVerString());
                                PerformanceEntity.RouteRenderInfo routeRenderInfo = lastPerformanceEntity.routerRenderInfo;
                                if (routeRenderInfo != null) {
                                    jSONObject.put("avg_router_time", routeRenderInfo.renderTime());
                                }
                                PerformanceEntity.CpuInfo cpuInfo = lastPerformanceEntity.cpuInfo;
                                if (cpuInfo != null) {
                                    jSONObject.put("avg_cpu_ratio", cpuInfo.cpuRate);
                                }
                                PerformanceEntity.FpsInfo fpsInfo = lastPerformanceEntity.fpsInfo;
                                if (fpsInfo != null) {
                                    jSONObject.put("avg_fps", fpsInfo.fps());
                                }
                                PerformanceEntity.MemoryInfo memoryInfo = lastPerformanceEntity.memoryInfo;
                                if (memoryInfo != null) {
                                    jSONObject.put("max_memory_allocation", memoryInfo.javaHeapMaxSize);
                                    jSONObject.put("avg_memory_ratio", memoryInfo.memoryUsedRate());
                                    jSONObject.put("avg_dalvik_pss", memoryInfo.dalvikPss);
                                    jSONObject.put("avg_native_pss", memoryInfo.nativePss);
                                    jSONObject.put("avg_total_pss", memoryInfo.totalPss);
                                    jSONObject.put("avg_other_pss", memoryInfo.otherPss);
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.per16", "createPerformanceLog", "org/json/JSONException", ProfileManager.VERSION);
                                BdpLogger.e("tma_PerformanceLogger", e);
                            }
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                            try {
                                this.a.LIZIZ.write(C0JEF.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.fee2.PerformanceLogger$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                BdpLogger.printStacktrace(e2);
                            }
                        }
                        this.a.LIZLLL.postDelayed(this, 1000L);
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC493170JFo
    public final void stop() throws IOException {
        try {
            PerformanceService performanceService = this.LIZJ;
            if (performanceService != null) {
                performanceService.closeDebugMode();
            }
            TransmitHandler transmitHandler = this.LIZLLL;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            BufferedWriter bufferedWriter = this.LIZIZ;
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                this.LIZIZ.close();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.per16", "sto", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
    }

    @Override // X.InterfaceC493170JFo
    public final void init() {
        this.LIZJ = (PerformanceService) this.LIZ.getService(PerformanceService.class);
        try {
            File file = new File(LJ);
            if (file.exists()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            } else if (file.createNewFile()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.per16", "in", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
    }

    public C492990JEw(MiniAppContext miniAppContext) {
        this.LIZ = miniAppContext;
    }
}
