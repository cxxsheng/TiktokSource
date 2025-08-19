package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0pXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519830pXm {
    public String LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSBInfo{bridgeName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusDescription='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", protocolVersion='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", costTime=");
        sb.append(this.LIZJ);
        sb.append(", invokeTime=");
        sb.append(this.LIZLLL);
        sb.append(", callbackTime=");
        sb.append(this.LJ);
        sb.append(", fireEventTime=");
        sb.append(0L);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
