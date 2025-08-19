package X;

import android.graphics.Bitmap;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.references.CloseableReference;

/* renamed from: X.0z9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889270z9e {
    public final CacheKey LIZ;
    public final C1889260z9d<CacheKey, Bitmap> LIZIZ;

    public void clear() {
        this.LIZIZ.clearForCacheKey(this.LIZ);
    }

    public CloseableReference<Bitmap> get(int i) {
        return this.LIZIZ.get(new C1888480z8N(this.LIZ, i));
    }

    public boolean contains(int i) {
        return CloseableReference.isValid(this.LIZIZ.get(new C1888480z8N(this.LIZ, i)));
    }

    public C1889270z9e(CacheKey cacheKey, C1889260z9d<CacheKey, Bitmap> c1889260z9d) {
        this.LIZ = cacheKey;
        this.LIZIZ = c1889260z9d;
    }

    public CloseableReference<Bitmap> cache(int i, CloseableReference<Bitmap> closeableReference) {
        if (CloseableReference.isValid(closeableReference)) {
            CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReference);
            this.LIZIZ.cache(new C1888480z8N(this.LIZ, i), closeableReferenceCloneOrNull);
            return closeableReferenceCloneOrNull;
        }
        return null;
    }
}
