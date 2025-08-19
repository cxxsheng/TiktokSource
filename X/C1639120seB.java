package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0seB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639120seB {
    public String LIZ = "";
    public boolean LIZIZ = false;
    public long LIZJ = 0;
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public final List<String> LJI = new ArrayList();
    public C1640400sgF LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("s:");
        sb.append(this.LJI);
        sb.append(",m:");
        sb.append(this.LIZ);
        sb.append(",gid:");
        sb.append(this.LJ);
        sb.append(",aid:");
        sb.append(this.LJFF);
        sb.append(",bir:");
        sb.append(this.LIZIZ);
        sb.append(",sc:");
        sb.append(this.LIZJ);
        sb.append(",ext:");
        sb.append(this.LIZLLL);
        sb.append("; ");
        return StringBuilderCache.release(sb);
    }
}
