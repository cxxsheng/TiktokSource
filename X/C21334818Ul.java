package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.18Ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21334818Ul {
    public int LIZ;
    public String LIZIZ = "other";
    public int LIZJ;
    public long LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splash_ad_type=");
        sb.append(this.LIZ);
        sb.append(",exit_method=");
        sb.append(this.LIZIZ);
        sb.append(",is_hot_launch=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
