package X;

import org.json.JSONObject;

/* renamed from: X.1Gxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2353451Gxg {
    public final String LIZ;
    public final Object LIZIZ;
    public final /* synthetic */ AbstractC2353461Gxh LIZJ;

    public AbstractC2353451Gxg(C2353411Gxc c2353411Gxc, String str, Object obj) {
        this.LIZJ = c2353411Gxc;
        this.LIZ = str;
        this.LIZIZ = obj;
    }

    public abstract Object LIZIZ(String str, Object obj, JSONObject jSONObject);

    public final Object LIZ() {
        Object objLIZIZ;
        getClass();
        JSONObject jSONObject = C2353411Gxc.LIZIZ;
        if (jSONObject != null && (objLIZIZ = LIZIZ(this.LIZ, this.LIZIZ, jSONObject)) != null) {
            return objLIZIZ;
        }
        return this.LIZIZ;
    }
}
