package X;

import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ie4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475530Ie4 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;
    public final String LJI;
    public final JSONObject LJII;
    public String LJIIIIZZ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mp_id", this.LIZ);
        jSONObject.put(Constants.APP_ID, this.LIZIZ);
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, this.LIZJ);
        String str = this.LJIIIIZZ;
        if (str != null) {
            jSONObject.put("scene_version", str);
        }
        jSONObject.put("device_info", this.LIZLLL);
        jSONObject.put("mp_page_info", this.LJ);
        jSONObject.put("user_info", this.LJFF);
        jSONObject.put("mp_schema", this.LJI);
        jSONObject.put(MiPushMessage.KEY_EXTRA, this.LJII);
        return jSONObject;
    }

    public C475530Ie4(String mpid, String appid, String appversion, String mppageinfo, String mpschema, JSONObject deviceinfo, JSONObject userinfo, JSONObject extra) {
        Intrinsics.checkNotNullParameter(mpid, "mpid");
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(appversion, "appversion");
        Intrinsics.checkNotNullParameter(deviceinfo, "deviceinfo");
        Intrinsics.checkNotNullParameter(mppageinfo, "mppageinfo");
        Intrinsics.checkNotNullParameter(userinfo, "userinfo");
        Intrinsics.checkNotNullParameter(mpschema, "mpschema");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = mpid;
        this.LIZIZ = appid;
        this.LIZJ = appversion;
        this.LIZLLL = deviceinfo;
        this.LJ = mppageinfo;
        this.LJFF = userinfo;
        this.LJI = mpschema;
        this.LJII = extra;
    }
}
