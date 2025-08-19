package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* renamed from: X.0P1X, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P1X {
    public static final C0P1X LJI = new C0P1X(180, ReportExperiment.MASK_REPORT, 15, ReportExperiment.MASK_REPORT);
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoQuality(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", fps=");
        sb.append(this.LIZJ);
        sb.append(", bitrate=");
        sb.append(this.LIZLLL);
        sb.append(", origWidth=");
        sb.append(this.LJ);
        sb.append(", origHeight=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0P1X(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i;
        this.LJFF = i2;
    }
}
