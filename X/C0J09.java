package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J09, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J09 {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aid", this.LIZ);
        jSONObject.put("schema", this.LIZIZ);
        jSONObject.put("bdp_os", this.LIZJ);
        jSONObject.put("bdp_version", this.LIZLLL);
        jSONObject.put("is_online", this.LJ);
        return jSONObject;
    }

    public C0J09(long j, String schema, String bdpversion, boolean z) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bdpversion, "bdpversion");
        this.LIZ = j;
        this.LIZIZ = schema;
        this.LIZJ = "android";
        this.LIZLLL = bdpversion;
        this.LJ = z;
    }
}
