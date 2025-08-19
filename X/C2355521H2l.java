package X;

import com.facebook.cache.common.CacheEvent;
import com.ss.android.image.TTCacheEventListener;

/* renamed from: X.1H2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355521H2l implements InterfaceC1894290zHk {
    @Override // X.InterfaceC1894290zHk
    public final void onCleared() {
        TTCacheEventListener.getInstance().onCleared();
    }

    @Override // X.InterfaceC1894290zHk
    public final void LIZ(Object obj) {
        if (obj instanceof CacheEvent) {
            TTCacheEventListener.getInstance().onMiss((CacheEvent) obj);
        }
    }

    @Override // X.InterfaceC1894290zHk
    public final void LIZIZ(Object obj) {
        if (obj instanceof CacheEvent) {
            TTCacheEventListener.getInstance().onWriteAttempt((CacheEvent) obj);
        }
    }

    @Override // X.InterfaceC1894290zHk
    public final void LIZJ(Object obj) {
        if (obj instanceof CacheEvent) {
            TTCacheEventListener.getInstance().onHit((CacheEvent) obj);
        }
    }

    @Override // X.InterfaceC1894290zHk
    public final void LIZLLL(Object obj) {
        if (obj instanceof CacheEvent) {
            TTCacheEventListener.getInstance().onEviction((CacheEvent) obj);
        }
    }

    @Override // X.InterfaceC1894290zHk
    public final void LJ(Object obj) {
        if (obj instanceof CacheEvent) {
            TTCacheEventListener.getInstance().onReadException((CacheEvent) obj);
        }
    }

    @Override // X.InterfaceC1894290zHk
    public final void LJFF(Object obj) {
        if (obj instanceof CacheEvent) {
            TTCacheEventListener.getInstance().onWriteSuccess((CacheEvent) obj);
        }
    }

    @Override // X.InterfaceC1894290zHk
    public final void LJI(Object obj) {
        if (obj instanceof CacheEvent) {
            TTCacheEventListener.getInstance().onWriteException((CacheEvent) obj);
        }
    }
}
