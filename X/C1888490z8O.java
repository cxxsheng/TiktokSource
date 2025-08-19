package X;

import android.net.Uri;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Objects;

/* renamed from: X.0z8O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1888490z8O implements CacheKey {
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
        if (!(obj instanceof C1888490z8O)) {
            return false;
        }
        C1888490z8O c1888490z8O = (C1888490z8O) obj;
        if (this.LIZIZ == c1888490z8O.LIZIZ && this.LIZ.equals(c1888490z8O.LIZ)) {
            return true;
        }
        return false;
    }

    public C1888490z8O(CacheKey cacheKey, int i) {
        this.LIZ = cacheKey;
        this.LIZIZ = i;
    }
}
