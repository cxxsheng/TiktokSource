package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.12bH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19828412bH {
    public Map<String, String> LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public int LJ = 3000;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlRequest{paramMap=");
        sb.append(this.LIZ);
        sb.append(", url='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", method='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", body='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", timeoutMs=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C19828412bH(String str) {
        this.LIZIZ = str;
    }
}
