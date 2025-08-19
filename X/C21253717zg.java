package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.17zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21253717zg {
    public long LIZ;
    public final InterfaceC280540AsL LIZIZ;

    public C21253717zg(InterfaceC280540AsL interfaceC280540AsL) {
        this.LIZIZ = interfaceC280540AsL;
        C280550AsM.LIZ = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.17zi] */
    public static C21253817zh LIZ(JSONObject jSONObject) {
        C21253817zh c21253817zh = new C21253817zh();
        c21253817zh.LJIIIIZZ(jSONObject.optLong("timestamp"));
        c21253817zh.LJIIJ(jSONObject.optInt(MicroConstants.Key.VERSION));
        c21253817zh.LJI(jSONObject.optInt("style"));
        c21253817zh.LJIIIZ(jSONObject.optString("vendor"));
        c21253817zh.LIZLLL(jSONObject.optString("channel_id"));
        c21253817zh.LJII(jSONObject.optInt("sub_scene"));
        String strOptString = jSONObject.optString("grids");
        c21253817zh.LJ(jSONObject.optLong("count", 0L));
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = (JSONObject) jSONArray.opt(i);
                C21253617zf c21253617zf = new C21253617zf();
                c21253617zf.LJII(jSONObject2.optInt("type"));
                c21253617zf.LJIIJ(jSONObject2.optDouble("x"));
                c21253617zf.LJIIJJI(jSONObject2.optDouble("y"));
                c21253617zf.LJIIIZ(jSONObject2.optDouble("w"));
                c21253617zf.LJFF(jSONObject2.optDouble("h"));
                c21253617zf.LJ(jSONObject2.optString("account"));
                if (jSONObject2.has("p")) {
                    c21253617zf.LJIILIIL = jSONObject2.optInt("p");
                }
                if (jSONObject2.has("uid")) {
                    c21253617zf.LJIIIIZZ(jSONObject2.optInt("uid"));
                }
                if (jSONObject2.has("uid_str")) {
                    c21253617zf.LJIIJ = jSONObject2.optString("uid_str");
                }
                if (jSONObject2.has("talk")) {
                    c21253617zf.LJIIJJI = jSONObject2.optInt("talk");
                }
                if (jSONObject2.has("mute_audio")) {
                    c21253617zf.LJIIL = jSONObject2.optInt("mute_audio");
                }
                c21253617zf.LJI(jSONObject2.optInt("stat"));
                arrayList.add(c21253617zf);
            }
            c21253817zh.LJFF(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv12.sei.liv51", "csei", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("canvas");
        if (jSONObjectOptJSONObject != null) {
            ?? r1 = new Object() { // from class: X.17zi

                @SerializedName("background")
                public String LIZ;

                @SerializedName("height")
                public int LIZIZ;

                @SerializedName("width")
                public int LIZJ;

                public final void LIZ(String str) {
                    this.LIZ = str;
                }

                public final void LIZIZ(int i2) {
                    this.LIZIZ = i2;
                }

                public final void LIZJ(int i2) {
                    this.LIZJ = i2;
                }
            };
            r1.LIZJ(jSONObjectOptJSONObject.optInt("width"));
            r1.LIZIZ(jSONObjectOptJSONObject.optInt("height"));
            r1.LIZ(jSONObjectOptJSONObject.optString("background"));
            c21253817zh.LIZJ(r1);
        }
        return c21253817zh;
    }
}
