package X;

import android.os.Build;
import android.view.FrameMetrics;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0jVK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287670jVK extends AbstractC1278340jGH {
    public static boolean d;
    public static boolean e;
    public final ArrayList<C1287700jVN> a = new ArrayList<>();
    public final HashMap<String, C1287720jVP> b = new HashMap<>();
    public final C1287780jVV c = new C1287780jVV();

    public C1287670jVK() {
        MainThreadMonitor.LJJII.LJ = true;
        FpsTracer.setFullFpsTracer(true);
    }

    public final void LIZIZ(long j, String str) {
        if (d && j > 0) {
            C1287720jVP c1287720jVP = this.b.get(str);
            if (c1287720jVP == null) {
                c1287720jVP = new C1287720jVP(str);
                this.b.put(str, c1287720jVP);
            }
            float f = C1289940jYz.LIZ;
            c1287720jVP.LIZIZ += j;
            int iMin = Math.min(Math.max((int) (j / f), 0), c1287720jVP.LJFF);
            int[] iArr = c1287720jVP.LJ;
            iArr[iMin] = iArr[iMin] + 1;
            c1287720jVP.LIZLLL += iMin;
            c1287720jVP.LIZJ++;
            if (c1287720jVP.LIZIZ >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                this.b.remove(str);
                try {
                    float f2 = C1289940jYz.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    for (int i = 0; i <= c1287720jVP.LJFF; i++) {
                        if (c1287720jVP.LJ[i] > 0) {
                            jSONObject.put(String.valueOf(i), c1287720jVP.LJ[i]);
                        }
                    }
                    int i2 = c1287720jVP.LIZJ;
                    int i3 = ((i2 * 100) * C1289940jYz.LIZIZ) / (i2 + c1287720jVP.LIZLLL);
                    C1287650jVI c1287650jVI = C1287790jVW.LIZ;
                    c1287650jVI.getClass();
                    AsyncEventManager.getInstance().post(new RunnableC1287660jVJ(c1287650jVI, c1287720jVP.LIZ, null, (float) (i3 / 100.0d)));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(Scene.SCENE_SERVICE, c1287720jVP.LIZ);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("total_scroll_time", c1287720jVP.LIZIZ);
                    jSONObject3.put("drop_time_rate", 1.0f - ((c1287720jVP.LIZJ * 1.0f) / ((int) (c1287720jVP.LIZIZ / f2))));
                    jSONObject3.put("refresh_rate", c1287720jVP.LJFF + 1);
                    C1284700jQX.LJI().LIZIZ(new PerfData("fps_drop", c1287720jVP.LIZ, jSONObject, jSONObject2, jSONObject3));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm.blo.tra2.FrameTracer$FrameCollectItem", "r", "java/lang/Throwable", ProfileManager.VERSION);
                }
                c1287720jVP.LIZJ = 0;
                c1287720jVP.LIZLLL = 0;
                c1287720jVP.LIZIZ = 0L;
            }
        }
    }

    @Override // X.AbstractC1275190jBC
    public final void doFrame(String str, long j, long j2) {
        super.doFrame(str, j, j2);
        if (Build.VERSION.SDK_INT >= 24) {
            return;
        }
        long j3 = j2 - j;
        LIZIZ(j3, str);
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).LIZ(j3);
        }
    }

    @Override // X.AbstractC1275190jBC
    public final void onFrameMetricsAvailable(String str, long j, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            LIZIZ(j, str);
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                this.a.get(i2).LIZ(j);
            }
        }
    }

    @Override // X.AbstractC1275190jBC
    public final void onFrameMetricsAvailable(String str, FrameMetrics frameMetrics, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            long jLJ = MainThreadMonitor.LJJII.LJ(frameMetrics);
            LIZIZ(jLJ, str);
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                this.a.get(i2).LIZ(jLJ);
            }
        }
    }
}
