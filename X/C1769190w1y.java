package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0w1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1769190w1y {
    public boolean LIZ;
    public String LIZIZ = "";

    public final Exception LIZ() {
        return new Exception(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response{isSuccess=");
        sb.append(this.LIZ);
        sb.append(", errMsg='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
