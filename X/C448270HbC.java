package X;

import com.bytedance.common.push.BaseJson;
import com.ss.alive.monitor.model.StartType;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C448270HbC extends BaseJson {
    public StartType a;
    public boolean b;
    public String c;
    public String d;
    public StackTraceElement[] e;
    public String f;
    public long g;
    public String h;

    public final JSONObject LJJ() throws JSONException {
        long j;
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "start_type", this.a.startType);
        if (this.b) {
            j = 1;
        } else {
            j = 0;
        }
        add(jSONObject, "is_fore_ground", j);
        add(jSONObject, "is_active", 0L);
        add(jSONObject, "target_pkg", this.c);
        add(jSONObject, "target_component", this.d);
        add(jSONObject, "client_time", this.g);
        add(jSONObject, "process", this.h);
        JSONArray jSONArray = new JSONArray();
        StackTraceElement[] stackTraceElementArr = this.e;
        if (stackTraceElementArr != null) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                JSONObject jSONObject2 = new JSONObject();
                add(jSONObject2, AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, stackTraceElement.getClassName());
                add(jSONObject2, "file_name", stackTraceElement.getFileName());
                add(jSONObject2, "method_name", stackTraceElement.getMethodName());
                add(jSONObject2, "line_number", stackTraceElement.getLineNumber());
                jSONArray.put(jSONObject2);
            }
        }
        add(jSONObject, "stack_trace", jSONArray.toString());
        return jSONObject;
    }
}
