package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0jiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295690jiG {
    public String LIZ = "";
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public int LIZLLL = -1;
    public String LJ = "";
    public final JSONObject LJFF = new JSONObject();
    public final JSONObject LJI = new JSONObject();
    public final JSONObject LJII = new JSONObject();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LVApiMonitorEvent(path='");
        sb.append(this.LIZ);
        sb.append("', st=");
        sb.append(this.LIZIZ);
        sb.append(", cost=");
        sb.append(this.LIZJ);
        sb.append(", success=");
        sb.append(this.LIZLLL);
        sb.append(", errorCode=");
        sb.append(0);
        sb.append(", errorDesc=");
        sb.append(this.LJ);
        sb.append(", category=");
        sb.append(this.LJFF);
        sb.append(", metric=");
        sb.append(this.LJI);
        sb.append(", extraLog=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
