package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0jOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283610jOm {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public long LJIIIIZZ;
    public List<String> LJIIIZ;
    public List<String> LJIIJ;
    public List<String> LJIIJJI;
    public boolean LJIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiskConfig{isEnable=");
        sb.append(this.LIZ);
        sb.append(", diskThresholdBytes=");
        sb.append(this.LIZIZ);
        sb.append(", folderThresholdBytes=");
        sb.append(this.LIZJ);
        sb.append(", fileThresholdBytes=");
        sb.append(this.LIZLLL);
        sb.append(", reportMaxCount=");
        sb.append(this.LJ);
        sb.append(", reportMaxOutdatedCount=");
        sb.append(this.LJFF);
        sb.append(", reportMaxTopCount=");
        sb.append(this.LJI);
        sb.append(", reportExceptionDirMaxCount=");
        sb.append(this.LJII);
        sb.append(", outdatedIntervalMs=");
        sb.append(this.LJIIIIZZ);
        sb.append(", customRelativePaths=");
        sb.append(this.LJIIIZ);
        sb.append(", ignoredRelativePaths=");
        sb.append(this.LJIIJ);
        sb.append(", complianceRelativePaths=");
        sb.append(this.LJIIJJI);
        sb.append(", isSample=");
        sb.append(this.LJIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
