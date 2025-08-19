package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477580IhN {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data_set", this.LIZ);
        jSONObject.put("ttcode", this.LIZIZ);
        jSONObject.put("strongly_check_bc", this.LIZJ);
        jSONObject.put("capacity_name", this.LIZLLL);
        return jSONObject;
    }

    public C477580IhN(String dataset, String ttcode, String stronglycheckbc) {
        Intrinsics.checkNotNullParameter(dataset, "dataset");
        Intrinsics.checkNotNullParameter(ttcode, "ttcode");
        Intrinsics.checkNotNullParameter(stronglycheckbc, "stronglycheckbc");
        this.LIZ = dataset;
        this.LIZIZ = ttcode;
        this.LIZJ = stronglycheckbc;
        this.LIZLLL = "invokeIMContainer";
    }
}
