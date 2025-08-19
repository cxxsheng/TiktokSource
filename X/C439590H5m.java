package X;

import android.os.Build;
import android.view.FrameMetrics;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439590H5m implements InterfaceC2397721Imt {
    public static final Map<String, Integer> LJII = new HashMap();
    public final DecimalFormat LIZ = new DecimalFormat("0.0");
    public final int[] LIZIZ = new int[8];
    public boolean LIZJ = false;
    public volatile boolean LIZLLL = false;
    public final CopyOnWriteArrayList<FrameMetrics> LJ = new CopyOnWriteArrayList<>();
    public String LJFF = "";
    public final WindowOnFrameMetricsAvailableListenerC439600H5n LJI = new Window.OnFrameMetricsAvailableListener() { // from class: X.0H5n
        @Override // android.view.Window.OnFrameMetricsAvailableListener
        public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
            if (!this.LIZ.LIZLLL) {
                return;
            }
            this.LIZ.LJ.add(new FrameMetrics(frameMetrics));
        }
    };

    @Override // X.InterfaceC2397721Imt
    public final String LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC2397721Imt
    public final void start() {
        this.LIZLLL = true;
        this.LJFF = "";
        Arrays.fill(this.LIZIZ, 0);
        CopyOnWriteArrayList<FrameMetrics> copyOnWriteArrayList = this.LJ;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            this.LJ.clear();
        }
    }

    @Override // X.InterfaceC2397721Imt
    public final void stop() {
        this.LIZLLL = false;
        CopyOnWriteArrayList<FrameMetrics> copyOnWriteArrayList = this.LJ;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            try {
                LJ(this.LJ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fp.at.fra9", "sto", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZJ(JSONObject jSONObject) throws JSONException {
        jSONObject.put("missed_vsync", this.LIZIZ[2]);
        jSONObject.put("slow_ui", this.LIZIZ[4]);
        jSONObject.put("slow_sync", this.LIZIZ[5]);
        jSONObject.put("slow_rt", this.LIZIZ[6]);
    }

    @Override // X.InterfaceC2397721Imt
    public final void LIZIZ(Window window) {
        if (!this.LIZJ && window != null) {
            HashMap map = (HashMap) LJII;
            map.put("total", 8);
            map.put("unknown", 0);
            map.put("input", 1);
            map.put("anim", 2);
            map.put("layout", 3);
            map.put("draw", 4);
            map.put(SyncSampleEntry.TYPE, 5);
            map.put("issue", 6);
            map.put("swap", 7);
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("FrameMetricsMonitor");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
            QmiHandler.setName2(transmitHandler, "FrameMetricsMonitorN_addFrameMetricsListener_handler");
            window.addOnFrameMetricsAvailableListener(this.LJI, transmitHandler);
            this.LIZJ = true;
        }
    }

    public final void LJ(CopyOnWriteArrayList<FrameMetrics> copyOnWriteArrayList) throws JSONException {
        int i;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        HashMap map = new HashMap(((HashMap) LJII).size());
        Iterator<FrameMetrics> it = copyOnWriteArrayList.iterator();
        while (true) {
            i = 0;
            if (it.hasNext()) {
                FrameMetrics next = it.next();
                for (Map.Entry entry : ((HashMap) LJII).entrySet()) {
                    if (map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), Long.valueOf(((Long) map.get(entry.getKey())).longValue() + next.getMetric(((Integer) entry.getValue()).intValue())));
                    } else {
                        map.put(entry.getKey(), Long.valueOf(next.getMetric(((Integer) entry.getValue()).intValue())));
                    }
                }
                int[] iArr = this.LIZIZ;
                iArr[0] = iArr[0] + 1;
                if (LIZLLL(next, SyncSampleEntry.TYPE) > 3333333) {
                    int[] iArr2 = this.LIZIZ;
                    iArr2[5] = iArr2[5] + 1;
                }
                if (Build.VERSION.SDK_INT >= 26 && next.getMetric(11) - next.getMetric(10) > 1) {
                    int[] iArr3 = this.LIZIZ;
                    iArr3[2] = iArr3[2] + 1;
                }
                if (LIZLLL(next, "issue") + LIZLLL(next, "swap") > 12500000) {
                    int[] iArr4 = this.LIZIZ;
                    iArr4[6] = iArr4[6] + 1;
                }
                if (LIZLLL(next, "anim") + LIZLLL(next, "input") + LIZLLL(next, "layout") + LIZLLL(next, "draw") > 8333333) {
                    int[] iArr5 = this.LIZIZ;
                    iArr5[4] = iArr5[4] + 1;
                }
                if (LIZLLL(next, "total") > 16666667) {
                    int[] iArr6 = this.LIZIZ;
                    iArr6[1] = iArr6[1] + 1;
                }
            } else {
                try {
                    break;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.at.fra9", "formet2sum", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            jSONObject.put((String) ((Map.Entry) it2.next()).getKey(), this.LIZ.format((((Long) r0.getValue()).longValue() * 1.0d) / 1000000.0d));
        }
        LIZJ(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("fm", jSONObject);
        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        this.LJFF = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Iterator<FrameMetrics> it3 = copyOnWriteArrayList.iterator();
        while (it3.hasNext()) {
            int metric = (int) (it3.next().getMetric(8) / 16666667);
            if (metric > i) {
                i = metric;
            }
        }
    }

    public static long LIZLLL(FrameMetrics frameMetrics, String str) {
        HashMap map = (HashMap) LJII;
        if (map.get(str) != null) {
            return frameMetrics.getMetric(((Integer) map.get(str)).intValue());
        }
        return 0L;
    }
}
