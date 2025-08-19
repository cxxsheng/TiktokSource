package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14a6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20330714a6 implements C11IC<Void> {
    public final C11IC<Void> LIZ;
    public final C20329314Zs LIZIZ;
    public final String LIZJ;

    public final void LIZJ() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(" ");
        sb.append(this.LIZJ);
        sb.append(" success");
        C20332614aP.LIZ(StringBuilderCache.release(sb));
        C11IC<Void> c11ic = this.LIZ;
        if (c11ic != null) {
            ((C20330714a6) c11ic).LIZJ();
        }
        LIZ(0, null, true);
    }

    public final void LIZIZ(InterfaceC20330914a8 interfaceC20330914a8) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(" ");
        sb.append(this.LIZJ);
        sb.append(" failed. reason :code-> ");
        sb.append(interfaceC20330914a8.getErrorCode());
        sb.append(", msg = ");
        sb.append(interfaceC20330914a8.getErrorMsg());
        C20332614aP.LIZ(StringBuilderCache.release(sb));
        C11IC<Void> c11ic = this.LIZ;
        if (c11ic != null) {
            ((C20330714a6) c11ic).LIZIZ(interfaceC20330914a8);
        }
        LIZ(interfaceC20330914a8.getErrorCode(), interfaceC20330914a8.getErrorMsg(), false);
    }

    public C20330714a6(C20329314Zs c20329314Zs, String str, C11IC<Void> c11ic) {
        this.LIZ = c11ic;
        this.LIZIZ = c20329314Zs;
        this.LIZJ = str;
    }

    public final void LIZ(int i, String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C1756960viF.LIZLLL("success", jSONObject, z);
        C1756960viF.LIZJ("method", this.LIZJ, jSONObject);
        C1756960viF.LIZIZ(this.LIZIZ.LIZ(), "business", jSONObject);
        if (!z) {
            C1756960viF.LIZ(i, "error_code", jSONObject);
            C1756960viF.LIZJ("error_msg", str, jSONObject);
        }
        C20331914aI.LIZ("sync_sdk_custom_topic", jSONObject, null, null);
    }
}
