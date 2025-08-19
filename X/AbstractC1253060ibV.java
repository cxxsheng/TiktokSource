package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ibV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1253060ibV implements InterfaceC784310Uiw {
    public final String LIZ;
    public long LIZLLL;
    public long LJI;
    public String LIZIZ = "";
    public long LIZJ = SystemClock.uptimeMillis();
    public String LJ = "";
    public final boolean LJFF = C1253220ibl.LJIIZILJ();
    public final Map<String, Object> LJII = new ConcurrentHashMap();

    @Override // X.InterfaceC784310Uiw
    public final long LIZIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC784310Uiw
    public final String LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC784310Uiw
    public final String getDescribe() {
        return this.LJ;
    }

    @Override // X.InterfaceC784310Uiw
    public final String getStageName() {
        return this.LIZ;
    }

    @Override // X.InterfaceC784310Uiw
    public final long getTimestamp() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicStage(stageName='");
        sb.append(this.LIZ);
        sb.append("', describe='");
        sb.append(this.LJ);
        sb.append("', timestamp=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC784310Uiw
    public final JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.LIZ);
        jSONObject.put("occurred_page", this.LIZIZ);
        jSONObject.put("describe", this.LJ);
        jSONObject.put("stage_start_time", this.LIZJ);
        jSONObject.put("total_cost_time", this.LJI);
        jSONObject.put("cost_time", this.LIZLLL);
        jSONObject.put("app_is_foreground", this.LJFF);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : ((ConcurrentHashMap) this.LJII).entrySet()) {
            jSONObject2.put((String) entry.getKey(), entry.getValue());
        }
        jSONObject.put("extra_data", jSONObject2);
        return jSONObject;
    }

    @Override // X.InterfaceC784310Uiw
    public final void LIZ(long j) {
        this.LIZLLL = j;
    }

    public AbstractC1253060ibV(String str) {
        this.LIZ = str;
    }
}
