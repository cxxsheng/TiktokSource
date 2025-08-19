package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905330ZWu {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SvcParams(enable=");
        sb.append(this.LIZ);
        sb.append(", discardMaxTemporalIdOffset=");
        sb.append(this.LIZIZ);
        sb.append(", discardInterval=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C905330ZWu(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
