package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.187b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212740187b extends C187Z {
    public final boolean LIZIZ;

    public C212740187b(boolean z, boolean z2) throws JSONException {
        String str;
        super("toolbar");
        this.LIZIZ = z;
        JSONObject jSONObject = this.LIZ;
        if (z) {
            str = "show";
        } else {
            str = "hide";
        }
        jSONObject.put("callback_type", str);
        jSONObject.put("on_enter", z2 ? 1 : 0);
    }
}
