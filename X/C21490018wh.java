package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.18wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21490018wh {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareAdInfo{mTitle='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mDescription='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", mImageUrl='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", mShareUrl='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C21490018wh(JSONObject jSONObject) {
        this.LIZ = jSONObject.optString("share_title");
        this.LIZIZ = jSONObject.optString("share_desc");
        this.LIZJ = jSONObject.optString("share_icon");
        this.LIZLLL = jSONObject.optString("share_url");
    }
}
