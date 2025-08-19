package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17tT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21215217tT {
    public final long LIZ;
    public final String[] LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public int LJI;
    public long LJII;
    public int LJIIIIZZ;
    public final long LJIIIZ;
    public long LJIIJ;

    public int LIZ() {
        return 0;
    }

    public final void LIZJ() {
        this.LJI++;
    }

    public final String LIZIZ() {
        return this.LIZIZ[Math.min(this.LJI, this.LIZIZ.length - 1)];
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetResourceRequest{id=");
        sb.append(this.LIZ);
        sb.append(", urls='");
        sb.append(this.LIZIZ);
        sb.append("', md5='");
        sb.append(this.LIZJ);
        sb.append("', sourceFrom='");
        sb.append(this.LIZLLL);
        sb.append("', needToUnzip=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C21215217tT(long j, String[] urls, String md5, long j2) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.LIZ = j;
        this.LIZIZ = urls;
        this.LIZJ = md5;
        this.LIZLLL = j2;
        this.LJ = true;
        this.LJI = -1;
        this.LJII = 0L;
        this.LJIIIIZZ = 1;
        this.LJIIIZ = System.currentTimeMillis();
    }
}
