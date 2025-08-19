package X;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.Okio;
import okio.Source;

/* renamed from: X.1A7M, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7M {
    public final String LIZ;
    public final long[] LIZIZ;
    public final File[] LIZJ;
    public final File[] LIZLLL;
    public boolean LJ;
    public C1A7R LJFF;
    public long LJI;
    public final /* synthetic */ C1A7I LJII;

    public final C2178431A7i LIZ() throws IOException, CloneNotSupportedException {
        Source source;
        if (Thread.holdsLock(this.LJII)) {
            Source[] sourceArr = new Source[this.LJII.h];
            this.LIZIZ.clone();
            int i = 0;
            while (true) {
                try {
                    C1A7I c1a7i = this.LJII;
                    if (i < c1a7i.h) {
                        InterfaceC2178591A7y interfaceC2178591A7y = c1a7i.a;
                        File file = this.LIZJ[i];
                        interfaceC2178591A7y.getClass();
                        sourceArr[i] = Okio.source(file);
                        i++;
                    } else {
                        return new C2178431A7i(c1a7i, this.LIZ, this.LJI, sourceArr);
                    }
                } catch (FileNotFoundException unused) {
                    for (int i2 = 0; i2 < this.LJII.h && (source = sourceArr[i2]) != null; i2++) {
                        C1292090jcS.LIZJ(source);
                    }
                    return null;
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    public C1A7M(C1A7I c1a7i, String str) {
        this.LJII = c1a7i;
        this.LIZ = str;
        int i = c1a7i.h;
        this.LIZIZ = new long[i];
        this.LIZJ = new File[i];
        this.LIZLLL = new File[i];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i2 = 0; i2 < c1a7i.h; i2++) {
            sb.append(i2);
            this.LIZJ[i2] = new File(c1a7i.b, sb.toString());
            sb.append(".tmp");
            this.LIZLLL[i2] = new File(c1a7i.b, sb.toString());
            sb.setLength(length);
        }
    }
}
