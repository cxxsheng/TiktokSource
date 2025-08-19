package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1IF7, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IF7 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokenShareInfo{mTitle='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mDescription='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", mTips='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", mImageUrl='");
        sb.append((String) null);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
