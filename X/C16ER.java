package X;

import com.ss.android.ugc.aweme.app.SharePrefCacheItem;

/* renamed from: X.16ER, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ER implements InterfaceC1238860iEb<Object> {
    public final SharePrefCacheItem<Object> LIZ;
    public final /* synthetic */ SharePrefCacheItem<Object> LIZIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    public final Object LJIILIIL() {
        return this.LIZIZ.getCache();
    }

    public C16ER(SharePrefCacheItem<Object> sharePrefCacheItem) {
        this.LIZIZ = sharePrefCacheItem;
        this.LIZ = sharePrefCacheItem;
    }

    public final void LJIILLIIL(Object obj) {
        this.LIZIZ.LIZLLL(obj, false);
    }
}
