package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249521CuR {
    public String LIZ;
    public Integer LIZIZ = 0;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Payload(conversationId=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
