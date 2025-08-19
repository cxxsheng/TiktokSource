package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1284940jQv {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"start\":");
        sb.append(this.LIZ);
        sb.append(",\"end\":");
        sb.append(this.LIZIZ);
        sb.append(",\"function:\":");
        sb.append(this.LJ);
        sb.append(",\"file_size\":");
        sb.append(this.LIZJ);
        sb.append(",\"cost_millis\":");
        sb.append(this.LIZIZ - this.LIZ);
        sb.append(",\"file_name\":\"");
        sb.append(this.LIZLLL);
        sb.append("\"}");
        return StringBuilderCache.release(sb);
    }
}
