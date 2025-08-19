package X;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20313514Tq implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Map<String, String> a;
    public final /* synthetic */ int b;

    public RunnableC20313514Tq(Map<String, String> map, int i) {
        this.a = map;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        String string2;
        String string3;
        String string4;
        float fFreeMemory;
        Integer numValueOf;
        String str = this.a.get("im_user_tag");
        int i = 0;
        if (str == null || str.length() == 0) {
            Map<String, String> map = this.a;
            ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
            map.putAll(ImExceptionMonitor.LJIIL());
        }
        this.a.put("session_id", ImExceptionMonitor.LJIIJ);
        Map<String, String> map2 = this.a;
        ImExceptionMonitor.LJIIL++;
        map2.put("count", String.valueOf(ImExceptionMonitor.LJIIL));
        this.a.put("type", String.valueOf(this.b));
        String str2 = this.a.get("im_active_state");
        if (str2 == null || str2.length() == 0) {
            ImExceptionMonitor imExceptionMonitor2 = ImExceptionMonitor.LIZ;
            C14TH c14thLJIIJJI = ImExceptionMonitor.LJIIJJI();
            this.a.put("im_active_state", String.valueOf(c14thLJIIJJI.LIZ));
            this.a.put("page_scene", c14thLJIIJJI.LIZJ);
            Map<String, String> map3 = this.a;
            C14TG c14tg = c14thLJIIJJI.LJ;
            String str3 = "";
            if (c14tg == null || (string = Long.valueOf(c14tg.LIZIZ).toString()) == null) {
                string = "";
            }
            map3.put("msg_count", string);
            Map<String, String> map4 = this.a;
            C14TG c14tg2 = c14thLJIIJJI.LJ;
            if (c14tg2 == null || (string2 = Long.valueOf(c14tg2.LIZJ).toString()) == null) {
                string2 = "";
            }
            map4.put("msg_qps_count", string2);
            Map<String, String> map5 = this.a;
            C14TF c14tf = c14thLJIIJJI.LJFF;
            if (c14tf == null || (string3 = Long.valueOf(c14tf.LIZIZ).toString()) == null) {
                string3 = "";
            }
            map5.put("net_count", string3);
            Map<String, String> map6 = this.a;
            C14TF c14tf2 = c14thLJIIJJI.LJFF;
            if (c14tf2 != null && (string4 = Long.valueOf(c14tf2.LIZJ).toString()) != null) {
                str3 = string4;
            }
            map6.put("net_qps_count", str3);
        }
        if (this.b != 1) {
            this.a.put("app_launch_interval", String.valueOf(SystemClock.uptimeMillis() - ImExceptionMonitor.LJIIJJI));
            String str4 = this.a.get("cpu_usage");
            if (str4 == null || str4.length() == 0) {
                ImExceptionMonitor imExceptionMonitor3 = ImExceptionMonitor.LIZ;
                ImExceptionMonitor.LJIIJ().LJIIJJI();
                this.a.put("cpu_usage", String.valueOf(ImExceptionMonitor.LJIIJ().LJIIL()));
                this.a.put("cpu_speed", String.valueOf(ImExceptionMonitor.LJIIJ().LJIIIZ()));
            }
            Map<String, String> map7 = this.a;
            try {
                Runtime runtime = Runtime.getRuntime();
                fFreeMemory = ((runtime.totalMemory() - runtime.freeMemory()) * 100.0f) / runtime.maxMemory();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.mon.ImExceptionMonitor", "getJavaMemoryUseRate", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZJ(IMModuleTag.IM_EXCEPTION_MONITOR, "e:" + e);
                fFreeMemory = 0.0f;
            }
            map7.put("java_mem_usage", String.valueOf(fFreeMemory));
            Map<String, String> map8 = this.a;
            ImExceptionMonitor imExceptionMonitor4 = ImExceptionMonitor.LIZ;
            try {
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    Object systemService = topActivity.getSystemService("activity");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    long j = memoryInfo.availMem;
                    long j2 = 1024;
                    i = (int) ((j / j2) / j2);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.mon.ImExceptionMonitor", "getAvailablePhysicalMemory", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZJ(IMModuleTag.IM_EXCEPTION_MONITOR, "e:" + e2);
            }
            map8.put("available_memory", String.valueOf(i));
            Map<String, String> map9 = this.a;
            Set setKeySet = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).keySet();
            if (setKeySet != null) {
                numValueOf = Integer.valueOf(setKeySet.size());
            } else {
                numValueOf = null;
            }
            map9.put("cache_conv_count", String.valueOf(numValueOf));
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_EXCEPTION_MONITOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportException: ");
        sb.append(this.a);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1866710yZG.LJFF("im_exception_monitor", this.a);
    }
}
