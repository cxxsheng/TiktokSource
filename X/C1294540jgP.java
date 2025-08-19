package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0jgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294540jgP {
    public final String LIZ;
    public final long[] LIZIZ;
    public boolean LIZJ;
    public C1294530jgO LIZLLL;
    public final /* synthetic */ C1294520jgN LJ;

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

    public C1294540jgP(C1294520jgN c1294520jgN, String str) {
        this.LJ = c1294520jgN;
        this.LIZ = str;
        this.LIZIZ = new long[c1294520jgN.g];
    }
}
