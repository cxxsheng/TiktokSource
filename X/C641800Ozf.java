package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ozf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C641800Ozf {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Orientation{x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", z=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C641800Ozf(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
