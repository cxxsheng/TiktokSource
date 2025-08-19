package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Bgt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215641Bgt {
    public final int LIZ;
    public final int LIZIZ;
    public final C2215661Bgv LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TargetText{paraId=");
        sb.append(this.LIZ);
        sb.append(", offset=");
        sb.append(this.LIZIZ);
        sb.append(", endpoint=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2215641Bgt(int i, int i2, C2215661Bgv c2215661Bgv) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c2215661Bgv;
    }
}
