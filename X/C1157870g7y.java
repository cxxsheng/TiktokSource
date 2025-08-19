package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0g7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157870g7y {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchError{method='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", errorMessage='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
