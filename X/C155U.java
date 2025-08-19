package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.155U, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C155U {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WsChannelMsg{logId=");
        sb.append(0L);
        sb.append(", service=");
        sb.append(0);
        sb.append(", method=");
        sb.append(this.LIZ);
        sb.append(", msgHeaders=");
        sb.append((Object) null);
        sb.append(", payloadEncoding='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", payloadType='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
