package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0jV3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287500jV3 extends AbstractC1287560jV9 {
    public int LJ;
    public long LJFF;
    public String LJI;

    public final JSONObject LIZIZ() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("start_time", this.LIZ);
            jSONObject.put("end_time", this.LIZIZ);
            jSONObject.put("thread_name", this.LIZJ);
            jSONObject.put("thread_stack", LIZ());
            jSONObject.put("interval", this.LJFF);
            jSONObject.put("type", this.LJ);
            jSONObject.put("intent_info", this.LJI);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.sta28.inf7.AlarmInfo", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlarmInfo{type=");
        sb.append(this.LJ);
        sb.append(", interval=");
        sb.append(this.LJFF);
        sb.append(", intentInfo=");
        sb.append(this.LJI);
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
