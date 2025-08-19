package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13lR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20146213lR {
    public final String LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpHeader{name='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", value='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20146213lR(String str, String str2) {
        String strTrim = str.trim();
        String strTrim2 = str2.trim();
        if (strTrim.length() != 0 && strTrim2.length() != 0) {
            this.LIZ = strTrim;
            this.LIZIZ = strTrim2;
            return;
        }
        throw new IllegalArgumentException("name and value can't be empty");
    }
}
