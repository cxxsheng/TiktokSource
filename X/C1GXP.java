package X;

import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXP extends NativeCommon {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public Integer LJIIJ;
    public String LJIIJJI;
    public String LJIIL;

    @Override // com.bytedance.android.monitorV2.entity.NativeCommon, com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jSONObject) throws JSONException {
        super.fillInJsonObject(jSONObject);
        String str = this.LIZIZ;
        if (str != null) {
            JsonUtils.safePut(jSONObject, "engine_type", str);
        }
        String str2 = this.LIZ;
        if (str2 != null) {
            JsonUtils.safePut(jSONObject, "event_type", str2);
        }
        String str3 = this.LIZJ;
        if (str3 != null) {
            JsonUtils.safePut(jSONObject, "format_url", str3);
        }
        String str4 = this.LIZLLL;
        if (str4 != null) {
            JsonUtils.safePut(jSONObject, "full_url", str4);
        }
        String str5 = this.LJFF;
        if (str5 != null) {
            JsonUtils.safePut(jSONObject, "parent_url", str5);
        }
        String str6 = this.LJ;
        if (str6 != null) {
            JsonUtils.safePut(jSONObject, "root_url", str6);
        }
        String str7 = this.LJI;
        if (str7 != null) {
            JsonUtils.safePut(jSONObject, "biz", str7);
        }
        String str8 = this.LJII;
        if (str8 != null) {
            JsonUtils.safePut(jSONObject, "res_format_src", str8);
        }
        String str9 = this.LJIIIIZZ;
        if (str9 != null) {
            JsonUtils.safePut(jSONObject, "res_full_src", str9);
        }
        String str10 = this.LJIIIZ;
        if (str10 != null) {
            JsonUtils.safePut(jSONObject, "res_from", str10);
        }
        Integer num = this.LJIIJ;
        if (num != null) {
            JsonUtils.safePut(jSONObject, "res_size", num);
        }
        String str11 = this.LJIIJJI;
        if (str11 != null) {
            JsonUtils.safePut(jSONObject, "res_type", str11);
        }
        String str12 = this.LJIIL;
        if (str12 != null) {
            JsonUtils.safePut(jSONObject, "request_method", str12);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("debug_context");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            JsonUtils.safePut(jSONObject, "debug_context", jSONObjectOptJSONObject);
        }
        JsonUtils.safePut(jSONObjectOptJSONObject, "is_ttweb_enable", String.valueOf(((WebViewMonitorHelper) WebViewMonitorHelper.getInstance()).LJIILIIL()));
    }
}
