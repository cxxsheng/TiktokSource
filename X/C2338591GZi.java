package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1GZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2338591GZi {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.LIZ);
        sb.append(" ");
        sb.append(this.LIZIZ);
        sb.append(" ");
        sb.append(this.LIZJ);
        sb.append(" ");
        sb.append(this.LIZLLL);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public C2338591GZi(C2338591GZi c2338591GZi) {
        this.LIZ = c2338591GZi.LIZ;
        this.LIZIZ = c2338591GZi.LIZIZ;
        this.LIZJ = c2338591GZi.LIZJ;
        this.LIZLLL = c2338591GZi.LIZLLL;
    }

    public C2338591GZi(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
