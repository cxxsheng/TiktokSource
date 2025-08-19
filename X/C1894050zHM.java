package X;

import com.facebook.cache.common.CacheEvent;
import com.facebook.cache.common.CacheEventListener;
import com.facebook.cache.common.CacheKey;
import java.io.IOException;

/* renamed from: X.0zHM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894050zHM implements CacheEvent {
    public static final Object LJIIIIZZ = new Object();
    public static C1894050zHM LJIIIZ;
    public static int LJIIJ;
    public CacheKey LIZ;
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public IOException LJFF;
    public CacheEventListener.EvictionReason LJI;
    public C1894050zHM LJII;

    @Override // com.facebook.cache.common.CacheEvent
    public final long getCacheLimit() {
        return this.LIZLLL;
    }

    @Override // com.facebook.cache.common.CacheEvent
    public final long getCacheSize() {
        return this.LJ;
    }

    @Override // com.facebook.cache.common.CacheEvent
    public final CacheEventListener.EvictionReason getEvictionReason() {
        return this.LJI;
    }

    @Override // com.facebook.cache.common.CacheEvent
    public final IOException getException() {
        return this.LJFF;
    }

    @Override // com.facebook.cache.common.CacheEvent
    public final long getItemSize() {
        return this.LIZJ;
    }

    @Override // com.facebook.cache.common.CacheEvent
    public final String getResourceId() {
        return this.LIZIZ;
    }

    @Override // com.facebook.cache.common.CacheEvent
    public final CacheKey getCacheKey() {
        CacheKey cacheKey = this.LIZ;
        if (cacheKey instanceof C1888500z8P) {
            return ((C1888500z8P) cacheKey).LIZ;
        }
        return cacheKey;
    }

    public static C1894050zHM LIZ() {
        synchronized (LJIIIIZZ) {
            C1894050zHM c1894050zHM = LJIIIZ;
            if (c1894050zHM != null) {
                LJIIIZ = c1894050zHM.LJII;
                c1894050zHM.LJII = null;
                LJIIJ--;
                return c1894050zHM;
            }
            return new C1894050zHM();
        }
    }

    public final void LIZIZ() {
        synchronized (LJIIIIZZ) {
            int i = LJIIJ;
            if (i < 5) {
                this.LIZ = null;
                this.LIZIZ = null;
                this.LIZJ = 0L;
                this.LIZLLL = 0L;
                this.LJ = 0L;
                this.LJFF = null;
                this.LJI = null;
                LJIIJ = i + 1;
                C1894050zHM c1894050zHM = LJIIIZ;
                if (c1894050zHM != null) {
                    this.LJII = c1894050zHM;
                }
                LJIIIZ = this;
            }
        }
    }
}
