package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0msJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417240msJ {
    public final C1417220msH LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;

    public final boolean LIZ() {
        C1417220msH c1417220msH = this.LIZ;
        if (c1417220msH == null || c1417220msH.LIZ != 1) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCertResult(status=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(", ticket=");
        sb.append(this.LIZLLL);
        sb.append(", extraData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1417240msJ(C1417220msH c1417220msH, int i, String str, String str2, JSONObject jSONObject) {
        this.LIZ = c1417220msH;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = jSONObject;
    }
}
