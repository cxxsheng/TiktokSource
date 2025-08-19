package X;

import com.tt.miniapp.change.DdlTimeType;
import org.json.JSONObject;

/* renamed from: X.0HRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445380HRt extends AbstractC445230HRe {
    public C0HSB LIZIZ;

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "plugin";
    }

    @Override // X.AbstractC445230HRe
    public final boolean LJI(C445400HRv c445400HRv) {
        JSONObject jSONObject = new JSONObject(c445400HRv.LIZ);
        if (this.LIZIZ == null) {
            return false;
        }
        jSONObject.optString("packageName");
        jSONObject.optInt(DdlTimeType.versionCode);
        jSONObject.optString("url");
        jSONObject.optString("md5");
        jSONObject.optBoolean("wifiOnly", false);
        this.LIZIZ.getClass();
        ((C0HS0) this.LIZIZ).getConsumerResult();
        throw null;
    }
}
