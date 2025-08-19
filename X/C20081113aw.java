package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20081113aw {
    public int LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public double LJI;
    public ArrayList<String> LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public double LJIILIIL;
    public int LJIILJJIL;
    public ArrayList<String> LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public double LJIJJ;
    public int LJIJJLI = 1;

    public final double LIZIZ() {
        int i = this.LJIJJLI;
        if (i == 2) {
            return this.LJIILIIL;
        }
        if (i == 4) {
            return this.LJIJJ;
        }
        return this.LJI;
    }

    public final int LIZJ(int i) {
        int i2 = this.LJIJJLI;
        if (i2 == 2) {
            if (i != 0) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                return -1;
                            }
                            return this.LJIIL;
                        }
                        return this.LJIIJJI;
                    }
                    return this.LJIIJ;
                }
                return this.LJIIIZ;
            }
            return this.LJIIIIZZ;
        }
        if (i2 == 4) {
            if (i != 0) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                return -1;
                            }
                            return this.LJIJI;
                        }
                        return this.LJIJ;
                    }
                    return this.LJIIZILJ;
                }
                return this.LJIILLIIL;
            }
            return this.LJIILJJIL;
        }
        if (i != 0) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            return -1;
                        }
                        return this.LJFF;
                    }
                    return this.LJ;
                }
                return this.LIZLLL;
            }
            return this.LIZJ;
        }
        return this.LIZ;
    }

    public final void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.has("img_num")) {
            if (this.LJIJJLI != 3) {
                this.LJIJJLI = 1;
            }
        } else if (jSONObject.has("ImgUrl")) {
            this.LJIJJLI = 2;
        }
        int i = this.LJIJJLI;
        int i2 = 0;
        if (i != 1 && i != 3) {
            if (i == 2) {
                try {
                    this.LJIIIIZZ = JSONObjectProtectorUtils.getInt(jSONObject, "ImgNum");
                    jSONObject.optString("Uri");
                    jSONObject.optString("ImgUrl");
                    this.LJIIIZ = jSONObject.optInt("ImgXSize");
                    this.LJIIJ = jSONObject.optInt("ImgYSize");
                    this.LJIIJJI = jSONObject.optInt("ImgXLen");
                    this.LJIIL = jSONObject.optInt("ImgYLen");
                    jSONObject.optDouble("Duration");
                    this.LJIILIIL = jSONObject.optDouble("Interval");
                    jSONObject.optString("Fext");
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.mo.vid93", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e);
                    return;
                }
            }
            if (i == 4) {
                this.LJIILJJIL = jSONObject.optInt("CaptureNum");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("StoreUrls");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    this.LJIILL = new ArrayList<>();
                    while (i2 < jSONArrayOptJSONArray.length()) {
                        this.LJIILL.add(jSONArrayOptJSONArray.optString(i2));
                        i2++;
                    }
                }
                this.LJIILLIIL = jSONObject.optInt("CellWidth");
                this.LJIIZILJ = jSONObject.optInt("CellHeight");
                this.LJIJ = jSONObject.optInt("ImgXLen");
                this.LJIJI = jSONObject.optInt("ImgYLen");
                this.LJIJJ = jSONObject.optDouble("Interval");
                jSONObject.optString("Format");
                return;
            }
            return;
        }
        try {
            this.LIZ = JSONObjectProtectorUtils.getInt(jSONObject, "img_num");
            if (TextUtils.isEmpty(jSONObject.optString("uri"))) {
                jSONObject.optString("img_uri");
            }
            this.LIZIZ = jSONObject.optString("img_url");
            this.LIZJ = jSONObject.optInt("img_x_size");
            this.LIZLLL = jSONObject.optInt("img_y_size");
            this.LJ = jSONObject.optInt("img_x_len");
            this.LJFF = jSONObject.optInt("img_y_len");
            jSONObject.optDouble("duration");
            this.LJI = jSONObject.optDouble("interval");
            jSONObject.optString("fext");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("img_urls");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                this.LJII = new ArrayList<>();
                while (i2 < jSONArrayOptJSONArray2.length()) {
                    this.LJII.add(jSONArrayOptJSONArray2.optString(i2));
                    i2++;
                }
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.vid93", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
            TTVideoEngineLog.d(e2);
        }
    }
}
