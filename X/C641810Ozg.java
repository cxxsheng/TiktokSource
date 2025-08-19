package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ozg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C641810Ozg {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCSpatialAudioPosition{x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", z=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C641810Ozg(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
