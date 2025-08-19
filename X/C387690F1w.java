package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387690F1w<T> {
    public final int LIZ;
    public final int LIZIZ;
    public final T LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C387690F1w(int i, int i2, C0F21 c0f21) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c0f21;
        if (i >= 0) {
            if (i2 > 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("size should be >0, but was ");
            sb.append(i2);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startIndex should be >= 0, but was ");
        sb2.append(i);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }
}
