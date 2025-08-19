package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0RQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699860RQn {
    public static boolean LJIIJJI(Effect effect) {
        if (effect == null) {
            return false;
        }
        return LJIIL(effect.getSdkExtra());
    }

    public static boolean LJIIIZ(Effect effect) {
        if (effect != null && effect.getTags() != null) {
            return effect.getTags().contains("audio_effect");
        }
        return false;
    }

    public static boolean LJIIJ(FaceStickerBean faceStickerBean) {
        if (faceStickerBean != null && !TextUtils.isEmpty(faceStickerBean.getSdkExtra())) {
            return LJIIL(faceStickerBean.getSdkExtra());
        }
        return false;
    }

    public static boolean LJIJ(Effect effect) {
        String strLIZLLL;
        if (effect == null || (strLIZLLL = LIZLLL(effect.getSdkExtra(), "multi_segments")) == null || strLIZLLL.isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean LJIJI(FaceStickerBean faceStickerBean) {
        if (faceStickerBean != null) {
            if (LJIILJJIL(faceStickerBean.getExtra(), "is_music_beat") || C0R6P.LIZ(faceStickerBean.getSdkExtra())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIJJ(Effect effect) {
        if (effect != null) {
            if (LJIILJJIL(effect.getExtra(), "is_music_beat") || C0R6P.LIZ(effect.getSdkExtra())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIJJLI(Effect effect) {
        if (effect != null && LJIILJJIL(effect.getSdkExtra(), "isTC21RedEnvelope")) {
            return true;
        }
        return false;
    }

    public static boolean LJIL(Effect effect) {
        if (effect == null) {
            return false;
        }
        if (LJIJJ(effect)) {
            return true;
        }
        return LJIILJJIL(effect.getExtra(), "music_is_force_bind");
    }

    public static boolean LJJ(Effect effect) {
        if (effect != null && !TextUtils.isEmpty(LJII(effect.getExtra(), "template_id"))) {
            return true;
        }
        return false;
    }

    public static JSONArray LJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optJSONArray("lora_ai_multi_person_template");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.st.cor", "gjarex", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJIIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return "effectControlGame".equals(new JSONObject(str).optString("type"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "isefcon10ga", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LJIILLIIL(Effect effect) {
        if (effect == null || effect.getTags() == null) {
            return false;
        }
        if (!effect.getTags().contains("instrument") && !effect.getTypes().contains("Instrument")) {
            return false;
        }
        return true;
    }

    public static boolean LJIILIIL(Effect effect, String str) {
        if (effect != null && LJIILJJIL(effect.getSdkExtra(), str)) {
            return true;
        }
        return false;
    }

    public static String LJII(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optString(str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gstrex", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static float LIZ(float f, String str) {
        double dOptDouble = f;
        if (!TextUtils.isEmpty(str)) {
            try {
                dOptDouble = new JSONObject(str).optDouble("default_cover_assign_frame_stamp", dOptDouble);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gdou1ex", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return (float) dOptDouble;
    }

    public static String LIZLLL(String str, String str2) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gexfie", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString(str2);
    }

    public static String LJIIIIZZ(Effect effect, String str) {
        if (effect == null || TextUtils.isEmpty(effect.getSdkExtra())) {
            return null;
        }
        try {
            return new JSONObject(effect.getSdkExtra()).optString(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gstrsdkex", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJIILJJIL(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "{}")) {
            try {
                return new JSONObject(str).optBoolean(str2, false);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "isexhafie", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean LJIILL(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "{}")) {
            return false;
        }
        try {
            return new JSONObject(str).has(str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "isExtraHasKey", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJIIZILJ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "{}")) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return false;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (TextUtils.equals(JSONArrayProtectorUtils.getJSONObject(jSONArray, i).get("id").toString(), str2)) {
                        return true;
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "islab2haidva", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean LIZJ(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str).optBoolean(str2, z);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gbooex", "org/json/JSONException", ProfileManager.VERSION);
                return z;
            }
        }
        return z;
    }

    public static int LJ(int i, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str).optInt(str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gint3ex", "org/json/JSONException", ProfileManager.VERSION);
                return i;
            }
        }
        return i;
    }

    public static int LJFF(int i, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str).optInt(str2, i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gint3exwrea1defva", "org/json/JSONException", ProfileManager.VERSION);
                return i;
            }
        }
        return i;
    }

    public static boolean LIZIZ(Effect effect, String str, boolean z) {
        if (effect == null) {
            return z;
        }
        String sdkExtra = effect.getSdkExtra();
        if (!TextUtils.isEmpty(sdkExtra)) {
            try {
                return new JSONObject(sdkExtra).optBoolean(str, z);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gbooex", "org/json/JSONException", ProfileManager.VERSION);
                return z;
            }
        }
        return z;
    }
}
