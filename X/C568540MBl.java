package X;

import java.io.File;

/* renamed from: X.0MBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568540MBl {
    public final String LIZ;
    public final long[] LIZIZ;
    public final File[] LIZJ;
    public final File[] LIZLLL;
    public boolean LJ;
    public C568530MBk LJFF;
    public final /* synthetic */ C1294310jg2 LJI;

    public final String LIZ() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.LIZIZ) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }

    public C568540MBl(C1294310jg2 c1294310jg2, String str) {
        this.LJI = c1294310jg2;
        this.LIZ = str;
        int i = c1294310jg2.g;
        this.LIZIZ = new long[i];
        this.LIZJ = new File[i];
        this.LIZLLL = new File[i];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i2 = 0; i2 < c1294310jg2.g; i2++) {
            sb.append(i2);
            this.LIZJ[i2] = new File(c1294310jg2.a, sb.toString());
            sb.append(".tmp");
            this.LIZLLL[i2] = new File(c1294310jg2.a, sb.toString());
            sb.setLength(length);
        }
    }
}
