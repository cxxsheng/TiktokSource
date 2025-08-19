package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636900sab {
    public final String LIZ;
    public final long LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public final long LJFF;
    public Long LJI;
    public long LJII;
    public String LJIIIIZZ;
    public long LJIIIZ;

    public final String LIZIZ() {
        int i = this.LIZJ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return "unknown";
                        }
                        return "complete";
                    }
                    return "completing";
                }
                return "interrupted";
            }
            return "recognition";
        }
        return "init";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognitionInfo(reqId=");
        sb.append(this.LIZLLL);
        sb.append(", state=");
        sb.append(LIZIZ());
        sb.append(", keyword=");
        sb.append(this.LIZ);
        sb.append(", traceback=");
        sb.append(this.LIZIZ);
        sb.append(", asrResult=");
        sb.append(this.LJ);
        sb.append(", asrStartTime=");
        sb.append(this.LJFF);
        sb.append(", duration=");
        sb.append(this.LJII);
        sb.append(", path=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(String str) {
        int i = this.LIZJ;
        if (i != 1 && i != 3) {
            return false;
        }
        this.LIZJ = 4;
        this.LJIIIIZZ = str;
        this.LJII = (System.currentTimeMillis() - this.LJFF) + this.LIZIZ;
        return true;
    }

    public C1636900sab(String keyword, long j) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = keyword;
        this.LIZIZ = j;
        this.LJ = keyword;
        this.LJFF = System.currentTimeMillis();
    }
}
