package X;

import com.bytedance.scene.Scene;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338231GXy extends C1GYK {
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;

    public C2338231GXy() {
        super("nativeError");
        this.LIZIZ = "lynx_error";
    }

    @Override // X.C1GYV
    public final void LIZ(JSONObject jSONObject) throws JSONException {
        C1GVX.LJIIIIZZ(jSONObject, Scene.SCENE_SERVICE, this.LIZIZ);
        C1GVX.LJFF(jSONObject, "error_code", this.LIZJ);
        C1GVX.LJIIIIZZ(jSONObject, "error_msg", this.LIZLLL);
    }
}
