package X;

import android.os.SystemClock;
import android.view.FrameMetrics;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jVN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1287700jVN {
    public static boolean LJIIZILJ;
    public static C1287670jVK LJIJ;
    public final String LIZ;
    public volatile boolean LIZIZ;
    public C1287780jVV LIZJ;
    public FpsTracer.IFPSCallBack LIZLLL;
    public volatile FpsTracer.IDropFrameCallback LJ;
    public volatile InterfaceC1287800jVX LJFF;
    public LinkedList<Integer> LJI;
    public LinkedList<FrameMetrics> LJII;
    public final HashMap<String, String> LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public Window LJIILIIL;
    public boolean LJIILJJIL;
    public final JSONObject LJIILL;
    public boolean LJIILLIIL;

    public C1287700jVN() {
        throw null;
    }

    public final synchronized void LJFF() {
        final C1287670jVK c1287670jVK = LJIJ;
        if (c1287670jVK != null) {
            MainThreadMonitor.LJJII.LJIILIIL.LIZ(new Runnable() { // from class: X.0jVU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1287670jVK.a.remove(this);
                }
            });
            if (this.LIZIZ) {
                SystemClock.uptimeMillis();
                LIZIZ();
                this.LIZIZ = false;
            }
        }
        FpsTracer.removeScene(this.LIZ);
    }

    public void LIZIZ() {
        synchronized (this) {
            if (this.LJI.isEmpty()) {
                return;
            }
            final LinkedList<Integer> linkedList = this.LJI;
            final LinkedList<FrameMetrics> linkedList2 = this.LJII;
            this.LJI = new LinkedList<>();
            this.LJII = new LinkedList<>();
            final C1287780jVV c1287780jVV = this.LIZJ;
            this.LIZJ = new C1287780jVV();
            final HashMap map = new HashMap();
            map.putAll(this.LJIIIIZZ);
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jVM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        if (ListUtils.isEmpty(linkedList)) {
                            return;
                        }
                        float f = C1289940jYz.LIZ;
                        int i = C1289940jYz.LIZIZ;
                        int i2 = i - 1;
                        int i3 = i2 + 1;
                        int[] iArr = new int[i3];
                        int[] iArr2 = new int[i3];
                        int i4 = 0;
                        int i5 = 0;
                        int iIntValue = 0;
                        int iIntValue2 = 0;
                        for (Integer num : linkedList) {
                            int iIntValue3 = num.intValue() / ((int) (f * 100.0f));
                            if (iIntValue3 > 0) {
                                i5 += iIntValue3;
                            }
                            if (num.intValue() >= 833.0d) {
                                iIntValue += num.intValue() / 100;
                            }
                            int iMax = Math.max(Math.min(iIntValue3, i2), i4);
                            iArr[iMax] = iArr[iMax] + 1;
                            iArr2[iMax] = (int) (iArr2[iMax] + (num.intValue() / 100.0d));
                            iIntValue2 += num.intValue() / 100;
                            i4 = 0;
                        }
                        int size = ((linkedList.size() * 100) * i) / (linkedList.size() + i5);
                        C1287700jVN c1287700jVN = this.e;
                        Map map2 = map;
                        float f2 = (float) (size / 100.0d);
                        FpsTracer.IFPSCallBack iFPSCallBack = c1287700jVN.LIZLLL;
                        if (iFPSCallBack != null) {
                            iFPSCallBack.fpsCallBack(f2);
                        }
                        if (!c1287700jVN.LJIILLIIL) {
                            C1287650jVI c1287650jVI = C1287790jVW.LIZ;
                            String str = c1287700jVN.LIZ;
                            c1287650jVI.getClass();
                            AsyncEventManager.getInstance().post(new RunnableC1287660jVJ(c1287650jVI, str, map2, f2));
                        }
                        int size2 = (int) ((linkedList.size() + i5) * f);
                        JSONObject jSONObject = new JSONObject();
                        for (int i6 = 0; i6 <= i2; i6++) {
                            if (iArr[i6] > 0) {
                                jSONObject.put(String.valueOf(i6), iArr[i6]);
                            }
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        for (int i7 = 0; i7 <= i2; i7++) {
                            if (iArr2[i7] > 0.1d) {
                                jSONObject2.put(String.valueOf(i7), iArr2[i7]);
                            }
                        }
                        if (this.e.LJ != null) {
                            this.e.LJ.LIZ(JsonUtils.copyJson(jSONObject));
                        }
                        if (this.e.LJFF != null) {
                            InterfaceC1287800jVX interfaceC1287800jVX = this.e.LJFF;
                            C1287780jVV c1287780jVV2 = c1287780jVV;
                            interfaceC1287800jVX.LIZIZ(c1287780jVV2.LIZ, c1287780jVV2.LIZIZ);
                        }
                        this.e.getClass();
                        if (this.e.LJIILLIIL) {
                            return;
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(Scene.SCENE_SERVICE, this.e.LIZ);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("total_scroll_time", iIntValue2);
                        jSONObject4.put("dur", size2);
                        jSONObject4.put("hitch_dur_dic", jSONObject2);
                        jSONObject4.put("hitch_dur", iIntValue);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.e.LJIIIZ);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(this.e.LJIIJ);
                        jSONObject4.put("velocity", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.e.LJIIJJI);
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb2.append(this.e.LJIIL);
                        jSONObject4.put("distance", StringBuilderCache.release(sb2));
                        jSONObject4.put("frame_count", linkedList.size());
                        jSONObject4.put("drop_count", i5);
                        JSONObject jSONObject5 = this.e.LJIILL;
                        if (jSONObject5 != null) {
                            jSONObject4.put(MiPushMessage.KEY_EXTRA, jSONObject5);
                        }
                        jSONObject4.put("drop_time_rate", 1.0f - ((linkedList.size() * 1.0f) / ((int) (iIntValue2 / f))));
                        PerfData perfData = new PerfData("fps_drop", this.e.LIZ, jSONObject, jSONObject3, jSONObject4);
                        C1285770jSG.LIZ(perfData, true);
                        perfData.LIZLLL.put("refresh_rate", i);
                        Map map3 = map;
                        if (map3 != null && !map3.isEmpty()) {
                            for (Map.Entry entry : map.entrySet()) {
                                perfData.LIZLLL.put((String) entry.getKey(), entry.getValue());
                            }
                        }
                        C1284700jQX.LJI().LIZIZ(perfData);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.tra2.fp.RealFpsTracer$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        if (ApmContext.isDebugMode()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            });
        }
    }

    public final void LJ() {
        if (this.LIZIZ) {
            return;
        }
        if (!this.LJIILJJIL) {
            if (ApmContext.isNeedSalvage()) {
                if (!C1285970jSa.LIZIZ("fps_drop", this.LIZ) && !C1285970jSa.LIZIZ("fps", this.LIZ) && !LJIIZILJ) {
                    return;
                }
            } else {
                return;
            }
        }
        MainThreadMonitor mainThreadMonitor = MainThreadMonitor.LJJII;
        if (!mainThreadMonitor.LJIJ) {
            mainThreadMonitor.LIZLLL(LJIJ);
        }
        this.LJIIIZ = 0.0f;
        this.LJIIJ = 0.0f;
        this.LJIIJJI = 0.0f;
        this.LJIIL = 0.0f;
        if (LJIJ != null) {
            this.LIZIZ = true;
            final C1287670jVK c1287670jVK = LJIJ;
            c1287670jVK.getClass();
            mainThreadMonitor.LJIILIIL.LIZ(new Runnable() { // from class: X.0jVS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C1287670jVK.e) {
                        if (!c1287670jVK.a.contains(this)) {
                            c1287670jVK.a.add(this);
                            return;
                        }
                        return;
                    }
                    c1287670jVK.a.add(this);
                }
            });
        }
        FpsTracer.addScene(this.LIZ);
        SystemClock.uptimeMillis();
        this.LIZIZ = true;
    }

    public void LIZJ(FpsTracer.IFPSCallBack iFPSCallBack) {
        this.LIZLLL = iFPSCallBack;
    }

    public C1287700jVN(String str) {
        this(str, true, null);
    }

    public void LIZ(long j) {
        if (j < 0) {
            return;
        }
        synchronized (this) {
            if (this.LJI.size() > 20000) {
                if (LJIJ != null && C1287670jVK.e) {
                    LJFF();
                } else {
                    this.LJI.poll();
                }
            }
            this.LJI.add(Integer.valueOf(((int) j) * 100));
        }
    }

    public final void LIZLLL(Window window) {
        this.LJIILIIL = window;
        if (window != null) {
            MainThreadMonitor mainThreadMonitor = MainThreadMonitor.LJJII;
            if (!mainThreadMonitor.LJIILLIIL.containsKey(window)) {
                Window window2 = this.LJIILIIL;
                try {
                    window2.setCallback(new C1287710jVO(mainThreadMonitor, window2.getCallback(), window2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "addInputEventInfo", "java/lang/Exception", ProfileManager.VERSION);
                }
                mainThreadMonitor.LIZJ(this.LJIILIIL, ActivityLifeObserver.getInstance().getTopActivityClassName());
            }
        }
    }

    public C1287700jVN(String str, boolean z, JSONObject jSONObject) {
        this.LIZJ = new C1287780jVV();
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = 0.0f;
        this.LJIIJ = 0.0f;
        this.LJIIJJI = 0.0f;
        this.LJIIL = 0.0f;
        this.LIZ = str;
        this.LJIILJJIL = z;
        this.LJIILL = jSONObject;
        this.LJI = new LinkedList<>();
        this.LJII = new LinkedList<>();
    }
}
