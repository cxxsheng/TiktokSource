package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.webbridge.sync.map.MapParamParseException;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1803380wv7 {
    public String LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public boolean LJFF;
    public double LJI;
    public boolean LJII;
    public double LJIIIIZZ;
    public boolean LJIIIZ;
    public double LJIIJ;
    public boolean LJIIJJI;
    public double LJIIL;
    public boolean LJIILIIL;
    public double LJIILJJIL = 16.0d;
    public boolean LJIILL;
    public JSONArray LJIILLIIL;
    public boolean LJIIZILJ;
    public JSONArray LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public JSONArray LJIL;
    public boolean LJJ;
    public JSONArray LJJI;
    public boolean LJJIFFI;

    public static C1803380wv7 LIZ(ParamsProvider paramsProvider) throws MapParamParseException, NumberFormatException {
        Double dValueOf;
        double dDoubleValue;
        C1803380wv7 c1803380wv7 = new C1803380wv7();
        JSONObject jSONObjectOptJSONObject = paramsProvider.asJsonObj().optJSONObject("model");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        c1803380wv7.LIZ = jSONObjectOptJSONObject.optString("data");
        c1803380wv7.LIZIZ = jSONObjectOptJSONObject.has("data");
        c1803380wv7.LIZJ = jSONObjectOptJSONObject.optInt("top", 0);
        c1803380wv7.LIZLLL = jSONObjectOptJSONObject.has("top");
        c1803380wv7.LJ = jSONObjectOptJSONObject.optInt("left", 0);
        c1803380wv7.LJFF = jSONObjectOptJSONObject.has("left");
        c1803380wv7.LJI = jSONObjectOptJSONObject.optDouble("width", 0.0d);
        c1803380wv7.LJII = jSONObjectOptJSONObject.has("width");
        c1803380wv7.LJIIIIZZ = jSONObjectOptJSONObject.optDouble("height", 0.0d);
        c1803380wv7.LJIIIZ = jSONObjectOptJSONObject.has("height");
        String strOptString = jSONObjectOptJSONObject.optString("latitude", null);
        String strOptString2 = jSONObjectOptJSONObject.optString("longitude", null);
        if (strOptString != null && strOptString2 != null) {
            try {
                double d = Double.parseDouble(strOptString);
                c1803380wv7.LJIIL = d;
                if (!C0JRK.LIZ(d, 0.0d)) {
                    throw new MapParamParseException("invalid latitude");
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.map.map5", "pa", "java/lang/NumberFormatException", ProfileManager.VERSION);
                c1803380wv7.LJIIL = 0.0d;
            }
            try {
                double d2 = Double.parseDouble(strOptString2);
                if (C0JRK.LIZ(0.0d, d2)) {
                    c1803380wv7.LJIIJ = d2;
                } else {
                    throw new MapParamParseException("invalid longitude");
                }
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.com3.na.map.map5", "pa", "java/lang/NumberFormatException", ProfileManager.VERSION);
                c1803380wv7.LJIIJ = 0.0d;
            }
        } else {
            c1803380wv7.LJIIL = 39.907957d;
            c1803380wv7.LJIIJ = 116.397493d;
        }
        c1803380wv7.LJIILIIL = jSONObjectOptJSONObject.has("latitude");
        c1803380wv7.LJIIJJI = jSONObjectOptJSONObject.has("longitude");
        Object objOpt = jSONObjectOptJSONObject.opt("scale");
        if (objOpt == null) {
            dDoubleValue = 16.0d;
        } else {
            if (objOpt instanceof Integer) {
                dValueOf = Double.valueOf(((Integer) objOpt).intValue());
            } else if (objOpt instanceof Double) {
                dValueOf = (Double) objOpt;
            } else {
                throw new MapParamParseException("invalid scale");
            }
            if (dValueOf.doubleValue() < 3.0d) {
                dValueOf = Double.valueOf(3.0d);
            } else if (dValueOf.doubleValue() > 19.0d) {
                dValueOf = Double.valueOf(19.0d);
            }
            dDoubleValue = dValueOf.doubleValue();
        }
        c1803380wv7.LJIILJJIL = dDoubleValue;
        c1803380wv7.LJIILL = jSONObjectOptJSONObject.has("scale");
        c1803380wv7.LJIILLIIL = jSONObjectOptJSONObject.optJSONArray("markers");
        c1803380wv7.LJIIZILJ = jSONObjectOptJSONObject.has("markers");
        c1803380wv7.LJIJ = jSONObjectOptJSONObject.optJSONArray("circles");
        c1803380wv7.LJIJI = jSONObjectOptJSONObject.has("circles");
        c1803380wv7.LJIJJ = jSONObjectOptJSONObject.optBoolean("showLocation", false);
        c1803380wv7.LJIJJLI = jSONObjectOptJSONObject.has("showLocation");
        c1803380wv7.LJIL = jSONObjectOptJSONObject.optJSONArray("polyline");
        c1803380wv7.LJJ = jSONObjectOptJSONObject.has("polyline");
        c1803380wv7.LJJI = jSONObjectOptJSONObject.optJSONArray("includePoints");
        c1803380wv7.LJJIFFI = jSONObjectOptJSONObject.has("includePoints");
        return c1803380wv7;
    }
}
