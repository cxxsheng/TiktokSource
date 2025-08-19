package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19641811mH {

    @SerializedName("opt_lynx_preload_version_check")
    public final boolean LIZ;

    @SerializedName("opt_render_order")
    public final boolean LIZIZ;

    @SerializedName("opt_lynx_pre_create_time")
    public final long LIZJ;

    @SerializedName("opt_lynx_pre_create_url")
    public final String LIZLLL;

    @SerializedName("opt_cloud_game_init_time")
    public final long LJ;

    @SerializedName("opt_lynx_subscribe_download")
    public final boolean LJFF;

    @SerializedName("opt_download_status_cache_enable")
    public final boolean LJI;

    @SerializedName("opt_lynx_predecode_enable")
    public final boolean LJII;

    @SerializedName("opt_lynx_code_cache_enable")
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19641811mH)) {
            return false;
        }
        C19641811mH c19641811mH = (C19641811mH) obj;
        return this.LIZ == c19641811mH.LIZ && this.LIZIZ == c19641811mH.LIZIZ && this.LIZJ == c19641811mH.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19641811mH.LIZLLL) && this.LJ == c19641811mH.LJ && this.LJFF == c19641811mH.LJFF && this.LJI == c19641811mH.LJI && this.LJII == c19641811mH.LJII && this.LJIIIIZZ == c19641811mH.LJIIIIZZ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        int i2 = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i3 = (((i + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.LJ;
        return ((((((((((i3 + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailPerformanceOptConfig(optLynxPreLoadVersionCheck=");
        sb.append(this.LIZ);
        sb.append(", optRenderOrder=");
        sb.append(this.LIZIZ);
        sb.append(", optLynxPreCreateTime=");
        sb.append(this.LIZJ);
        sb.append(", optLynxPreCreateUrl=");
        sb.append(this.LIZLLL);
        sb.append(", optCloudGameInitTime=");
        sb.append(this.LJ);
        sb.append(", optLynxSubscribeDownload=");
        sb.append(this.LJFF);
        sb.append(", optDownloadStatusCacheEnable=");
        sb.append(this.LJI);
        sb.append(", optLynxPredecodeEnable=");
        sb.append(this.LJII);
        sb.append(", optLynxCodeCacheEnable=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LJII;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZIZ;
    }

    public C19641811mH() {
        this(false, false, 0L, "", 0L, false, false, false, false);
    }

    public C19641811mH(boolean z, boolean z2, long j, String str, long j2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = str;
        this.LJ = j2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = z6;
    }
}
