package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21403418ij {
    public static final Map<String, C21403318ii> LIZ = new LinkedHashMap();

    public static Map LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) LIZ).get(id);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c21403318ii != null) {
            linkedHashMap.put("ad_rit", Integer.valueOf(c21403318ii.LIZ));
            linkedHashMap.put("pricing_type", Integer.valueOf(c21403318ii.LIZIZ));
            linkedHashMap.put("business_type", c21403318ii.LIZJ);
            if (c21403318ii.LIZLLL.length() > 0) {
                linkedHashMap.put(Scene.SCENE_SERVICE, c21403318ii.LIZLLL);
            }
            linkedHashMap.put("video_type", Integer.valueOf(c21403318ii.LJ));
            linkedHashMap.put("strategy_type", Integer.valueOf(c21403318ii.LJFF));
            linkedHashMap.put("min_show_button_seconds", Integer.valueOf(c21403318ii.LJIJJ));
            linkedHashMap.put("pull_type", Integer.valueOf(c21403318ii.LJIIJJI));
            linkedHashMap.put("original_system_origin", Integer.valueOf(c21403318ii.LJIILIIL));
            linkedHashMap.put("ad_source_type", Integer.valueOf(c21403318ii.LJIILJJIL));
            String str = c21403318ii.LJI;
            if (str != null) {
                linkedHashMap.put("column_type", str);
            }
            String str2 = c21403318ii.LJII;
            if (str2 != null) {
                linkedHashMap.put("anchor_id", str2);
            }
            String str3 = c21403318ii.LJIIIIZZ;
            if (str3 != null) {
                linkedHashMap.put("room_id", str3);
            }
            String str4 = c21403318ii.LJIIIZ;
            if (str4 != null) {
                linkedHashMap.put("poi_id", str4);
            }
            String str5 = c21403318ii.LJIIJ;
            if (str5 != null) {
                linkedHashMap.put("groupon_id", str5);
            }
            Integer num = c21403318ii.LJIIL;
            if (num != null) {
                linkedHashMap.put("wc_skip_type", Integer.valueOf(num.intValue()));
            }
            Boolean bool = c21403318ii.LJIILL;
            if (bool != null) {
                linkedHashMap.put("is_weak_style", Boolean.valueOf(bool.booleanValue()));
            }
            String str6 = c21403318ii.LJIILLIIL;
            if (str6 != null) {
                linkedHashMap.put("comment_style", str6);
            }
        }
        return linkedHashMap;
    }

    public static void LIZIZ(String id, Map adExtraMap) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(adExtraMap, "adExtraMap");
        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) LIZ).get(id);
        if (c21403318ii == null) {
            return;
        }
        try {
            adExtraMap.put("ad_rit", Integer.valueOf(c21403318ii.LIZ));
            adExtraMap.put("pricing_type", Integer.valueOf(c21403318ii.LIZIZ));
            adExtraMap.put("business_type", c21403318ii.LIZJ);
            if (c21403318ii.LIZLLL.length() > 0) {
                adExtraMap.put(Scene.SCENE_SERVICE, c21403318ii.LIZLLL);
            }
            adExtraMap.put("video_type", Integer.valueOf(c21403318ii.LJ));
            adExtraMap.put("strategy_type", Integer.valueOf(c21403318ii.LJFF));
            adExtraMap.put("min_show_button_seconds", Integer.valueOf(c21403318ii.LJIJJ));
            adExtraMap.put("pull_type", Integer.valueOf(c21403318ii.LJIIJJI));
            adExtraMap.put("original_system_origin", Integer.valueOf(c21403318ii.LJIILIIL));
            adExtraMap.put("ad_source_type", Integer.valueOf(c21403318ii.LJIILJJIL));
            String str = c21403318ii.LJI;
            if (str != null) {
                adExtraMap.put("column_type", str);
            }
            String str2 = c21403318ii.LJII;
            if (str2 != null) {
                adExtraMap.put("anchor_id", str2);
            }
            String str3 = c21403318ii.LJIIIIZZ;
            if (str3 != null) {
                adExtraMap.put("room_id", str3);
            }
            Boolean bool = c21403318ii.LJIILL;
            if (bool != null) {
                adExtraMap.put("is_weak_style", Boolean.valueOf(bool.booleanValue()));
            }
            String str4 = c21403318ii.LJIILLIIL;
            if (str4 != null) {
                adExtraMap.put("comment_style", str4);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.log.adp", "uexd", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZJ(String id, JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(json, "json");
        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) LIZ).get(id);
        if (c21403318ii == null) {
            return;
        }
        try {
            json.put("ad_rit", c21403318ii.LIZ);
            json.put("pricing_type", c21403318ii.LIZIZ);
            json.put("business_type", c21403318ii.LIZJ);
            if (c21403318ii.LIZLLL.length() > 0) {
                json.put(Scene.SCENE_SERVICE, c21403318ii.LIZLLL);
            }
            json.put("video_type", c21403318ii.LJ);
            json.put("strategy_type", c21403318ii.LJFF);
            json.put("min_show_button_seconds", c21403318ii.LJIJJ);
            json.put("pull_type", c21403318ii.LJIIJJI);
            json.put("original_system_origin", c21403318ii.LJIILIIL);
            json.put("ad_source_type", c21403318ii.LJIILJJIL);
            String str = c21403318ii.LJI;
            if (str != null) {
                json.put("column_type", str);
            }
            String str2 = c21403318ii.LJII;
            if (str2 != null) {
                json.put("anchor_id", str2);
            }
            String str3 = c21403318ii.LJIIIIZZ;
            if (str3 != null) {
                json.put("room_id", str3);
            }
            Boolean bool = c21403318ii.LJIILL;
            if (bool != null) {
                json.put("is_weak_style", bool.booleanValue());
            }
            String str4 = c21403318ii.LJIILLIIL;
            if (str4 != null) {
                json.put("comment_style", str4);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.log.adp", "uexd", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZLLL(String id, JSONObject json) throws JSONException {
        JSONObject jSONObject;
        String str;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(json, "json");
        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) LIZ).get(id);
        if (c21403318ii == null) {
            return;
        }
        try {
            String strOptString = json.optString("ad_extra_data");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strOptString);
            }
            jSONObject.put("ad_rit", c21403318ii.LIZ);
            jSONObject.put("pricing_type", c21403318ii.LIZIZ);
            jSONObject.put("business_type", c21403318ii.LIZJ);
            jSONObject.put("video_type", c21403318ii.LJ);
            jSONObject.put("strategy_type", c21403318ii.LJFF);
            jSONObject.put("min_show_button_seconds", c21403318ii.LJIJJ);
            jSONObject.put("pull_type", c21403318ii.LJIIJJI);
            jSONObject.put("original_system_origin", c21403318ii.LJIILIIL);
            jSONObject.put("ad_source_type", c21403318ii.LJIILJJIL);
            if (c21403318ii.LIZLLL.length() > 0) {
                jSONObject.put(Scene.SCENE_SERVICE, c21403318ii.LIZLLL);
            }
            String str2 = c21403318ii.LJI;
            if (str2 != null) {
                jSONObject.put("column_type", str2);
            }
            String str3 = c21403318ii.LJII;
            if (str3 != null) {
                jSONObject.put("anchor_id", str3);
            }
            String str4 = c21403318ii.LJIIIIZZ;
            if (str4 != null) {
                jSONObject.put("room_id", str4);
            }
            Boolean bool = c21403318ii.LJIILL;
            if (bool != null) {
                jSONObject.put("is_weak_style", bool.booleanValue());
            }
            String str5 = c21403318ii.LJIILLIIL;
            if (str5 != null) {
                jSONObject.put("comment_style", str5);
            }
            String str6 = c21403318ii.LJJI;
            if (str6 != null) {
                jSONObject.put("author_ies_user_id", str6);
            }
            String str7 = c21403318ii.LJIL;
            if (str7 != null) {
                jSONObject.put("mix_id", str7);
            }
            String str8 = c21403318ii.LJJ;
            if (str8 != null) {
                jSONObject.put("series_id", str8);
            }
            if (c21403318ii.LJIJJLI) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_soft_ad", str);
            json.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.log.adp", "up", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
