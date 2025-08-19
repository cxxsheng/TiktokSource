package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476260IfF {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ttcode", this.LIZ);
        String str = this.LIZIZ;
        if (str != null) {
            jSONObject.put("aweme_id", str);
        }
        String str2 = this.LIZJ;
        if (str2 != null) {
            jSONObject.put("uid", str2);
        }
        String str3 = this.LIZLLL;
        if (str3 != null) {
            jSONObject.put("sec_uid", str3);
        }
        return jSONObject;
    }

    public C476260IfF(String ttcode) {
        Intrinsics.checkNotNullParameter(ttcode, "ttcode");
        this.LIZ = ttcode;
    }
}
