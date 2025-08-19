package X;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.util.JsonUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXI, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXI extends BaseNativeInfo {
    public float LIZ;
    public int LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;
    public long LJII;
    public long LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public float LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public C1546900qFR LJIJ;
    public Map<String, Integer> LJIJI;
    public Map<String, Integer> LJIJJ;
    public boolean LJIJJLI;
    public String LJIL;

    public C1GXI() {
        super("blank");
        this.LJIIJJI = -1;
        this.LJIIL = -1.0f;
        this.LJIILL = "";
        this.LJIL = "";
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JsonUtils.safePut(jsonObject, "effective_percentage", Float.valueOf(this.LIZ));
        JsonUtils.safePut(jsonObject, "view_height", this.LIZIZ);
        JsonUtils.safePut(jsonObject, "view_width", this.LIZJ);
        JsonUtils.safePut(jsonObject, "view_alpha", this.LJIILIIL);
        JsonUtils.safePut(jsonObject, "element_count", this.LJIILJJIL);
        JsonUtils.safePut(jsonObject, "collect_time", this.LJ);
        JsonUtils.safePut(jsonObject, "calculate_time", this.LJFF);
        JsonUtils.safePut(jsonObject, "cost_time", this.LIZLLL);
        JsonUtils.safePut(jsonObject, "detect_type", this.LJI);
        JsonUtils.safePut(jsonObject, "enter_page_time", this.LJII);
        JsonUtils.safePut(jsonObject, "detect_start_time", this.LJIIIIZZ);
        float f = this.LJIIL;
        if (f > 0.0f) {
            JsonUtils.safePut(jsonObject, "max_blank_rect_radio", Float.valueOf(f));
        }
        JSONObject jSONObject = new JSONObject();
        int i = this.LJIIIZ;
        if (i != 0) {
            JsonUtils.safePut(jSONObject, "http_rtt_ms", i);
        }
        int i2 = this.LJIIJ;
        if (i2 != 0) {
            JsonUtils.safePut(jSONObject, "transport_rtt_ms", i2);
        }
        int i3 = this.LJIIJJI;
        if (i3 >= 0) {
            JsonUtils.safePut(jSONObject, "load_state", i3);
        }
        JsonUtils.safePut(jsonObject, "assist_info", jSONObject);
        JsonUtils.safePut(jsonObject, "bitmap", this.LJIILL);
        JsonUtils.safePut(jsonObject, "bitmap_width", this.LJIILLIIL);
        JsonUtils.safePut(jsonObject, "bitmap_height", this.LJIIZILJ);
        C1546900qFR c1546900qFR = this.LJIJ;
        if (c1546900qFR != null) {
            c1546900qFR.fillInJsonObject(jsonObject);
        }
        Map<String, Integer> map = this.LJIJI;
        if (map != null) {
            JsonUtils.safePut(jsonObject, "elements", new JSONObject(map));
        }
        Map<String, Integer> map2 = this.LJIJJ;
        if (map2 != null) {
            JsonUtils.safePut(jsonObject, "valid_elements", new JSONObject(map2));
        }
        JsonUtils.safePut(jsonObject, "has_valid_element", Boolean.valueOf(this.LJIJJLI));
    }
}
