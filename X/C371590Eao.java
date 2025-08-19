package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Eao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371590Eao {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoricalChange(uptimeMillis=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append((Object) C0EYM.LJIIIZ(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C371590Eao(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = C0EYM.LIZIZ;
        this.LIZJ = j3;
    }
}
