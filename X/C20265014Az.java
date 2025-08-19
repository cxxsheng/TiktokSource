package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.player.queue.CacheReason;
import com.ss.android.ugc.aweme.player.queue.MediaQuality;
import com.ss.android.ugc.aweme.player.queue.PreloadType;
import com.ss.ttvideoengine.DataLoaderHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20265014Az {
    /* JADX WARN: Type inference failed for: r6v0, types: [X.14B0] */
    public static C14B0 LIZ(DataLoaderHelper.DataLoaderCacheInfo dataLoaderCacheInfo, final double d, final Quality quality, final Quality quality2) {
        final PreloadType preloadType;
        final long j;
        final long j2;
        final MediaQuality selectQuality = MediaQuality.AUDIO_DEFAULT;
        final CacheReason reason = CacheReason.CACHE_LUNA_BASIC;
        Intrinsics.checkNotNullParameter(selectQuality, "selectQuality");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (dataLoaderCacheInfo != null && dataLoaderCacheInfo.mMediaSize > 0 && (dataLoaderCacheInfo == null || dataLoaderCacheInfo.mCacheSizeFromZero >= dataLoaderCacheInfo.mMediaSize)) {
            preloadType = PreloadType.FULL_PRELOADED;
        } else {
            preloadType = PreloadType.FRAGMENT_PRELOADED;
        }
        if (dataLoaderCacheInfo != null) {
            j = dataLoaderCacheInfo.mCacheSizeFromZero;
            j2 = dataLoaderCacheInfo.mMediaSize;
        } else {
            j = 0;
            j2 = 0;
        }
        return new InterfaceC2195631Api(selectQuality, selectQuality, j, j2, preloadType, reason, d, quality, quality2) { // from class: X.14B0
            public static final /* synthetic */ int LJIIJJI = 0;
            public final String LIZ;
            public final MediaQuality LIZIZ;
            public final MediaQuality LIZJ;
            public final long LIZLLL;
            public final long LJ;
            public final PreloadType LJFF;
            public final CacheReason LJI;
            public final double LJII;
            public final String LJIIIIZZ;
            public final Quality LJIIIZ;
            public final Quality LJIIJ;

            static {
                new C20265014Az();
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C14B0)) {
                    return false;
                }
                C14B0 c14b0 = (C14B0) obj;
                return Intrinsics.areEqual(this.LIZ, c14b0.LIZ) && this.LIZIZ == c14b0.LIZIZ && this.LIZJ == c14b0.LIZJ && this.LIZLLL == c14b0.LIZLLL && this.LJ == c14b0.LJ && this.LJFF == c14b0.LJFF && this.LJI == c14b0.LJI && Double.compare(this.LJII, c14b0.LJII) == 0 && Intrinsics.areEqual(this.LJIIIIZZ, c14b0.LJIIIIZZ) && this.LJIIIZ == c14b0.LJIIIZ && this.LJIIJ == c14b0.LJIIJ;
            }

            public final int hashCode() {
                int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
                long j3 = this.LIZLLL;
                int i = (iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31;
                long j4 = this.LJ;
                int iHashCode2 = (((((i + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
                long jDoubleToLongBits = Double.doubleToLongBits(this.LJII);
                int iHashCode3 = (((iHashCode2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.LJIIIIZZ.hashCode()) * 31;
                Quality quality3 = this.LJIIIZ;
                int iHashCode4 = (iHashCode3 + (quality3 == null ? 0 : quality3.hashCode())) * 31;
                Quality quality4 = this.LJIIJ;
                return iHashCode4 + (quality4 != null ? quality4.hashCode() : 0);
            }

            public final String toString() {
                return "LunaPreloadedModel(key=" + this.LIZ + ", selectQuality=" + this.LIZIZ + ", cacheQuality=" + this.LIZJ + ", cacheSize=" + this.LIZLLL + ", totalSize=" + this.LJ + ", type=" + this.LJFF + ", reason=" + this.LJI + ", speed=" + this.LJII + ", filePath=" + this.LJIIIIZZ + ", lunaCacheQuality=" + this.LJIIIZ + ", lunaSelectQuality=" + this.LJIIJ + ')';
            }

            @Override // X.InterfaceC2195631Api
            public final MediaQuality LIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC2195631Api
            public final long getCacheSize() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC2195631Api
            public final String getKey() {
                return this.LIZ;
            }

            @Override // X.InterfaceC2195631Api
            public final CacheReason getReason() {
                return this.LJI;
            }

            {
                Intrinsics.checkNotNullParameter(selectQuality, "selectQuality");
                Intrinsics.checkNotNullParameter(selectQuality, "cacheQuality");
                Intrinsics.checkNotNullParameter(preloadType, "type");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ = "";
                this.LIZIZ = selectQuality;
                this.LIZJ = selectQuality;
                this.LIZLLL = j;
                this.LJ = j2;
                this.LJFF = preloadType;
                this.LJI = reason;
                this.LJII = d;
                this.LJIIIIZZ = "";
                this.LJIIIZ = quality;
                this.LJIIJ = quality2;
            }
        };
    }
}
