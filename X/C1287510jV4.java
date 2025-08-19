package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0jV4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287510jV4 extends AbstractC1287560jV9 {
    public int LJ;
    public String LJFF;

    public final JSONObject LIZIZ() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("flags", this.LJ);
            jSONObject.put("tag", this.LJFF);
            jSONObject.put("start_time", this.LIZ);
            jSONObject.put("end_time", this.LIZIZ);
            jSONObject.put("thread_name", this.LIZJ);
            jSONObject.put("thread_stack", LIZ());
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.sta28.inf7.WakeLockInfo", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WakeLockInfo{flags=");
        sb.append(this.LJ);
        sb.append(", tag=");
        sb.append(this.LJFF);
        sb.append(", startTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(", threadName=");
        sb.append(this.LIZJ);
        sb.append(", threadStack=");
        sb.append(LIZ());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
