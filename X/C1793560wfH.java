package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1793560wfH {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoElement{path='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", speed=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1793560wfH(String str, int i, int i2, float f) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
    }
}
