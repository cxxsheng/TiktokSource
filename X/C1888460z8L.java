package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.imagepipeline.cache.BitmapCacheUtil;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;

/* renamed from: X.0z8L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888460z8L implements CacheKey {
    public final String LIZ;
    public final ResizeOptions LIZIZ;
    public final RotationOptions LIZJ;
    public final ImageDecodeOptions LIZLLL;
    public final CacheKey LJ;
    public final String LJFF;
    public final int LJI;
    public final Object LJII;

    public ResizeOptions getResizeOptions() {
        return this.LIZIZ;
    }

    @Override // com.facebook.cache.common.CacheKey
    public String getUriString() {
        return this.LIZ;
    }

    @Override // com.facebook.cache.common.CacheKey
    public int hashCode() {
        if (C1888470z8M.isOptReuseBitmapCache()) {
            return C1888410z8G.LIZ(Integer.valueOf(this.LJI), this.LIZIZ);
        }
        return this.LJI;
    }

    @Override // com.facebook.cache.common.CacheKey
    public String toString() {
        Object optKeyString;
        Object optKeyString2;
        if (C1888470z8M.isOptReuseBitmapCache()) {
            Object[] objArr = new Object[7];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("_uri_end");
            objArr[0] = StringBuilderCache.release(sb);
            objArr[1] = this.LIZJ;
            if (C1889150z9S.isOptBitmapCacheKey()) {
                optKeyString2 = this.LIZLLL.toOptKeyString();
            } else {
                optKeyString2 = this.LIZLLL;
            }
            objArr[2] = optKeyString2;
            objArr[3] = this.LJ;
            objArr[4] = this.LJFF;
            objArr[5] = Integer.valueOf(this.LJI);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resizeOption:");
            sb2.append(this.LIZIZ);
            objArr[6] = StringBuilderCache.release(sb2);
            return String.format(null, "%s_%s_%s_%s_%s_%d_%s", objArr);
        }
        Object[] objArr2 = new Object[7];
        objArr2[0] = this.LIZ;
        objArr2[1] = this.LIZIZ;
        objArr2[2] = this.LIZJ;
        if (C1889150z9S.isOptBitmapCacheKey()) {
            optKeyString = this.LIZLLL.toOptKeyString();
        } else {
            optKeyString = this.LIZLLL;
        }
        objArr2[3] = optKeyString;
        objArr2[4] = this.LJ;
        objArr2[5] = this.LJFF;
        objArr2[6] = Integer.valueOf(this.LJI);
        return String.format(null, "%s_%s_%s_%s_%s_%s_%d", objArr2);
    }

    @Override // com.facebook.cache.common.CacheKey
    public boolean containsUri(Uri uri) {
        return getUriString().contains(uri.toString());
    }

    public static CacheKey getReuseOptCacheKey(CacheKey cacheKey) {
        ResizeOptions optReuseResizeOption = BitmapCacheUtil.getOptReuseResizeOption(cacheKey);
        if ((cacheKey instanceof C1888460z8L) && optReuseResizeOption != null) {
            C1888460z8L c1888460z8L = (C1888460z8L) cacheKey;
            return new C1888460z8L(c1888460z8L.LIZ, optReuseResizeOption, c1888460z8L.LIZJ, c1888460z8L.LIZLLL, c1888460z8L.LJ, c1888460z8L.LJFF, c1888460z8L.LJII);
        }
        return cacheKey;
    }

    @Override // com.facebook.cache.common.CacheKey
    public boolean equals(Object obj) {
        if (!(obj instanceof C1888460z8L)) {
            return false;
        }
        C1888460z8L c1888460z8L = (C1888460z8L) obj;
        if (this.LJI == c1888460z8L.LJI && this.LIZ.equals(c1888460z8L.LIZ) && Objects.equal(this.LIZIZ, c1888460z8L.LIZIZ) && Objects.equal(this.LIZJ, c1888460z8L.LIZJ) && C1889150z9S.isOptBitmapCacheKey()) {
            return Objects.equal(this.LIZLLL.toOptKeyString(), c1888460z8L.LIZLLL.toOptKeyString());
        }
        if (!Objects.equal(this.LIZLLL, c1888460z8L.LIZLLL) || !Objects.equal(this.LJ, c1888460z8L.LJ) || !Objects.equal(this.LJFF, c1888460z8L.LJFF)) {
            return false;
        }
        return true;
    }

    public C1888460z8L(String str, ResizeOptions resizeOptions, RotationOptions rotationOptions, ImageDecodeOptions imageDecodeOptions, CacheKey cacheKey, String str2, Object obj) {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        Preconditions.checkNotNull(str);
        this.LIZ = str;
        this.LIZIZ = resizeOptions;
        this.LIZJ = rotationOptions;
        this.LIZLLL = imageDecodeOptions;
        this.LJ = cacheKey;
        this.LJFF = str2;
        Integer numValueOf = Integer.valueOf(str.hashCode());
        if (resizeOptions != null && !C1888470z8M.isOptReuseBitmapCache()) {
            iHashCode = resizeOptions.hashCode();
        } else {
            iHashCode = 0;
        }
        Integer numValueOf2 = Integer.valueOf(iHashCode);
        if (rotationOptions != null) {
            iHashCode2 = rotationOptions.hashCode();
        } else {
            iHashCode2 = 0;
        }
        Integer numValueOf3 = Integer.valueOf(iHashCode2);
        String optKeyString = C1889150z9S.isOptBitmapCacheKey() ? imageDecodeOptions.toOptKeyString() : imageDecodeOptions;
        if (numValueOf == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = numValueOf.hashCode();
        }
        if (numValueOf2 == null) {
            iHashCode4 = 0;
        } else {
            iHashCode4 = numValueOf2.hashCode();
        }
        if (numValueOf3 == null) {
            iHashCode5 = 0;
        } else {
            iHashCode5 = numValueOf3.hashCode();
        }
        if (optKeyString == null) {
            iHashCode6 = 0;
        } else {
            iHashCode6 = optKeyString.hashCode();
        }
        if (cacheKey == null) {
            iHashCode7 = 0;
        } else {
            iHashCode7 = cacheKey.hashCode();
        }
        this.LJI = ((((((((((iHashCode3 + 31) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + (str2 != null ? str2.hashCode() : 0);
        this.LJII = obj;
        RealtimeSinceBootClock.get().now();
    }
}
