package X;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.image.CloseableImage;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: X.0z9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1889290z9g {
    public final CountingMemoryCache<CacheKey, CloseableImage> LIZ;
    public final CacheKey mImageCacheKey;
    public final LinkedHashSet<CacheKey> LIZJ = new LinkedHashSet<>();
    public final C1889410z9s LIZIZ = new C1889410z9s(this);

    public CloseableReference<CloseableImage> getForReuse() {
        CacheKey next;
        CloseableReference<CloseableImage> closeableReferenceReuse;
        do {
            synchronized (this) {
                Iterator<CacheKey> it = this.LIZJ.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    it.remove();
                } else {
                    next = null;
                }
            }
            if (next == null) {
                return null;
            }
            closeableReferenceReuse = this.LIZ.reuse(next);
        } while (closeableReferenceReuse == null);
        return closeableReferenceReuse;
    }

    public void clear(final int i) {
        if (i == -1) {
            return;
        }
        this.LIZ.removeAllForExclusive(new InterfaceC1885200z35<CacheKey>() { // from class: X.0z8Q
            @Override // X.InterfaceC1885200z35
            public boolean apply(CacheKey cacheKey) {
                if (new C1888490z8O(this.LIZIZ.mImageCacheKey, i).equals(cacheKey)) {
                    return true;
                }
                return false;
            }
        });
    }

    public boolean contains(int i) {
        return this.LIZ.contains((CountingMemoryCache<CacheKey, CloseableImage>) new C1888490z8O(this.mImageCacheKey, i));
    }

    public CloseableReference<CloseableImage> get(int i) {
        return this.LIZ.get(new C1888490z8O(this.mImageCacheKey, i));
    }

    public CloseableReference<CloseableImage> cache(int i, CloseableReference<CloseableImage> closeableReference) {
        return this.LIZ.cache(new C1888490z8O(this.mImageCacheKey, i), closeableReference, this.LIZIZ);
    }

    public C1889290z9g(CacheKey cacheKey, CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache) {
        this.mImageCacheKey = cacheKey;
        this.LIZ = countingMemoryCache;
    }

    public synchronized void onReusabilityChange(CacheKey cacheKey, boolean z) {
        if (z) {
            this.LIZJ.add(cacheKey);
        } else {
            this.LIZJ.remove(cacheKey);
        }
    }
}
