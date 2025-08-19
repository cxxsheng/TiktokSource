package X;

import org.json.JSONObject;

/* renamed from: X.0WA0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WA0 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;

    public C0WA0(JSONObject jSONObject) {
        this.LJFF = jSONObject;
        this.LIZ = jSONObject.optString("report_key", null);
        this.LIZIZ = jSONObject.optInt("detect_image_width", 100);
        this.LIZJ = jSONObject.optInt("detect_image_height", 100);
        this.LIZLLL = jSONObject.optInt("package_size_limit", 20480);
        this.LJ = jSONObject.optString("report_url", "https://i.snssdk.com/v3/inspect/aegis/client/page/");
    }
}
