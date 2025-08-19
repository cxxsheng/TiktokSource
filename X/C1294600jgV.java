package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0jgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294600jgV {
    public final String LIZ;
    public final long[] LIZIZ;
    public boolean LIZJ;
    public C1294610jgW LIZLLL;
    public final /* synthetic */ C1294590jgU LJ;

    public final String LIZJ() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.LIZIZ) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }

    public final File LIZ(int i) {
        File file = this.LJ.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(".");
        sb.append(i);
        sb.append(".jpg");
        return new File(file, StringBuilderCache.release(sb));
    }

    public final File LIZIZ(int i) {
        File file = this.LJ.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(".");
        sb.append(i);
        sb.append(".tmp");
        return new File(file, StringBuilderCache.release(sb));
    }

    public C1294600jgV(C1294590jgU c1294590jgU, String str) {
        this.LJ = c1294590jgU;
        this.LIZ = str;
        this.LIZIZ = new long[c1294590jgU.f];
    }
}
