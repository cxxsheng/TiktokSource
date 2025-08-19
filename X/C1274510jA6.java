package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jA6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1274510jA6 {
    public String LIZ;
    public List<Integer> LIZIZ = new ArrayList();
    public List<Long> LIZJ = new ArrayList();
    public boolean LIZLLL = false;
    public long LJ;
    public long LJFF;
    public long LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuClusterFreqInfo{name='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", affectedCpuList=");
        sb.append(this.LIZIZ);
        sb.append(", freqList=");
        sb.append(this.LIZJ);
        sb.append(", isLockFreq=");
        sb.append(this.LIZLLL);
        sb.append(", scalingMinFreq=");
        sb.append(this.LJ);
        sb.append(", scalingCurFreq=");
        sb.append(this.LJFF);
        sb.append(", scalingMaxFreq=");
        sb.append(this.LJI);
        sb.append(", scalingMinFreqLevel=");
        sb.append(this.LJII);
        sb.append(", scalingCurFreqLevel=");
        sb.append(this.LJIIIIZZ);
        sb.append(", scalingMaxFreqLevel=");
        sb.append(this.LJIIIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
