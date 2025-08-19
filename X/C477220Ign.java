package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ign, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477220Ign {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ttcode", this.LIZ);
        jSONObject.put("capacity_name", this.LIZIZ);
        jSONObject.put("aweme_id", this.LIZJ);
        jSONObject.put("strongly_check_bc", this.LIZLLL);
        return jSONObject;
    }

    public C477220Ign(String ttcode, String capacityname, String awemeid, String stronglycheckbc) {
        Intrinsics.checkNotNullParameter(ttcode, "ttcode");
        Intrinsics.checkNotNullParameter(capacityname, "capacityname");
        Intrinsics.checkNotNullParameter(awemeid, "awemeid");
        Intrinsics.checkNotNullParameter(stronglycheckbc, "stronglycheckbc");
        this.LIZ = ttcode;
        this.LIZIZ = capacityname;
        this.LIZJ = awemeid;
        this.LIZLLL = stronglycheckbc;
    }
}
