package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13lF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20145013lF {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestLine{method='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", path='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", version='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20145013lF(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
