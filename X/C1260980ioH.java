package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ioH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1260980ioH {
    public long LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public long LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" ");
        sb.append(this.LIZIZ);
        sb.append(" ");
        String str = this.LIZJ;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.LIZLLL);
        sb.append(" ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C1260980ioH(int i, String str, long j, String str2, long j2) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = j2;
    }
}
