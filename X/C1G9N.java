package X;

import com.ss.android.ugc.aweme.app.SharePrefCacheItem;

/* renamed from: X.1G9N, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1G9N implements InterfaceC1293410jea {
    public final long LIZ;
    public final int LIZIZ;

    public abstract SharePrefCacheItem<Long> LIZIZ();

    public abstract SharePrefCacheItem<Integer> LIZJ();

    public final boolean LIZ(long j) {
        if (j - LIZIZ().getCache().longValue() > this.LIZ * 1000 && LIZJ().getCache().intValue() < this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(long j) {
        LIZIZ().LIZLLL(Long.valueOf(j), false);
        LIZJ().LIZLLL(Integer.valueOf(LIZJ().getCache().intValue() + 1), false);
    }

    public C1G9N(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
