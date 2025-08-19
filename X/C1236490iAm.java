package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236490iAm {

    @SerializedName("version")
    public final int LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("applog_performance_rate")
    public final int LIZJ;

    @SerializedName("slardar_performance_rate")
    public final int LIZLLL;

    @SerializedName("applog_rate")
    public final int LJ;

    @SerializedName("npth_rate")
    public final int LJFF;

    @SerializedName("trace_collect")
    public final boolean LJI;

    @SerializedName("launch_after")
    public final C353801Iv LJII;

    @SerializedName("risk_control")
    public Map<String, String> LJIIIIZZ;

    @SerializedName("arbiter_control")
    public Map<String, C1236580iAv> LJIIIZ;

    @SerializedName("probe_check")
    public final List<C471630IUs> LJIIJ;

    @SerializedName("seclink_check")
    public final C1236660iB3 LJIIJJI;

    @SerializedName("white_list")
    public final Map<String, List<String>> LJIIL;

    @SerializedName("uncaught_config")
    public final C1236610iAy LJIILIIL;

    @SerializedName("engine_type")
    public final int LJIILJJIL;

    @SerializedName("global_time_out")
    public final long LJIILL;

    @SerializedName("support_pending")
    public final boolean LJIILLIIL;

    @SerializedName("report_filter")
    public C1235930i9s LJIIZILJ;

    @SerializedName("ignore_launcher")
    public final boolean LJIJ;

    @SerializedName("strict_reconfirm")
    public boolean LJIJI;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, Integer.valueOf(this.LJIILJJIL), Long.valueOf(this.LJIILL), Boolean.valueOf(this.LJIILLIIL), this.LJIIZILJ, Boolean.valueOf(this.LJIJ), Boolean.valueOf(this.LJIJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236490iAm) {
            return CheckNpe.checkEqual(((C1236490iAm) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GatewaySettings:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final Map<String, C1236580iAv> LIZIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJIILJJIL;
    }

    public final long LJ() {
        return this.LJIILL;
    }

    public final boolean LJFF() {
        return this.LJIJ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LIZJ;
    }

    public final List<C471630IUs> LJIIJ() {
        return this.LJIIJ;
    }

    public final C1235930i9s LJIIJJI() {
        return this.LJIIZILJ;
    }

    public final Map<String, String> LJIIL() {
        return this.LJIIIIZZ;
    }

    public final C1236660iB3 LJIILIIL() {
        return this.LJIIJJI;
    }

    public final boolean LJIILJJIL() {
        return this.LJIJI;
    }

    public final boolean LJIILL() {
        return this.LJI;
    }

    public final C1236610iAy LJIILLIIL() {
        return this.LJIILIIL;
    }

    public final int LJIIZILJ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LJIJ() {
        return this.LJIIL;
    }

    public C1236490iAm() {
        this(0, false, 0, 0, 0, 0, true, new C353801Iv(true, new C353701Iu(false, 1000L)), MapsKt__MapsKt.mapOf(TuplesKt.to("900", "block"), TuplesKt.to("700", "reconfirm"), TuplesKt.to("500", "warning"), TuplesKt.to("300", "report"), TuplesKt.to("100", "safe"), TuplesKt.to("101", "safe")), MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), new C1236660iB3(false, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https", "http"}), 10L), MapsKt__MapsKt.emptyMap(), new C1236610iAy(LivePhotoEditExperiments.DEFAULT, LivePhotoEditExperiments.DEFAULT, 300), 1, 1000L, false, new C1235930i9s(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")), true, false);
    }

    public final void LJIJI(Map<String, C1236580iAv> map) {
        this.LJIIIZ = map;
    }

    public final void LJIJJ(C1235930i9s c1235930i9s) {
        this.LJIIZILJ = c1235930i9s;
    }

    public final void LJIJJLI(Map<String, String> map) {
        this.LJIIIIZZ = map;
    }

    public final void LJIL(boolean z) {
        this.LJIJI = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1236490iAm(int i, boolean z, int i2, int i3, int i4, int i5, boolean z2, C353801Iv c353801Iv, Map<String, String> map, Map<String, C1236580iAv> map2, List<C471630IUs> list, C1236660iB3 c1236660iB3, Map<String, ? extends List<String>> map3, C1236610iAy c1236610iAy, int i6, long j, boolean z3, C1235930i9s c1235930i9s, boolean z4, boolean z5) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = z2;
        this.LJII = c353801Iv;
        this.LJIIIIZZ = map;
        this.LJIIIZ = map2;
        this.LJIIJ = list;
        this.LJIIJJI = c1236660iB3;
        this.LJIIL = map3;
        this.LJIILIIL = c1236610iAy;
        this.LJIILJJIL = i6;
        this.LJIILL = j;
        this.LJIILLIIL = z3;
        this.LJIIZILJ = c1235930i9s;
        this.LJIJ = z4;
        this.LJIJI = z5;
    }
}
