package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CGI, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CGI {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralConfig{module='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", parentPath='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", path='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", moduleType='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
