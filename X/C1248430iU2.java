package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0iU2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248430iU2 {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("before_delay_interval")
    public final long LIZIZ;

    @SerializedName("after_delay_interval")
    public final long LIZJ;

    @SerializedName("allow_network_id_configs")
    public final List<C1248440iU3> LIZLLL;

    @SerializedName("allow_network_api_configs")
    public final List<C1248450iU4> LJ;

    @SerializedName("block_network_api_configs")
    public final List<C1248450iU4> LJFF;

    @SerializedName("allow_network_apm_configs")
    public final List<C1248460iU5> LJI;

    @SerializedName("block_network_apm_configs")
    public final List<C1248460iU5> LJII;

    @SerializedName("pair_cache_interval")
    public final long LJIIIIZZ;

    @SerializedName("cost_time_sample_rate")
    public final double LJIIIZ;

    @SerializedName("report_block_list")
    public final List<String> LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, Long.valueOf(this.LJIIIIZZ), Double.valueOf(this.LJIIIZ), this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248430iU2) {
            return CheckNpe.checkEqual(((C1248430iU2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetworkConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1248430iU2() {
        this(false, 0L, 0L, CollectionsKt__CollectionsJVMKt.listOf(new C1248440iU3(SetsKt__SetsKt.setOf((Object[]) new Integer[]{400401, 400402, 400500, 400501}), "before")), CollectionsKt__CollectionsJVMKt.listOf(new C1248450iU4(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.setOf((Object[]) new String[]{"/api/checkLogSensitiveWords/", "/service/2/app_log_test/", "/service/2/app_log/", "/monitor/collect/batch/", "/monitor/collect/c/logcollect", "/monitor/collect/c/exception", "/monitor/collect/c/code_coverage", "/tfe/api/request_combine/v1/", "/tiktok/v1/kids/settings/"}), "around")), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsJVMKt.listOf(new C1248460iU5(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.setOf((Object[]) new String[]{"pns_network", "api_all", "sky_eye_apm_log"}), "around")), CollectionsKt__CollectionsKt.emptyList(), 1000L, 1.0E-4d, CollectionsKt__CollectionsJVMKt.listOf("Cookie"));
    }

    public C1248430iU2(boolean z, long j, long j2, List<C1248440iU3> list, List<C1248450iU4> list2, List<C1248450iU4> list3, List<C1248460iU5> list4, List<C1248460iU5> list5, long j3, double d, List<String> list6) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = list4;
        this.LJII = list5;
        this.LJIIIIZZ = j3;
        this.LJIIIZ = d;
        this.LJIIJ = list6;
    }
}
