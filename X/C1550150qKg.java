package X;

import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550150qKg {
    public long LIZ;
    public JSONObject LJI;
    public boolean LJII;
    public JSONObject LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public Function0<Unit> LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "draw_ad";
    public String LJFF = "";
    public Long LJIIIIZZ = 0L;
    public boolean LJIIL = true;

    public final void LIZ(AwemeRawAd awemeRawAd, String str) throws JSONException {
        if (awemeRawAd != null && str != null) {
            this.LIZ = C0G0D.LJII(awemeRawAd.getCreativeId());
            this.LIZIZ = awemeRawAd.getLogExtra();
            this.LJIIIIZZ = awemeRawAd.getGroupId();
            this.LIZJ = str;
            HashMap map = new HashMap();
            map.put("open_url", str);
            this.LJI = new JSONObject(map);
            AwemeSplashInfo splashInfo = awemeRawAd.getSplashInfo();
            if (splashInfo != null && !TextUtils.isEmpty(splashInfo.getAwesomeSplashId())) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_extra_data", this.LJI);
                C1570310qrC.LIZIZ.LJIIIZ(awemeRawAd, jSONObject);
                this.LJI = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "ad_extra_data"));
            }
        }
    }
}
