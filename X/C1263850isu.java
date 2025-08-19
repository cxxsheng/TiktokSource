package X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.experiencemap.config.impl.MemoryConfig;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.lightleakcananry.leakcanary.internal.InternalAppWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0isu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263850isu extends AbstractC1261460ip3<C1263860isv, MemoryConfig> {
    public static final C1263850isu LJIIJJI = new C1263850isu();
    public Debug.MemoryInfo LIZLLL;
    public ActivityManager.MemoryInfo LJ;
    public ActivityManager LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    @Override // X.AbstractC1261460ip3
    public final List<String> LIZLLL() {
        return Arrays.asList("TimedOccasion");
    }

    @Override // X.InterfaceC1094870eUM
    public final List<Long> getIdList() {
        return Arrays.asList(Long.valueOf(C1282220jMX.LIZLLL), Long.valueOf(C1282220jMX.LJIIJJI));
    }

    @Override // X.AbstractC1261460ip3
    public final void LJFF() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        MemoryConfig memoryConfig = (MemoryConfig) this.LIZJ;
        if (memoryConfig != null) {
            Random random = new Random();
            boolean z5 = true;
            if (memoryConfig.getProcessMemSamplingRate() > 0.0d && random.nextDouble() < memoryConfig.getProcessMemSamplingRate()) {
                z = true;
            } else {
                z = false;
            }
            this.LJI = z;
            if (memoryConfig.getJavaMemSamplingRate() > 0.0d && random.nextDouble() < memoryConfig.getJavaMemSamplingRate()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.LJII = z2;
            if (memoryConfig.getSystemMemSamplingRate() > 0.0d && random.nextDouble() < memoryConfig.getSystemMemSamplingRate()) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.LJIIIIZZ = z3;
            if (memoryConfig.getAllocMemSamplingRate() > 0.0d && random.nextDouble() < memoryConfig.getAllocMemSamplingRate()) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.LJIIIZ = z4;
            if (memoryConfig.getResourceSamplingRate() <= 0.0d || random.nextDouble() >= memoryConfig.getResourceSamplingRate()) {
                z5 = false;
            }
            this.LJIIJ = z5;
        }
        this.LIZLLL = new Debug.MemoryInfo();
        this.LJ = new ActivityManager.MemoryInfo();
        Context contextLIZ = C1260390inK.LIZ();
        if (contextLIZ != null) {
            this.LJFF = (ActivityManager) contextLIZ.getSystemService("activity");
        }
    }

    @Override // X.AbstractC1261460ip3
    public final C1261580ipF LIZ(AbstractC1261590ipG abstractC1261590ipG) {
        return new C1261580ipF(C1282220jMX.LIZLLL, abstractC1261590ipG.LIZ, abstractC1261590ipG, (Map<String, String>) null);
    }

    @Override // X.AbstractC1261460ip3
    public final AbstractC1261590ipG LJ(long j) throws JSONException {
        C1263870isw c1263870isw;
        C1263880isx c1263880isx;
        int i;
        long activeViewCount;
        JSONObject jSONObject;
        ActivityManager activityManager;
        ActivityManager.MemoryInfo memoryInfo;
        Debug.MemoryInfo memoryInfo2;
        C1263860isv c1263860isv = new C1263860isv();
        c1263860isv.LIZ = j;
        JSONObject jSONObject2 = null;
        if (this.LJI && (memoryInfo2 = this.LIZLLL) != null) {
            c1263870isw = new C1263870isw();
            Debug.getMemoryInfo(memoryInfo2);
            Debug.MemoryInfo memoryInfo3 = this.LIZLLL;
            c1263870isw.LIZ = memoryInfo3.dalvikPss;
            c1263870isw.LIZIZ = memoryInfo3.nativePss;
            c1263870isw.LIZJ = memoryInfo3.otherPss;
            c1263870isw.LIZLLL = memoryInfo3.getTotalPss();
            this.LIZLLL.getTotalSwappablePss();
            c1263870isw.LJ = this.LIZLLL.getMemoryStat("summary.java-heap");
            c1263870isw.LJFF = this.LIZLLL.getMemoryStat("summary.native-heap");
            c1263870isw.LJI = this.LIZLLL.getMemoryStat("summary.code");
            c1263870isw.LJII = this.LIZLLL.getMemoryStat("summary.graphics");
            c1263870isw.LJIIIIZZ = this.LIZLLL.getMemoryStat("summary.private-other");
        } else {
            c1263870isw = null;
        }
        c1263860isv.LIZIZ = c1263870isw;
        if (this.LJII) {
            c1263880isx = new C1263880isx();
            Runtime runtime = Runtime.getRuntime();
            c1263880isx.LIZ = runtime.totalMemory() / 1024;
            c1263880isx.LIZIZ = runtime.freeMemory() / 1024;
            c1263880isx.LIZJ = runtime.maxMemory() / 1024;
        } else {
            c1263880isx = null;
        }
        c1263860isv.LIZJ = c1263880isx;
        if (this.LJIIIIZZ && (activityManager = this.LJFF) != null && (memoryInfo = this.LJ) != null) {
            try {
                activityManager.getMemoryInfo(memoryInfo);
                this.LJFF.getMemoryClass();
                this.LJFF.getLargeMemoryClass();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ja.exp9.mon.cap.mem17.MemoryCapture", "getSystemMem", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (this.LJIIIZ && C1261280iol.LIZ != null) {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("allocByte", C1262180iqD.LIZLLL());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ja.set1.exp9.ExpMapHostMetric", "getAllocInfo", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = null;
            }
            c1263860isv.LJ = jSONObject;
        }
        if (this.LJIIJ && C1261280iol.LIZ != null) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                synchronized (LightLeakCanary.LJ) {
                    if (!LightLeakCanary.LIZ) {
                        i = -1;
                    } else {
                        C1263710isg c1263710isg = C1263740isj.LIZ;
                        i = InternalAppWatcher.LIZLLL.LIZLLL;
                    }
                }
                jSONObject3.put("activitySize", i);
                jSONObject3.put("leakActivitySize", r3.LIZLLL());
                jSONObject3.put("fragmentSize", C1263780isn.LIZIZ());
                jSONObject3.put("leakFragmentSize", r3.LJ());
                long leakedViewCount = -1;
                if (JatoXL.isInited()) {
                    activeViewCount = ViewInfoManager.getInstance().getActiveViewCount();
                } else {
                    activeViewCount = -1;
                }
                jSONObject3.put("viewSize", activeViewCount);
                if (JatoXL.isInited()) {
                    leakedViewCount = ViewInfoManager.getInstance().getLeakedViewCount();
                }
                jSONObject3.put("leakViewSize", leakedViewCount);
                jSONObject2 = jSONObject3;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ja.set1.exp9.ExpMapHostMetric", "getResourceInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
            c1263860isv.LIZLLL = jSONObject2;
        }
        return c1263860isv;
    }
}
