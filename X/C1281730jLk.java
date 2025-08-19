package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.0jLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281730jLk {
    public String LIZ;
    public String LIZIZ;
    public HashSet<String> LIZJ;
    public HashMap<String, Object> LIZLLL;
    public long LJFF;
    public long LJI;
    public long LJ = -1;
    public float LJII = -1.0f;
    public int LJIIIIZZ = 1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcInfo{pidName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", pid=");
        sb.append(this.LIZIZ);
        sb.append(", cpuTime=");
        sb.append(this.LJ);
        sb.append(", currentTime=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
