package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Oju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C632030Oju {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public float LIZLLL;

    public final boolean LIZ() {
        if (this.LIZ > this.LIZJ && this.LIZLLL > 0.001f) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExposureCompensationInfo{max = ");
        sb.append(this.LIZ);
        sb.append(", exposure = ");
        sb.append(this.LIZIZ);
        sb.append(", min = ");
        sb.append(this.LIZJ);
        sb.append(", step = ");
        sb.append(this.LIZLLL);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
