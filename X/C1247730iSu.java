package X;

import com.bytedance.helios.api.config.ApiSampleRateConfig;
import com.bytedance.helios.api.config.DefaultSampleRateConfig;
import com.bytedance.helios.api.config.ResourceSampleRateConfig;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247730iSu {

    @SerializedName("enable_monitor")
    public final boolean LIZ;

    @SerializedName("app_ops_config")
    public final double LIZIZ;

    @SerializedName("auto_start_config")
    public final double LIZJ;

    @SerializedName("app_exit_config")
    public final double LIZLLL;

    @SerializedName("exception_config")
    public final double LJ;

    @SerializedName("exception_alog_config")
    public final double LJFF;

    @SerializedName("strict_mode_config")
    public final double LJI;

    @SerializedName("local_apm_config")
    public final double LJII;

    @SerializedName("default_low_priority_config")
    public final DefaultSampleRateConfig LJIIIIZZ;

    @SerializedName("resource_medium_priority_configs")
    public final List<ResourceSampleRateConfig> LJIIIZ;

    @SerializedName("api_high_priority_configs")
    public final List<ApiSampleRateConfig> LJIIJ;

    public final Object[] LJIIIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Double.valueOf(this.LJFF), Double.valueOf(this.LJI), Double.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1247730iSu) {
            return CheckNpe.checkEqual(((C1247730iSu) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SampleRateConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIZ());
    }

    public final List<ApiSampleRateConfig> LIZ() {
        return this.LJIIJ;
    }

    public final double LIZIZ() {
        return this.LIZLLL;
    }

    public final double LIZJ() {
        return this.LIZIZ;
    }

    public final double LIZLLL() {
        return this.LIZJ;
    }

    public final DefaultSampleRateConfig LJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final double LJI() {
        return this.LJFF;
    }

    public final double LJII() {
        return this.LJ;
    }

    public final double LJIIIIZZ() {
        return this.LJII;
    }

    public final List<ResourceSampleRateConfig> LJIIJ() {
        return this.LJIIIZ;
    }

    public final double LJIIJJI() {
        return this.LJI;
    }

    public C1247730iSu() {
        this(true, 1.0E-5d, 1.0E-4d, 1.0E-4d, 0.1d, 0.1d, 0.1d, 1.0E-4d, new DefaultSampleRateConfig(0.0d, 0.01d, 1.0d, 1.0d, 0.0d), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1247730iSu(boolean z, double d, double d2, double d3, double d4, double d5, double d6, double d7, DefaultSampleRateConfig defaultSampleRateConfig, List<ResourceSampleRateConfig> list, List<ApiSampleRateConfig> list2) {
        this.LIZ = z;
        this.LIZIZ = d;
        this.LIZJ = d2;
        this.LIZLLL = d3;
        this.LJ = d4;
        this.LJFF = d5;
        this.LJI = d6;
        this.LJII = d7;
        this.LJIIIIZZ = defaultSampleRateConfig;
        this.LJIIIZ = list;
        this.LJIIJ = list2;
    }
}
