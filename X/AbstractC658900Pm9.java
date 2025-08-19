package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Pm9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC658900Pm9 {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean LIZ() {
        if (this.LIZ == 2) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append("{mode=");
        sb.append(this.LIZ);
        sb.append(" id=");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC658900Pm9(String str, int i, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
