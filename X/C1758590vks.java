package X;

import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0vks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758590vks {
    public final Size LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartSize(");
        sb.append(this.LIZIZ);
        sb.append('x');
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758590vks(int i, int i2) {
        Size size = new Size(i, i2);
        this.LIZ = size;
        this.LIZIZ = Math.max(size.getWidth(), size.getHeight());
        this.LIZJ = Math.min(size.getWidth(), size.getHeight());
    }
}
