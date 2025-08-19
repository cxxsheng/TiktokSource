package X;

import android.net.Uri;
import com.facebook.cache.common.CacheKey;
import java.util.Map;

/* renamed from: X.0z8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888500z8P implements CacheKey {
    public final CacheKey LIZ;
    public final Map<String, String> LIZIZ;

    @Override // com.facebook.cache.common.CacheKey
    public final String getUriString() {
        return this.LIZ.getUriString();
    }

    @Override // com.facebook.cache.common.CacheKey
    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    @Override // com.facebook.cache.common.CacheKey
    public final String toString() {
        return this.LIZ.toString();
    }

    @Override // com.facebook.cache.common.CacheKey
    public final boolean containsUri(Uri uri) {
        return this.LIZ.containsUri(uri);
    }

    @Override // com.facebook.cache.common.CacheKey
    public final boolean equals(Object obj) {
        return this.LIZ.equals(obj);
    }

    public C1888500z8P(CacheKey cacheKey, Map<String, String> map) {
        this.LIZ = cacheKey;
        this.LIZIZ = map;
    }
}
