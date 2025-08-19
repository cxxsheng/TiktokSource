package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0I5U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5U {
    public Integer LIZ;
    public String LIZIZ;
    public Exception LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PseudoCodeReportResult{code=");
        sb.append(this.LIZ);
        sb.append(", message='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", exception=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
