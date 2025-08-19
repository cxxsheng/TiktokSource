package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ibJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252940ibJ {
    public final long LIZ = SystemClock.uptimeMillis();
    public long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final long LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"act_name\": \"");
        sb.append(this.LIZJ);
        sb.append("\", \"stage_name\": \"");
        sb.append(this.LIZLLL);
        sb.append("\", ");
        sb.append("\"cost_time\": ");
        sb.append(this.LIZIZ);
        sb.append(", \"index\": ");
        sb.append(this.LJFF);
        sb.append(", \"total_cost_time\": ");
        sb.append(this.LJI);
        sb.append(", \"session\": \"");
        sb.append(this.LJ);
        sb.append("\"}");
        return StringBuilderCache.release(sb);
    }

    public C1252940ibJ(String str, String str2, String str3, long j, long j2) {
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = j;
        this.LJI = j2;
    }
}
