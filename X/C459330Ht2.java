package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0Ht2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459330Ht2 implements InterfaceC459320Ht1 {
    public C459340Ht3 LIZ;
    public boolean LIZIZ;
    public C459370Ht6 LIZJ;
    public boolean LJ;
    public final C459360Ht5 LIZLLL = new C459360Ht5();
    public int LJFF = -1;
    public int LJI = -1;
    public int[] LJII = null;

    public final void LIZ() throws IOException {
        if (this.LIZIZ) {
            this.LIZIZ = false;
            C459340Ht3 c459340Ht3 = this.LIZ;
            InputStream inputStream = c459340Ht3.LIZ;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                c459340Ht3.LIZ = null;
                c459340Ht3.LIZIZ = false;
            }
            this.LIZ = null;
            this.LIZJ = null;
            C459360Ht5 c459360Ht5 = this.LIZLLL;
            c459360Ht5.LIZIZ = 0;
            c459360Ht5.LIZJ = 0;
            this.LJFF = -1;
            this.LJI = -1;
            this.LJII = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
    
        r14.LJFF = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b0, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e2, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("Invalid chunk type (");
        r1.append(r4);
        r1.append(").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01fa, code lost:
    
        throw new java.io.IOException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01fb, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("Invalid resource ids size (");
        r1.append(r4);
        r1.append(").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0213, code lost:
    
        throw new java.io.IOException(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459330Ht2.LIZIZ():void");
    }

    public final String LIZJ(int i) {
        int i2 = this.LJII[LIZLLL(i) + 1];
        if (i2 == -1) {
            return "";
        }
        return this.LIZJ.LIZ(i2);
    }

    public final int LIZLLL(int i) {
        if (this.LJFF == 2) {
            int i2 = i * 5;
            if (i2 < this.LJII.length) {
                return i2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid attribute index (");
            sb.append(i);
            sb.append(").");
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        throw new IndexOutOfBoundsException("Current event is not START_TAG.");
    }
}
