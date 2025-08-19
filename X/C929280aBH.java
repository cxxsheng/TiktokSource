package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aBH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929280aBH {

    @SerializedName("trace")
    public String LIZ;

    @SerializedName("start_time")
    public final long LIZIZ;

    @SerializedName("trace_time")
    public String LIZJ;

    @SerializedName("msg")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C929280aBH() {
        this("", 0L, "", "{}");
    }

    public final JSONObject LJII() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trace", this.LIZ);
        jSONObject.put("start_time", this.LIZIZ);
        jSONObject.put("trace_time", this.LIZJ);
        jSONObject.put("msg", this.LIZLLL);
        return jSONObject;
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public C929280aBH(String trace, long j, String traceTime, String msg) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(traceTime, "traceTime");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = trace;
        this.LIZIZ = j;
        this.LIZJ = traceTime;
        this.LIZLLL = msg;
    }
}
