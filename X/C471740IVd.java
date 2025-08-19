package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471740IVd {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CleanExpiredTime(expiredTime=");
        sb.append(this.LIZ);
        sb.append(", lastCleanTime=");
        sb.append(this.LIZIZ);
        sb.append(", cleanSize=");
        sb.append(this.LIZJ);
        sb.append(", nextCleanInterval=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C471740IVd(long j, long j2, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
    }
}
