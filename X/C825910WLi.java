package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0WLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825910WLi {
    public int LIZ;
    public JSONObject LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonResponse{code=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", message='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", sec_message='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
