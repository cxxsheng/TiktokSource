package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0pXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519810pXk {
    public String LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public String LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSBInfo{bridgeName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusDescription='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", protocolVersion='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", costTime=");
        sb.append(this.LJ);
        sb.append(", invokeTime=");
        sb.append(this.LJFF);
        sb.append(", callbackTime=");
        sb.append(this.LJI);
        sb.append(", fireEventTime=");
        sb.append(0L);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
