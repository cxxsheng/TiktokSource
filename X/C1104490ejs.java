package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ejs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104490ejs {
    public final String LIZ;
    public final Integer LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinShareTaskCacheData(bathId:");
        sb.append(this.LIZ);
        sb.append(",maxNotShareDays:");
        sb.append(this.LIZIZ);
        sb.append(",latelyMountShareCount:");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1104490ejs(int i, Integer num, String str) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = i;
    }
}
