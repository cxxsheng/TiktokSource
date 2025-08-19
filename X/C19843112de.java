package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19843112de {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoHttpHeaderInfo{key='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mime='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", contentLength=");
        sb.append(this.LIZJ);
        sb.append(", flag=");
        sb.append(this.LIZLLL);
        sb.append(", extra='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C19843112de(String str, String str2, int i, int i2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str3;
    }
}
