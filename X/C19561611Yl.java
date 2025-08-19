package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19561611Yl {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public static boolean LIZ(C19561611Yl c19561611Yl) {
        if ((TextUtils.isEmpty(c19561611Yl.LIZ) || TextUtils.isEmpty(c19561611Yl.LIZIZ) || TextUtils.isEmpty(c19561611Yl.LIZJ) || TextUtils.isEmpty(c19561611Yl.LIZLLL) || TextUtils.isEmpty(c19561611Yl.LJ)) && !TextUtils.isEmpty(c19561611Yl.LJI)) {
            return false;
        }
        return true;
    }

    public static JSONObject LIZIZ(C19561611Yl c19561611Yl) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("app_name", c19561611Yl.LIZ);
            jSONObject.putOpt("developer_name", c19561611Yl.LIZIZ);
            jSONObject.putOpt("version_name", c19561611Yl.LIZJ);
            jSONObject.putOpt("permission_url", c19561611Yl.LIZLLL);
            jSONObject.putOpt("policy_url", c19561611Yl.LJ);
            jSONObject.putOpt("icon_url", c19561611Yl.LJFF);
            jSONObject.putOpt("desc_url", c19561611Yl.LJI);
            jSONObject.putOpt("reg_url", c19561611Yl.LJII);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.downloadad.api.do.AppPkgInfo", "generateAppPkgInfoJson", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "AdDownloadEventConfig appPkginfo fromJson");
            return jSONObject;
        }
    }

    public static C19561611Yl LIZJ(JSONObject jSONObject) {
        C19561611Yl c19561611Yl = new C19561611Yl();
        c19561611Yl.LIZ = jSONObject.optString("app_name");
        c19561611Yl.LIZIZ = jSONObject.optString("developer_name");
        c19561611Yl.LIZJ = jSONObject.optString("version_name");
        c19561611Yl.LIZLLL = jSONObject.optString("permission_url");
        c19561611Yl.LJ = jSONObject.optString("policy_url");
        c19561611Yl.LJFF = jSONObject.optString("icon_url");
        c19561611Yl.LJI = jSONObject.optString("desc_url");
        c19561611Yl.LJII = jSONObject.optString("reg_url");
        return c19561611Yl;
    }
}
