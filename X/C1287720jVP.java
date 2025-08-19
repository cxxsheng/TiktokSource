package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.0jVP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1287720jVP {
    public final String LIZ;
    public long LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final int[] LJ;
    public final int LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visibleScene=");
        sb.append(this.LIZ);
        sb.append(", sumFrame=");
        sb.append(this.LIZJ);
        sb.append(", sumDroppedFrames=");
        sb.append(this.LIZLLL);
        sb.append(", sumFrameCost=");
        sb.append(this.LIZIZ);
        sb.append(", dropLevel=");
        sb.append(Arrays.toString(this.LJ));
        return StringBuilderCache.release(sb);
    }

    public C1287720jVP(String str) {
        this.LIZ = str;
        int i = C1289940jYz.LIZIZ - 1;
        this.LJFF = i;
        this.LJ = new int[i + 1];
    }
}
