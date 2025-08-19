package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.1IF5, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IF5 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public C1IF6 LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public JSONObject LJIIJJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInfo{mChannel='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mStrategy='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", mContentType='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", mTitle='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", mText='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", mImageUrl='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", mTargetUrl='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", mTokenShareInfo=");
        sb.append(this.LJII);
        sb.append(", mIsShowPanel=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mVideoUrl='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", mPanelId='");
        sb.append(this.LJIIJ);
        sb.append('\'');
        sb.append(", mExtra=");
        sb.append(this.LJIIJJI);
        sb.append(", mRawData=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C1IF5 LIZ(JSONObject jSONObject) {
        C1IF5 c1if5 = new C1IF5();
        if (jSONObject == null) {
            return c1if5;
        }
        String strOptString = jSONObject.optString("channel");
        String strOptString2 = jSONObject.optString("strategy");
        String strOptString3 = jSONObject.optString("content_type");
        String strOptString4 = jSONObject.optString(MiPushMessage.KEY_TITLE);
        String strOptString5 = jSONObject.optString("abstract");
        String strOptString6 = jSONObject.optString("target_url");
        String strOptString7 = jSONObject.optString("video_url");
        String strOptString8 = jSONObject.optString("image_url");
        String strOptString9 = jSONObject.optString("panel_id");
        boolean zOptBoolean = jSONObject.optBoolean("show_panel");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("token");
        if (jSONObjectOptJSONObject != null) {
            C1IF6 c1if6 = new C1IF6();
            c1if6.LIZ = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
            c1if6.LIZIZ = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC);
            c1if6.LIZJ = jSONObjectOptJSONObject.optString("tips");
            c1if5.LJII = c1if6;
        }
        c1if5.LJIIJJI = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        c1if5.LIZ = strOptString;
        c1if5.LIZIZ = strOptString2;
        c1if5.LIZJ = strOptString3;
        c1if5.LIZLLL = strOptString4;
        c1if5.LJ = strOptString5;
        c1if5.LJI = strOptString6;
        c1if5.LJFF = strOptString8;
        c1if5.LJIIIZ = strOptString7;
        c1if5.LJIIIIZZ = zOptBoolean;
        c1if5.LJIIJ = strOptString9;
        return c1if5;
    }
}
