package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0HPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444810HPo {
    public JSONObject LIZIZ;
    public int LIZ = Integer.MIN_VALUE;
    public String LIZJ = "";
    public int LIZLLL = Integer.MIN_VALUE;
    public String LJ = "";
    public String LJFF = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperatorResult{httpCode=");
        sb.append(this.LIZ);
        sb.append(", body=");
        sb.append(this.LIZIZ);
        sb.append(", data='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", statusMessage='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
