package X;

import android.graphics.Bitmap;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13vL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20207613vL {
    public static final /* synthetic */ int LJIILLIIL = 0;

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("cover_preload_count")
    public final int LIZIZ;

    @SerializedName("video_preload_count")
    public final int LIZJ;

    @SerializedName("video_preload_with_history")
    public final boolean LIZLLL;

    @SerializedName("video_preload_size")
    public final long LJ;

    @SerializedName("use_dynamic_size")
    public final boolean LJFF;

    @SerializedName("preload_scene")
    public final int LJI;

    @SerializedName("preload_delay")
    public final long LJII;

    @SerializedName("cancel_on_scroll")
    public final boolean LJIIIIZZ;

    @SerializedName("smart_preload_config")
    public final C1919400zwF LJIIIZ;

    @SerializedName("preloadAllCardVideo")
    public final boolean LJIIJ;

    @SerializedName("video_preload_size_by_scroll")
    public final long LJIIJJI;

    @SerializedName("cover_cache_preload_config")
    public final C1918790zvG LJIIL;

    @SerializedName("preload_collection_opt")
    public final boolean LJIILIIL;

    @SerializedName("preload_bitmap_config")
    public final Bitmap.Config LJIILJJIL;

    @SerializedName("use_prefetch_cache")
    public final boolean LJIILL;

    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final C1918790zvG LIZIZ() {
        return this.LJIIL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJIIJ;
    }

    public final Bitmap.Config LJFF() {
        return this.LJIILJJIL;
    }

    public final boolean LJI() {
        return this.LJIILIIL;
    }

    public final long LJII() {
        return this.LJII;
    }

    public final int LJIIIIZZ() {
        return this.LJI;
    }

    public final C1919400zwF LJIIIZ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIJ() {
        return this.LJFF;
    }

    public final boolean LJIIJJI() {
        return this.LJIILL;
    }

    public final int LJIIL() {
        return this.LIZJ;
    }

    public final long LJIILIIL() {
        return this.LJ;
    }

    public final long LJIILJJIL() {
        return this.LJIIJJI;
    }

    public final boolean LJIILL() {
        return this.LIZLLL;
    }

    public C20207613vL() {
        this(false, 0, 0, false, 800L, false, 0, 0L, false, new C1919400zwF(false, "", 0, 0, 0.0f), false, 800L, new C1918790zvG(null, null), true, null, false);
    }

    public C20207613vL(boolean z, int i, int i2, boolean z2, long j, boolean z3, int i3, long j2, boolean z4, C1919400zwF smartPreloadConfig, boolean z5, long j3, C1918790zvG coverCachePreloadConfig, boolean z6, Bitmap.Config config, boolean z7) {
        Intrinsics.checkNotNullParameter(smartPreloadConfig, "smartPreloadConfig");
        Intrinsics.checkNotNullParameter(coverCachePreloadConfig, "coverCachePreloadConfig");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z2;
        this.LJ = j;
        this.LJFF = z3;
        this.LJI = i3;
        this.LJII = j2;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = smartPreloadConfig;
        this.LJIIJ = z5;
        this.LJIIJJI = j3;
        this.LJIIL = coverCachePreloadConfig;
        this.LJIILIIL = z6;
        this.LJIILJJIL = config;
        this.LJIILL = z7;
    }
}
