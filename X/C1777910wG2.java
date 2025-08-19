package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;

/* renamed from: X.0wG2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1777910wG2 implements CacheKey {
    public final String LIZ;

    @Override // com.facebook.cache.common.CacheKey
    public final String getUriString() {
        return this.LIZ;
    }

    @Override // com.facebook.cache.common.CacheKey
    public final String toString() {
        return this.LIZ;
    }

    @Override // com.facebook.cache.common.CacheKey
    public final int hashCode() {
        String str = this.LIZ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.facebook.cache.common.CacheKey
    public final boolean containsUri(Uri uri) {
        return uri.toString().startsWith(this.LIZ);
    }

    public C1777910wG2(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anim://");
        sb.append(i);
        this.LIZ = StringBuilderCache.release(sb);
    }

    @Override // com.facebook.cache.common.CacheKey
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1777910wG2.class != obj.getClass()) {
            return false;
        }
        String str = this.LIZ;
        String str2 = ((C1777910wG2) obj).LIZ;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }
}
