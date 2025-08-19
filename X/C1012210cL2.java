package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cL2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012210cL2 {

    @SerializedName("fallback")
    public final C781902uk LIZ;

    @SerializedName("lynx_settings")
    public final C779790Ube LIZIZ;

    @SerializedName("freq_control_settings")
    public final C776890USu LIZJ;

    @SerializedName("recommend_feeds_settings")
    public final C1012230cL4 LIZLLL;

    @SerializedName("fresh_feeds_settings")
    public final C1012220cL3 LJ;

    @SerializedName("debug_settings")
    public final C20994084f LJFF;

    @SerializedName("load_dcard_local_life_inflow_page_rollback")
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1012210cL2)) {
            return false;
        }
        C1012210cL2 c1012210cL2 = (C1012210cL2) obj;
        return Intrinsics.areEqual(this.LIZ, c1012210cL2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1012210cL2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1012210cL2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1012210cL2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1012210cL2.LJ) && Intrinsics.areEqual(this.LJFF, c1012210cL2.LJFF) && Intrinsics.areEqual(this.LJI, c1012210cL2.LJI);
    }

    public final int hashCode() {
        C781902uk c781902uk = this.LIZ;
        int iHashCode = (c781902uk == null ? 0 : c781902uk.hashCode()) * 31;
        C779790Ube c779790Ube = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c779790Ube == null ? 0 : c779790Ube.hashCode())) * 31;
        C776890USu c776890USu = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c776890USu == null ? 0 : c776890USu.hashCode())) * 31;
        C1012230cL4 c1012230cL4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1012230cL4 == null ? 0 : c1012230cL4.hashCode())) * 31;
        C1012220cL3 c1012220cL3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1012220cL3 == null ? 0 : c1012220cL3.hashCode())) * 31;
        C20994084f c20994084f = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c20994084f == null ? 0 : c20994084f.hashCode())) * 31;
        Boolean bool = this.LJI;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardSettingsEntity(dcardFallbackSettings=");
        sb.append(this.LIZ);
        sb.append(", lynxSettings=");
        sb.append(this.LIZIZ);
        sb.append(", freqControl=");
        sb.append(this.LIZJ);
        sb.append(", recommendFeedsSettings=");
        sb.append(this.LIZLLL);
        sb.append(", freshFeedsSettings=");
        sb.append(this.LJ);
        sb.append(", debugSettings=");
        sb.append(this.LJFF);
        sb.append(", isInflowPageRollback=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C781902uk LIZ() {
        return this.LIZ;
    }

    public final C776890USu LIZIZ() {
        return this.LIZJ;
    }

    public final C1012220cL3 LIZJ() {
        return this.LJ;
    }

    public final C779790Ube LIZLLL() {
        return this.LIZIZ;
    }

    public final C1012230cL4 LJ() {
        return this.LIZLLL;
    }

    public final Boolean LJFF() {
        return this.LJI;
    }

    public C1012210cL2() {
        this(new C781902uk(CollectionsKt__CollectionsKt.emptyList()), new C779790Ube(0, Boolean.FALSE), new C776890USu(0L), new C1012230cL4(null, Double.valueOf(0.0d)), new C1012220cL3(null, Double.valueOf(0.0d)), new C20994084f(null), Boolean.FALSE);
    }

    public C1012210cL2(C781902uk c781902uk, C779790Ube c779790Ube, C776890USu c776890USu, C1012230cL4 c1012230cL4, C1012220cL3 c1012220cL3, C20994084f c20994084f, Boolean bool) {
        this.LIZ = c781902uk;
        this.LIZIZ = c779790Ube;
        this.LIZJ = c776890USu;
        this.LIZLLL = c1012230cL4;
        this.LJ = c1012220cL3;
        this.LJFF = c20994084f;
        this.LJI = bool;
    }
}
