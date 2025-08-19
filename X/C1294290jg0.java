package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0jg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294290jg0 {
    public final String LIZ;
    public final long[] LIZIZ;
    public boolean LIZJ;
    public C1294280jfz LIZLLL;
    public final /* synthetic */ C1294300jg1 LJ;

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

    public C1294290jg0(C1294300jg1 c1294300jg1, String str) {
        this.LJ = c1294300jg1;
        this.LIZ = str;
        this.LIZIZ = new long[c1294300jg1.f];
    }
}
