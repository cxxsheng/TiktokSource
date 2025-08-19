package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0JAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491900JAr {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FavoriteGuideModel{type='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", content='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", position='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C491900JAr(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
