package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0oUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479660oUz {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevPkLayoutData{marginTop=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1479660oUz(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
