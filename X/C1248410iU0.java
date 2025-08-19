package X;

import com.bytedance.helios.api.config.AnchorInfoModel;
import com.bytedance.helios.api.config.ApiStatistics;
import com.bytedance.helios.api.config.DefaultSampleRateConfig;
import com.bytedance.helios.api.config.RuleInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248410iU0 {

    @SerializedName("version")
    public final String LIZ;

    @SerializedName("enabled")
    public final boolean LIZIZ;

    @SerializedName("alog_enabled")
    public final boolean LIZJ;

    @SerializedName("permission_check")
    public final boolean LIZLLL;

    @SerializedName("permission_check_report")
    public final boolean LJ;

    @SerializedName("alog_duration")
    public final long LJFF;

    @SerializedName("alog_level")
    public int LJI;

    @SerializedName("optimize_timon")
    public boolean LJII;

    @SerializedName("api_time_out_duration")
    public final long LJIIIIZZ;

    @SerializedName("anchor_configs")
    public final List<AnchorInfoModel> LJIIIZ;

    @SerializedName("test_env_channels")
    public final List<String> LJIIJ;

    @SerializedName("rule_info_list")
    public final List<RuleInfo> LJIIJJI;

    @SerializedName("frequency_configs")
    public final List<C1246810iRQ> LJIIL;

    @SerializedName("interested_appops")
    public final List<String> LJIILIIL;

    @SerializedName("sample_rate_config")
    public final C1247730iSu LJIILJJIL;

    @SerializedName("background_freeze_duration")
    public final long LJIILL;

    @SerializedName("api_config")
    public final C1247850iT6 LJIILLIIL;

    @SerializedName("binder_config")
    public final C1248490iU8 LJIIZILJ;

    @SerializedName("api_statistics_configs")
    public final List<ApiStatistics> LJIJ;

    @SerializedName("intercept_ignore_api_ids")
    public final List<Integer> LJIJI;

    @SerializedName("crp_config")
    public final C1248470iU6 LJIJJ;

    @SerializedName("appops_ignore_known_api")
    public final boolean LJIJJLI;

    @SerializedName("CustomAnchor")
    public final C787690UoO LJIL;

    @SerializedName("use_biz_user_region_switch")
    public final boolean LJJ;

    @SerializedName("engine_type")
    public final String LJJI;

    @SerializedName("error_warning_types")
    public final Set<String> LJJIFFI;

    @SerializedName("cache_config")
    public final C01JK LJJII;

    @SerializedName("enable_parameter_checker")
    public final boolean LJJIII;

    @SerializedName("check_app_scenes")
    public final Set<String> LJJIIJ;

    @SerializedName("network_config")
    public final C1248430iU2 LJJIIJZLJL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1248410iU0)) {
            return false;
        }
        C1248410iU0 c1248410iU0 = (C1248410iU0) obj;
        return Intrinsics.areEqual(this.LIZ, c1248410iU0.LIZ) && this.LIZIZ == c1248410iU0.LIZIZ && this.LIZJ == c1248410iU0.LIZJ && this.LIZLLL == c1248410iU0.LIZLLL && this.LJ == c1248410iU0.LJ && this.LJFF == c1248410iU0.LJFF && this.LJI == c1248410iU0.LJI && this.LJII == c1248410iU0.LJII && this.LJIIIIZZ == c1248410iU0.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1248410iU0.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1248410iU0.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1248410iU0.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1248410iU0.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1248410iU0.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1248410iU0.LJIILJJIL) && this.LJIILL == c1248410iU0.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c1248410iU0.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1248410iU0.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1248410iU0.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1248410iU0.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1248410iU0.LJIJJ) && this.LJIJJLI == c1248410iU0.LJIJJLI && Intrinsics.areEqual(this.LJIL, c1248410iU0.LJIL) && this.LJJ == c1248410iU0.LJJ && Intrinsics.areEqual(this.LJJI, c1248410iU0.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c1248410iU0.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c1248410iU0.LJJII) && this.LJJIII == c1248410iU0.LJJIII && Intrinsics.areEqual(this.LJJIIJ, c1248410iU0.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, c1248410iU0.LJJIIJZLJL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.LIZJ;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.LIZLLL;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean z4 = this.LJ;
        int i7 = z4;
        if (z4 != 0) {
            i7 = 1;
        }
        long j = this.LJFF;
        int i8 = (((((i6 + i7) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI) * 31;
        boolean z5 = this.LJII;
        int i9 = z5;
        if (z5 != 0) {
            i9 = 1;
        }
        long j2 = this.LJIIIIZZ;
        int i10 = (((i8 + i9) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<AnchorInfoModel> list = this.LJIIIZ;
        int iHashCode2 = (i10 + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<RuleInfo> list3 = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<C1246810iRQ> list4 = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<String> list5 = this.LJIILIIL;
        int iHashCode6 = (iHashCode5 + (list5 != null ? list5.hashCode() : 0)) * 31;
        C1247730iSu c1247730iSu = this.LJIILJJIL;
        int iHashCode7 = c1247730iSu != null ? c1247730iSu.hashCode() : 0;
        long j3 = this.LJIILL;
        int i11 = (((iHashCode6 + iHashCode7) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        C1247850iT6 c1247850iT6 = this.LJIILLIIL;
        int iHashCode8 = (i11 + (c1247850iT6 != null ? c1247850iT6.hashCode() : 0)) * 31;
        C1248490iU8 c1248490iU8 = this.LJIIZILJ;
        int iHashCode9 = (iHashCode8 + (c1248490iU8 != null ? c1248490iU8.hashCode() : 0)) * 31;
        List<ApiStatistics> list6 = this.LJIJ;
        int iHashCode10 = (iHashCode9 + (list6 != null ? list6.hashCode() : 0)) * 31;
        List<Integer> list7 = this.LJIJI;
        int iHashCode11 = (iHashCode10 + (list7 != null ? list7.hashCode() : 0)) * 31;
        C1248470iU6 c1248470iU6 = this.LJIJJ;
        int iHashCode12 = (iHashCode11 + (c1248470iU6 != null ? c1248470iU6.hashCode() : 0)) * 31;
        boolean z6 = this.LJIJJLI;
        int i12 = z6;
        if (z6 != 0) {
            i12 = 1;
        }
        int i13 = (iHashCode12 + i12) * 31;
        C787690UoO c787690UoO = this.LJIL;
        int iHashCode13 = (i13 + (c787690UoO != null ? c787690UoO.hashCode() : 0)) * 31;
        boolean z7 = this.LJJ;
        int i14 = z7;
        if (z7 != 0) {
            i14 = 1;
        }
        int i15 = (iHashCode13 + i14) * 31;
        String str2 = this.LJJI;
        int iHashCode14 = (i15 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Set<String> set = this.LJJIFFI;
        int iHashCode15 = (iHashCode14 + (set != null ? set.hashCode() : 0)) * 31;
        C01JK c01jk = this.LJJII;
        int iHashCode16 = (((iHashCode15 + (c01jk != null ? c01jk.hashCode() : 0)) * 31) + (this.LJJIII ? 1 : 0)) * 31;
        Set<String> set2 = this.LJJIIJ;
        int iHashCode17 = (iHashCode16 + (set2 != null ? set2.hashCode() : 0)) * 31;
        C1248430iU2 c1248430iU2 = this.LJJIIJZLJL;
        return iHashCode17 + (c1248430iU2 != null ? c1248430iU2.hashCode() : 0);
    }

    public final long LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final List<AnchorInfoModel> LJ() {
        return this.LJIIIZ;
    }

    public final C1247850iT6 LJFF() {
        return this.LJIILLIIL;
    }

    public final List<ApiStatistics> LJI() {
        return this.LJIJ;
    }

    public final long LJII() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIJJLI;
    }

    public final long LJIIIZ() {
        return this.LJIILL;
    }

    public final C1248490iU8 LJIIJ() {
        return this.LJIIZILJ;
    }

    public final C1248470iU6 LJIIJJI() {
        return this.LJIJJ;
    }

    public final C787690UoO LJIIL() {
        return this.LJIL;
    }

    public final boolean LJIILIIL() {
        return this.LJJIII;
    }

    public final boolean LJIILJJIL() {
        return this.LIZIZ;
    }

    public final String LJIILL() {
        return this.LJJI;
    }

    public final Set<String> LJIILLIIL() {
        return this.LJJIFFI;
    }

    public final List<C1246810iRQ> LJIIZILJ() {
        return this.LJIIL;
    }

    public final List<Integer> LJIJ() {
        return this.LJIJI;
    }

    public final List<String> LJIJI() {
        return this.LJIILIIL;
    }

    public final C1248430iU2 LJIJJ() {
        return this.LJJIIJZLJL;
    }

    public final boolean LJIJJLI() {
        return this.LJII;
    }

    public final boolean LJIL() {
        return this.LIZLLL;
    }

    public final boolean LJJ() {
        return this.LJ;
    }

    public final List<RuleInfo> LJJI() {
        return this.LJIIJJI;
    }

    public final C1247730iSu LJJIFFI() {
        return this.LJIILJJIL;
    }

    public final List<String> LJJII() {
        return this.LJIIJ;
    }

    public final boolean LJJIII() {
        return this.LJJ;
    }

    public final String LJJIIJ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnvSettings(enabled=");
        sb.append(this.LIZIZ);
        sb.append(", alogEnabled=");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(", alogDuration=");
        sb.append(this.LJFF);
        sb.append(", apiTimeOutDuration=");
        sb.append(this.LJIIIIZZ);
        sb.append(", backgroundFreezeDuration=");
        sb.append(this.LJIILL);
        sb.append(", testEnvChannels=");
        sb.append(this.LJIIJ);
        sb.append(", interestedAppOps=");
        sb.append(this.LJIILIIL);
        sb.append(", appOpsIgnoreKnownApi=");
        sb.append(this.LJIJJLI);
        sb.append(", sampleRateConfig=");
        sb.append(this.LJIILJJIL);
        sb.append(", ruleInfoList=");
        sb.append(this.LJIIJJI);
        sb.append(", frequencyConfigs=");
        sb.append(this.LJIIL);
        sb.append(", anchorConfigs=");
        sb.append(this.LJIIIZ);
        sb.append(", apiConfig=");
        sb.append(this.LJIILLIIL);
        sb.append(", crpConfig=");
        sb.append(this.LJIJJ);
        sb.append(", appOpsIgnoreKnownApi=");
        sb.append(this.LJIJJLI);
        sb.append(", binderConfig=");
        sb.append(this.LJIIZILJ);
        sb.append(", apiStatistics=");
        sb.append(this.LJIJ);
        sb.append(", customAnchor=");
        sb.append(this.LJIL);
        sb.append(", useBizUserRegionSwitch=");
        sb.append(this.LJJ);
        sb.append(", engineType=");
        sb.append(this.LJJI);
        sb.append(", errorWarningTypes=");
        sb.append(this.LJJIFFI);
        sb.append(", apiConfig=");
        sb.append(this.LJIILLIIL);
        sb.append(", networkConfig=");
        sb.append(this.LJJIIJZLJL);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C1248410iU0() {
        this("default", false, false, false, false, TimeUnit.HOURS.toMillis(2L), 1, false, TimeUnit.SECONDS.toMillis(6L), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"snpqa_permission_test", "tools_autotest", "local_test", "autotest", "monkey", "qtp"}), new ArrayList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new C1247730iSu(true, 1.0E-5d, 1.0E-4d, 1.0E-4d, 0.1d, 0.1d, 0.1d, 1.0E-4d, new DefaultSampleRateConfig(0.0d, 0.01d, 1.0d, 1.0d, 0.0d), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), TimeUnit.SECONDS.toMillis(2L), new C1247850iT6(new C1247820iT3(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), new CopyOnWriteArrayList()), new C1248490iU8(false, new C1248520iUB(0.0d, 0.0d, 0.0d, "legacy", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new AnonymousClass0391(false, new ArrayList()), new C083J(false, MapsKt__MapsKt.emptyMap()), true), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new C1248470iU6(100L, 50L), false, new C787690UoO(true, 2000L, new String[0]), false, "rule_engine", SetsKt__SetsKt.mutableSetOf("pair_not_close", "pair_delay_close", "CustomAnchor", "no_permission"), new C01JK(CollectionsKt__CollectionsKt.emptyList()), false, new LinkedHashSet(), new C1248430iU2(false, 0L, 0L, CollectionsKt__CollectionsJVMKt.listOf(new C1248440iU3(SetsKt__SetsKt.setOf((Object[]) new Integer[]{400401, 400402, 400500, 400501}), "before")), CollectionsKt__CollectionsJVMKt.listOf(new C1248450iU4(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.setOf((Object[]) new String[]{"/api/checkLogSensitiveWords/", "/service/2/app_log_test/", "/service/2/app_log/", "/monitor/collect/batch/", "/monitor/collect/c/logcollect", "/monitor/collect/c/exception", "/monitor/collect/c/code_coverage", "/tfe/api/request_combine/v1/", "/tiktok/v1/kids/settings/"}), "around")), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsJVMKt.listOf(new C1248460iU5(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.setOf((Object[]) new String[]{"pns_network", "api_all", "sky_eye_apm_log"}), "around")), CollectionsKt__CollectionsKt.emptyList(), 1000L, 1.0E-4d, CollectionsKt__CollectionsJVMKt.listOf("Cookie")));
    }

    public static C1248410iU0 LIZ(C1248410iU0 c1248410iU0, String str, boolean z, boolean z2, C1247850iT6 c1247850iT6, C1248490iU8 c1248490iU8, C1248430iU2 c1248430iU2) {
        boolean z3 = c1248410iU0.LIZIZ;
        boolean z4 = c1248410iU0.LIZJ;
        long j = c1248410iU0.LJFF;
        int i = c1248410iU0.LJI;
        boolean z5 = c1248410iU0.LJII;
        long j2 = c1248410iU0.LJIIIIZZ;
        List<AnchorInfoModel> list = c1248410iU0.LJIIIZ;
        List<String> list2 = c1248410iU0.LJIIJ;
        List<RuleInfo> list3 = c1248410iU0.LJIIJJI;
        List<C1246810iRQ> list4 = c1248410iU0.LJIIL;
        List<String> list5 = c1248410iU0.LJIILIIL;
        C1247730iSu c1247730iSu = c1248410iU0.LJIILJJIL;
        long j3 = c1248410iU0.LJIILL;
        List<ApiStatistics> list6 = c1248410iU0.LJIJ;
        List<Integer> list7 = c1248410iU0.LJIJI;
        C1248470iU6 c1248470iU6 = c1248410iU0.LJIJJ;
        boolean z6 = c1248410iU0.LJIJJLI;
        C787690UoO c787690UoO = c1248410iU0.LJIL;
        boolean z7 = c1248410iU0.LJJ;
        String str2 = c1248410iU0.LJJI;
        Set<String> set = c1248410iU0.LJJIFFI;
        C01JK c01jk = c1248410iU0.LJJII;
        boolean z8 = c1248410iU0.LJJIII;
        Set<String> set2 = c1248410iU0.LJJIIJ;
        c1248410iU0.getClass();
        return new C1248410iU0(str, z3, z4, z, z2, j, i, z5, j2, list, list2, list3, list4, list5, c1247730iSu, j3, c1247850iT6, c1248490iU8, list6, list7, c1248470iU6, z6, c787690UoO, z7, str2, set, c01jk, z8, set2, c1248430iU2);
    }

    public C1248410iU0(String str, boolean z, boolean z2, boolean z3, boolean z4, long j, int i, boolean z5, long j2, List<AnchorInfoModel> list, List<String> list2, List<RuleInfo> list3, List<C1246810iRQ> list4, List<String> list5, C1247730iSu c1247730iSu, long j3, C1247850iT6 c1247850iT6, C1248490iU8 c1248490iU8, List<ApiStatistics> list6, List<Integer> list7, C1248470iU6 c1248470iU6, boolean z6, C787690UoO c787690UoO, boolean z7, String str2, Set<String> set, C01JK c01jk, boolean z8, Set<String> set2, C1248430iU2 c1248430iU2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = j;
        this.LJI = i;
        this.LJII = z5;
        this.LJIIIIZZ = j2;
        this.LJIIIZ = list;
        this.LJIIJ = list2;
        this.LJIIJJI = list3;
        this.LJIIL = list4;
        this.LJIILIIL = list5;
        this.LJIILJJIL = c1247730iSu;
        this.LJIILL = j3;
        this.LJIILLIIL = c1247850iT6;
        this.LJIIZILJ = c1248490iU8;
        this.LJIJ = list6;
        this.LJIJI = list7;
        this.LJIJJ = c1248470iU6;
        this.LJIJJLI = z6;
        this.LJIL = c787690UoO;
        this.LJJ = z7;
        this.LJJI = str2;
        this.LJJIFFI = set;
        this.LJJII = c01jk;
        this.LJJIII = z8;
        this.LJJIIJ = set2;
        this.LJJIIJZLJL = c1248430iU2;
    }
}
