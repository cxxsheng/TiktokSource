package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Epk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297571Epk {
    public float LIZ;
    public float LIZIZ;
    public final float LIZJ;

    public C2297571Epk() {
        this(0.1f);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HorizontalScrollable(scrollX=");
        sb.append(this.LIZ);
        sb.append(", maxScroll=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2297571Epk(float f) {
        this.LIZJ = f;
    }
}
