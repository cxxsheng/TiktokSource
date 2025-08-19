package X;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0VjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C810080VjP {
    public long LIZ;
    public int LIZIZ;
    public final Map<String, C810070VjO> LIZJ = new HashMap();
    public final Map<String, Map<String, C810070VjO>> LIZLLL = new HashMap();
    public String LJ;
    public int LJFF;
    public boolean LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public JSONObject LJIILJJIL;
    public JSONObject LJIILL;
    public JSONObject LJIILLIIL;

    public C810080VjP() {
    }

    public C810080VjP(JSONObject jSONObject) {
        this.LJIILL = jSONObject;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        this.LJIILJJIL = jSONObjectOptJSONObject;
        this.LJIILLIIL = jSONObjectOptJSONObject;
    }

    public C810080VjP(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LJIILL = jSONObject;
        this.LJIILJJIL = jSONObject.optJSONObject("data");
        this.LJIILLIIL = jSONObject2;
    }
}
