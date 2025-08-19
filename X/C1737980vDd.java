package X;

import Y.ACallableS421S0100000_34;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMFpsConfig;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorExp;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorSetting;
import com.ss.android.ugc.aweme.im.abtest.MonitorConfig;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImChatFpsThreshold;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1737980vDd {
    public static final /* synthetic */ int LJIIJ = 0;
    public final FpsTracer LIZ;
    public final String LIZIZ;
    public final InterfaceC1737920vDX LIZJ;
    public final C1281970jM8 LIZLLL;
    public final C1281950jM6 LJ;
    public Map<Integer, Long> LJFF;
    public double LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;

    public void LIZ(Map<String, String> map) {
        throw null;
    }

    public void LIZJ() {
        this.LJIIIZ = System.currentTimeMillis() - this.LJIIIIZZ;
        InterfaceC1737920vDX interfaceC1737920vDX = this.LIZJ;
        if (interfaceC1737920vDX != null) {
            interfaceC1737920vDX.stop();
        }
        this.LIZ.stop();
        C1738040vDj.LIZ();
        this.LJII = false;
    }

    public void LIZIZ() {
        this.LJIIIIZZ = System.currentTimeMillis();
        C1866520yYx.LIZ(new ALambdaS918S0100000_34(this, 898));
        C1738040vDj.LIZIZ();
        InterfaceC1737920vDX interfaceC1737920vDX = this.LIZJ;
        if (interfaceC1737920vDX != null) {
            interfaceC1737920vDX.start();
        }
        this.LIZ.start();
        this.LJII = true;
    }

    public C1737980vDd(FpsTracer fpsTracer, String scene, InterfaceC1737920vDX interfaceC1737920vDX) {
        Intrinsics.checkNotNullParameter(fpsTracer, "fpsTracer");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = fpsTracer;
        this.LIZIZ = scene;
        this.LIZJ = interfaceC1737920vDX;
        C1281970jM8 c1281970jM8 = new C1281970jM8();
        c1281970jM8.LIZJ = true;
        this.LIZLLL = c1281970jM8;
        C1281950jM6 c1281950jM6LIZ = C1282060jMH.LIZ(C1740710vI2.LIZJ());
        c1281950jM6LIZ.LJJI(c1281970jM8);
        this.LJ = c1281950jM6LIZ;
        this.LJI = -1.0d;
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = -2L;
        fpsTracer.setDropFrameCallback(new FpsTracer.IDropFrameCallback() { // from class: X.0vDg
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
            public final void LIZ(final JSONObject jsonObject) {
                final C1737980vDd c1737980vDd = this.LIZ;
                Intrinsics.checkNotNull(jsonObject);
                c1737980vDd.getClass();
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                ImThreadManager.LIZLLL().scheduleDirect(new Runnable() { // from class: X.0vDe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        String strValueOf;
                        String str;
                        final Iterator<String> itKeys;
                        C1737980vDd c1737980vDd2 = c1737980vDd;
                        final JSONObject jSONObject = jsonObject;
                        final String scene2 = c1737980vDd2.LIZIZ;
                        Iterator<String> itKeys2 = jSONObject.keys();
                        if (itKeys2 != null) {
                            int i = 0;
                            int i2 = 0;
                            int i3 = 0;
                            int i4 = 0;
                            int i5 = 0;
                            int i6 = 0;
                            while (itKeys2.hasNext()) {
                                String next = itKeys2.next();
                                Intrinsics.checkNotNull(next);
                                int i7 = Integer.parseInt(next);
                                int iOptInt = jSONObject.optInt(next);
                                if (iOptInt > 0) {
                                    if (i3 < i7) {
                                        i3 = i7;
                                    }
                                    if (i7 >= 3) {
                                        if (i7 < 7) {
                                            i6++;
                                        } else {
                                            i5++;
                                        }
                                    } else {
                                        if (i7 != 0) {
                                        }
                                        i4 += iOptInt;
                                    }
                                    C961210b0m c961210b0m = (C961210b0m) ImChatFpsThreshold.LIZIZ.getValue();
                                    if (c961210b0m == null) {
                                        c961210b0m = ImChatFpsThreshold.LIZ;
                                    }
                                    if (i7 < c961210b0m.LIZIZ()) {
                                        i += iOptInt;
                                    } else {
                                        i2 += iOptInt;
                                    }
                                    i4 += iOptInt;
                                }
                            }
                            long j = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZIZ;
                            long j2 = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZ;
                            int i8 = i + i2;
                            if (i8 == 0) {
                                i8 = 1;
                            }
                            c1737980vDd2.LJ.LJJI(c1737980vDd2.LIZLLL);
                            c1737980vDd2.LJ.LJIIJJI();
                            HashMap map = new HashMap();
                            map.put(Scene.SCENE_SERVICE, scene2);
                            float f = i8;
                            float f2 = i4;
                            map.put("lost_rate", String.valueOf(f / f2));
                            float f3 = i2;
                            map.put("serious_rate", String.valueOf(f3 / f2));
                            map.put("serious_prop", String.valueOf(f3 / f));
                            map.put("drop_max", String.valueOf(i3));
                            map.put("cpu_rate", String.valueOf(c1737980vDd2.LJ.LJIIL()));
                            map.put("memory_rate", String.valueOf((j2 - j) / j2));
                            map.put("memory_free", String.valueOf(j));
                            double d = c1737980vDd2.LJI;
                            PlatformAbility.LIZIZ.getPerfOpt().LJIIJJI();
                            if (d > 60) {
                                strValueOf = "60";
                            } else {
                                strValueOf = String.valueOf(((int) (c1737980vDd2.LJI * 100)) / 100.0d);
                            }
                            map.put("ui_fps", strValueOf);
                            map.put("drop7", String.valueOf(i5));
                            map.put("drop3", String.valueOf(i6));
                            if (c1737980vDd2.LIZJ != null) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            map.put("use_jarvis", str);
                            map.put("time_cost", String.valueOf(c1737980vDd2.LJIIIZ));
                            float f4 = 1000;
                            map.put("drop_ratio", String.valueOf((i3 / c1737980vDd2.LJIIIZ) * f4));
                            map.put("drop_ratio3", String.valueOf(((((i6 * 16) * 3) + ((i5 * 16) * 7)) / c1737980vDd2.LJIIIZ) * f4));
                            map.put("drop_ratio7", String.valueOf((((i5 * 16) * 7) / c1737980vDd2.LJIIIZ) * f4));
                            ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                            for (Map.Entry entry : ImExceptionMonitor.LJIIL().entrySet()) {
                                map.put(entry.getKey(), entry.getValue());
                            }
                            c1737980vDd2.LIZ(map);
                            ImExceptionMonitor imExceptionMonitor2 = ImExceptionMonitor.LIZ;
                            Intrinsics.checkNotNullParameter(scene2, "scene");
                            MonitorConfig monitorConfig = ImExceptionMonitorSetting.LIZ;
                            if (ImExceptionMonitorExp.LIZ() && (ImExceptionMonitorSetting.LIZJ().getEnable() & 4) == 4 && (itKeys = jSONObject.keys()) != null) {
                                imExceptionMonitor2.LJII(new Runnable() { // from class: X.14Tm
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws NumberFormatException {
                                        int frameSeriousLostXThreshold;
                                        int frameSeriousLostXCount;
                                        double frameSeriousLostRate;
                                        IMFpsConfig imFpsConfig = ImExceptionMonitorSetting.LIZJ().getImFpsConfig();
                                        int frameSeriousLostRateThreshold = 14;
                                        if (imFpsConfig != null) {
                                            frameSeriousLostXThreshold = imFpsConfig.getFrameSeriousLostXThreshold();
                                        } else {
                                            frameSeriousLostXThreshold = 14;
                                        }
                                        IMFpsConfig imFpsConfig2 = ImExceptionMonitorSetting.LIZJ().getImFpsConfig();
                                        if (imFpsConfig2 != null) {
                                            frameSeriousLostXCount = imFpsConfig2.getFrameSeriousLostXCount();
                                        } else {
                                            frameSeriousLostXCount = 2;
                                        }
                                        IMFpsConfig imFpsConfig3 = ImExceptionMonitorSetting.LIZJ().getImFpsConfig();
                                        if (imFpsConfig3 != null) {
                                            frameSeriousLostRateThreshold = imFpsConfig3.getFrameSeriousLostRateThreshold();
                                        }
                                        IMFpsConfig imFpsConfig4 = ImExceptionMonitorSetting.LIZJ().getImFpsConfig();
                                        if (imFpsConfig4 != null) {
                                            frameSeriousLostRate = imFpsConfig4.getFrameSeriousLostRate();
                                        } else {
                                            frameSeriousLostRate = 0.03d;
                                        }
                                        int i9 = 0;
                                        int i10 = 0;
                                        int i11 = 0;
                                        while (itKeys.hasNext()) {
                                            String next2 = itKeys.next();
                                            Intrinsics.checkNotNull(next2);
                                            int i12 = Integer.parseInt(next2);
                                            int iOptInt2 = jSONObject.optInt(next2);
                                            if (iOptInt2 > 0) {
                                                if (i12 >= frameSeriousLostXThreshold) {
                                                    i11 += iOptInt2;
                                                }
                                                i10 += iOptInt2;
                                                if (i12 >= frameSeriousLostRateThreshold) {
                                                    i9 += iOptInt2;
                                                }
                                            }
                                        }
                                        double d2 = (i9 * 1.0d) / i10;
                                        if (i11 >= frameSeriousLostXCount || d2 >= frameSeriousLostRate) {
                                            ImExceptionMonitor imExceptionMonitor3 = ImExceptionMonitor.LIZ;
                                            HashMap map2 = new HashMap();
                                            map2.put("fps_scene", scene2);
                                            map2.put("fps_drop_x_count", String.valueOf(i11));
                                            map2.put("fps_drop_x_rate", String.valueOf(d2));
                                            imExceptionMonitor3.LJII(new RunnableC20313514Tq(map2, 3));
                                        }
                                    }
                                });
                            }
                        }
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            }
        });
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0vDh
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(double d) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fps: ");
                sb.append(d);
                sb.append(' ');
                IMLog.LIZIZ("yyyyyyyyyyy", StringBuilderCache.release(sb));
                this.LIZ.LJI = d;
            }
        });
        ImTask.callInBackground("ImChatFpsHelper_init", new ACallableS421S0100000_34(this, 51));
    }
}
