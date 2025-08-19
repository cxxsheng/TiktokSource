package X;

import android.webkit.WebView;
import java.lang.ref.SoftReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338051GXg extends C2338031GXe {
    public SoftReference<WebView> LJIIIZ;
    public String LJIIJ;
    public long LJIIJJI;
    public final JSONObject LJIIL = new JSONObject();
    public final JSONObject LJIILIIL = new JSONObject();

    @Override // X.C2338031GXe, X.C1GYV
    public final void LIZ(JSONObject jSONObject) throws JSONException {
        super.LIZ(jSONObject);
        C1GVX.LJIIIIZZ(jSONObject, "js_dependency_version", "2.2.1");
        C1GVX.LJIIIIZZ(jSONObject, "native_page", this.LJIIJ);
        C1GVX.LJIIIIZZ(jSONObject, "webview_type", this.LIZLLL);
        C1GVX.LIZ(jSONObject, this.LJIIL);
        C1GVX.LIZ(jSONObject, this.LJIILIIL);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("debug_context");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            C1GVX.LJII(jSONObject, "debug_context", jSONObjectOptJSONObject);
        }
        C1GXE.LJII.getClass();
        C1GVX.LJII(jSONObjectOptJSONObject, "is_ttweb_enable", Boolean.FALSE);
    }
}
