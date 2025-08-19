package X;

import Y.ARunnableS151S0000000_19;
import android.os.Debug;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Uu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791190Uu2 implements InterfaceC1288720jX1 {
    public long LIZ = -1;
    public long LIZIZ = -1;
    public int LIZJ = -1;
    public String LIZLLL = "";

    @Override // X.InterfaceC1288720jX1
    public final String LIZ(String str) {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1288720jX1
    public final void start(String str) {
        this.LIZLLL = "";
        this.LIZ = SystemClock.uptimeMillis();
        this.LIZIZ = Debug.threadCpuTimeNanos();
        this.LIZJ = Thread.activeCount();
        ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS151S0000000_19(5));
    }

    @Override // X.InterfaceC1288720jX1
    public final void stop(String str) {
        final long jUptimeMillis = SystemClock.uptimeMillis() - this.LIZ;
        final long jThreadCpuTimeNanos = (Debug.threadCpuTimeNanos() - this.LIZIZ) / 1000000;
        final int iActiveCount = Thread.activeCount();
        final int i = this.LIZJ;
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0Uu1
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONArray jSONArrayLIZIZ;
                C791190Uu2 c791190Uu2 = this.a;
                long j = jThreadCpuTimeNanos;
                long j2 = jUptimeMillis;
                int i2 = i;
                int i3 = iActiveCount;
                c791190Uu2.getClass();
                if (C0H9K.LIZ == null) {
                    jSONArrayLIZIZ = null;
                } else {
                    jSONArrayLIZIZ = C0H9K.LIZ.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stopStat");
                    sb.append(C1270150j34.LIZ().LIZ());
                    StringBuilderCache.release(sb);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cpuTime", j);
                    jSONObject.put("wallTime", j2);
                    jSONObject.put("cpuRate", String.format(Locale.CHINA, "%.2f", Double.valueOf((j * 1.0d) / j2)));
                    jSONObject.put("startThread", i2);
                    jSONObject.put("endThread", i3);
                    jSONObject.put("cpuUsage", jSONArrayLIZIZ);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("cpu", jSONObject);
                    c791190Uu2.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.at.CpuMonitor", "sta12", "org/json/JSONException", ProfileManager.VERSION);
                }
                C1270230j3C.LJFF.put("cpu", c791190Uu2.LIZLLL);
            }
        });
    }
}
