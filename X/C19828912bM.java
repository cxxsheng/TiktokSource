package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.12bM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19828912bM {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public String LJ;
    public final int LJFF;
    public final String LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final JSONObject LJIIIZ;

    public final boolean LIZ() {
        if (!"deny".equals(this.LIZJ) && !"black".equals(this.LIZJ)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SccResult{mCode=");
        sb.append(this.LIZ);
        sb.append(", mMessage='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", mLabel='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", mClientReason='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", mClientLogId='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", mScore=");
        sb.append(this.LJFF);
        sb.append(", mBlockStyle='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", mShowingBlankPage=");
        sb.append(this.LJII);
        sb.append(", mPassedTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mOriginJsonResponse=");
        sb.append(this.LJIIIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C19828912bM(JSONObject jSONObject) {
        this.LJIIIZ = jSONObject;
        this.LIZ = jSONObject.optInt("code", -1);
        this.LIZIZ = jSONObject.optString("message", "fail");
        this.LIZLLL = jSONObject.optString("scc_reason", "");
        this.LJIIIIZZ = jSONObject.optInt("scc_passed_time", -1);
        this.LJ = jSONObject.optString("scc_logid", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        boolean z = false;
        if (jSONObjectOptJSONObject != null) {
            this.LIZJ = jSONObjectOptJSONObject.optString("label", "notice");
            this.LJFF = jSONObjectOptJSONObject.optInt("score", 0);
            this.LJI = jSONObjectOptJSONObject.optString("block_style", "");
        } else {
            this.LIZJ = "allow";
            this.LJFF = 0;
            this.LJI = "";
        }
        if (LIZ() && (TextUtils.isEmpty(this.LJI) || this.LJI.equals("forbid"))) {
            z = true;
        }
        this.LJII = z;
    }
}
