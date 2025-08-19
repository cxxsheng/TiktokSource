package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Irf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483960Irf {
    public final int LIZ;
    public final String LIZIZ;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(this.LIZ);
        sb.append(",msg:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C483960Irf(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
