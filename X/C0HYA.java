package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HYA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HYA {
    public boolean LIZ;
    public String LIZIZ = "unknown_result_msg";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{result:");
        sb.append(this.LIZ);
        sb.append(" msg:");
        sb.append(this.LIZIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
