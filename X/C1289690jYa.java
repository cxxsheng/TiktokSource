package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0jYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289690jYa {
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public int LJFF;
    public final long LJI;
    public final long LJII;
    public final JSONObject LJIIJ;
    public final long LIZ = System.currentTimeMillis();
    public final Object LJIIJJI = new Object();
    public final String LJIIIIZZ = "unknown";
    public final String LJIIIZ = null;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransactionData{requestStart=");
        sb.append(this.LIZ);
        sb.append(", url='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", carrier='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", totalTime=");
        sb.append(this.LIZLLL);
        sb.append(", statusCode=");
        sb.append(this.LJ);
        sb.append(", errorCode=");
        sb.append(this.LJFF);
        sb.append(", bytesSent=");
        sb.append(this.LJI);
        sb.append(", bytesReceived=");
        sb.append(this.LJII);
        sb.append(", wanType='");
        sb.append(this.LJIIIIZZ);
        sb.append('\'');
        sb.append(", httpMethod='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", extraData=");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1289690jYa(String str, String str2, long j, int i, int i2, long j2, long j3, JSONObject jSONObject) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = j2;
        this.LJII = j3;
        this.LJIIJ = jSONObject;
    }
}
