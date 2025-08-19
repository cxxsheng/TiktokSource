package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.11HO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HO {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SourceInfo{url='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", length=");
        sb.append(this.LIZIZ);
        sb.append(", mime='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C11HO(String str, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
    }
}
