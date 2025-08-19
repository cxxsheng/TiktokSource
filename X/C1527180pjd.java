package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0pjd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527180pjd {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchError{method='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", errorMessage='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", errorCode=");
        sb.append(0);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(", requestErrorCode=");
        sb.append(this.LIZLLL);
        sb.append(", requestErrorMsg='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", jsbReturn=");
        sb.append(0);
        sb.append(", hitPrefetch=");
        sb.append(0);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
