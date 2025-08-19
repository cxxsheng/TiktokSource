package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0P2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642530P2a {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCSpatialAudioOrientation(x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", z=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C642530P2a(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
