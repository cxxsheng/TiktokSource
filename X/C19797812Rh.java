package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19797812Rh {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefData(max=");
        sb.append(this.LIZ);
        sb.append(", min=");
        sb.append(this.LIZIZ);
        sb.append(", avg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19797812Rh(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
