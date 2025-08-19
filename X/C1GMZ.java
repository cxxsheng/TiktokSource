package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMZ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("keep_count")
    public final int LIZIZ;

    @SerializedName("quality_check")
    public final C2369809Af LIZJ;

    @SerializedName("enable_pre_load_more")
    public final boolean LIZLLL;

    @SerializedName("need_replace_cache")
    public final boolean LJ;

    @SerializedName("cache_reverse_order")
    public final boolean LJFF;

    @SerializedName("cache_invalid_duration_ms")
    public final long LJI;

    @SerializedName("video_preload_config")
    public final C2342408zr LJII;

    public C1GMZ() {
        this(false, 0, null, false, false, false, 0L, null, 255, null);
    }

    public C1GMZ(boolean z) {
        this(z, 0, null, false, false, false, 0L, null, 254, null);
    }

    public C1GMZ(boolean z, int i) {
        this(z, i, null, false, false, false, 0L, null, 252, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1GMZ(boolean z, int i, C2369809Af qualityCheck) {
        this(z, i, qualityCheck, false, false, false, 0L, null, 248, null);
        Intrinsics.checkNotNullParameter(qualityCheck, "qualityCheck");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1GMZ(boolean z, int i, C2369809Af qualityCheck, boolean z2) {
        this(z, i, qualityCheck, z2, false, false, 0L, null, ReportExperiment.MASK_REPORT, null);
        Intrinsics.checkNotNullParameter(qualityCheck, "qualityCheck");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1GMZ(boolean z, int i, C2369809Af qualityCheck, boolean z2, boolean z3) {
        this(z, i, qualityCheck, z2, z3, false, 0L, null, 224, null);
        Intrinsics.checkNotNullParameter(qualityCheck, "qualityCheck");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1GMZ(boolean z, int i, C2369809Af qualityCheck, boolean z2, boolean z3, boolean z4) {
        this(z, i, qualityCheck, z2, z3, z4, 0L, null, 192, null);
        Intrinsics.checkNotNullParameter(qualityCheck, "qualityCheck");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1GMZ(boolean z, int i, C2369809Af qualityCheck, boolean z2, boolean z3, boolean z4, long j) {
        this(z, i, qualityCheck, z2, z3, z4, j, null, 128, null);
        Intrinsics.checkNotNullParameter(qualityCheck, "qualityCheck");
    }

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Long.valueOf(this.LJI), this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1GMZ) {
            return CheckNpe.checkEqual(((C1GMZ) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeFeedCacheConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final C2369809Af LJII() {
        return this.LIZJ;
    }

    public final C2342408zr LJIIIIZZ() {
        return this.LJII;
    }

    public C1GMZ(boolean z, int i, C2369809Af qualityCheck, boolean z2, boolean z3, boolean z4, long j, C2342408zr videoPreloadConfig) {
        Intrinsics.checkNotNullParameter(qualityCheck, "qualityCheck");
        Intrinsics.checkNotNullParameter(videoPreloadConfig, "videoPreloadConfig");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = qualityCheck;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = j;
        this.LJII = videoPreloadConfig;
    }

    public C1GMZ(boolean z, int i, C2369809Af c2369809Af, boolean z2, boolean z3, boolean z4, long j, C2342408zr c2342408zr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 5 : i, (i2 & 4) != 0 ? new C2369809Af(false, 1000, LivePhotoEditExperiments.DEFAULT) : c2369809Af, (i2 & 8) == 0 ? z2 : false, (i2 & 16) != 0 ? true : z3, (i2 & 32) == 0 ? z4 : true, (i2 & 64) != 0 ? 172800000L : j, (i2 & 128) != 0 ? new C2342408zr(false, 524288L) : c2342408zr);
    }

    public final long LIZ() {
        long j = this.LJI;
        if (j <= 0) {
            return 172800000L;
        }
        return j;
    }
}
