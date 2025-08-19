package X;

import com.lynx.tasm.LynxEnv;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338211GXw extends C2338031GXe {
    public int LJIIIZ;
    public String LJIIJ = "";

    public C2338211GXw() {
        this.LIZJ = "lynx";
    }

    @Override // X.C2338031GXe, X.C1GYV
    public final void LIZ(JSONObject jSONObject) throws JSONException {
        super.LIZ(jSONObject);
        C1GVX.LJFF(jSONObject, "template_state", this.LJIIIZ);
        LynxEnv lynxEnvInst = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst, "LynxEnv.inst()");
        C1GVX.LJIIIIZZ(jSONObject, "lynx_version", lynxEnvInst.getLynxVersion());
        C1GVX.LJIIIIZZ(jSONObject, "page_version", this.LJIIJ);
    }
}
