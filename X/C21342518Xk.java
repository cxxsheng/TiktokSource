package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21342518Xk implements InterfaceC21342018Xf {
    public List<String> LIZ;
    public List<String> LIZIZ;
    public List<String> LIZJ;
    public String LIZLLL;
    public int LJ;
    public int LJFF;
    public String LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.InterfaceC21342018Xf
    public final String getKey() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append("_encrypt");
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZJ() {
        if (TextUtils.isEmpty(this.LIZLLL) || this.LJ <= 0 || C18XM.LIZ(this.LIZJ) || TextUtils.isEmpty((CharSequence) ((ArrayList) this.LIZJ).get(0))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21342018Xf
    public final String getDownloadUrl() {
        List<String> list;
        if (!LIZJ() || (list = this.LIZJ) == null || ((ArrayList) list).isEmpty()) {
            return null;
        }
        return C21348118Zo.LIZJ((String) ((ArrayList) this.LIZJ).get(0));
    }

    public final void LIZ(JSONObject jSONObject) {
        int i;
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("play_track_url_list");
        boolean z = false;
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            this.LIZ = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                try {
                    this.LIZ.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i2));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.mo.SplashAdVideoInfo", "extractField", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("playover_track_url_list");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0) {
            this.LIZIZ = new ArrayList();
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                try {
                    this.LIZIZ.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i3));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ad.spl.co.mo.SplashAdVideoInfo", "extractField", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("video_url_list");
        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() != 0) {
            this.LIZJ = new ArrayList();
            for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
                try {
                    this.LIZJ.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray3, i4));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.ad.spl.co.mo.SplashAdVideoInfo", "extractField", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
        }
        this.LIZLLL = jSONObject.optString("video_id");
        jSONObject.optLong("video_group_id");
        jSONObject.optBoolean("voice_switch");
        this.LJII = jSONObject.optLong("video_duration_ms");
        String strOptString = jSONObject.optString("video_density");
        this.LJI = jSONObject.optString("secret_key");
        int iIndexOf = strOptString.indexOf("x");
        if (iIndexOf >= 0 && (i = iIndexOf + 1) < strOptString.length()) {
            this.LJFF = Integer.parseInt(strOptString.substring(0, iIndexOf));
            this.LJ = Integer.parseInt(strOptString.substring(i));
            jSONObject.optInt("resource_type");
            if (jSONObject.optInt("is_h265", 0) == 1) {
                z = true;
            }
            this.LJIIIIZZ = z;
        }
    }
}
