package X;

import android.net.Uri;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Objects;

/* renamed from: X.0z8N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1888480z8N implements CacheKey {
    public final CacheKey LIZ;
    public final int LIZIZ;

    @Override // com.facebook.cache.common.CacheKey
    public String getUriString() {
        return null;
    }

    @Override // com.facebook.cache.common.CacheKey
    public int hashCode() {
        return (this.LIZ.hashCode() * 1013) + this.LIZIZ;
    }

    @Override // com.facebook.cache.common.CacheKey
    public String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("imageCacheKey", this.LIZ);
        stringHelper.add("frameIndex", this.LIZIZ);
        return stringHelper.toString();
    }

    @Override // com.facebook.cache.common.CacheKey
    public boolean containsUri(Uri uri) {
        return this.LIZ.containsUri(uri);
    }

    @Override // com.facebook.cache.common.CacheKey
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1888480z8N)) {
            return false;
        }
        C1888480z8N c1888480z8N = (C1888480z8N) obj;
        if (this.LIZIZ == c1888480z8N.LIZIZ && this.LIZ.equals(c1888480z8N.LIZ)) {
            return true;
        }
        return false;
    }

    public C1888480z8N(CacheKey cacheKey, int i) {
        this.LIZ = cacheKey;
        this.LIZIZ = i;
    }
}
