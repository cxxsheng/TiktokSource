package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603630NfC {

    @SerializedName("update_data_opt")
    public final C603660NfF LIZ;

    @SerializedName("performance_sampling_rate")
    public final C603660NfF LIZIZ;

    @SerializedName("na_prefetch_sync_update")
    public final C603660NfF LIZJ;

    @SerializedName("anniex_layout_opt")
    public final C603660NfF LIZLLL;

    @SerializedName("anniex_force")
    public final C603660NfF LJ;

    @SerializedName("disable_page_view_event")
    public final C603660NfF LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C603630NfC)) {
            return false;
        }
        C603630NfC c603630NfC = (C603630NfC) obj;
        return Intrinsics.areEqual(this.LIZ, c603630NfC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c603630NfC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c603630NfC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c603630NfC.LIZLLL) && Intrinsics.areEqual(this.LJ, c603630NfC.LJ) && Intrinsics.areEqual(this.LJFF, c603630NfC.LJFF);
    }

    public final int hashCode() {
        C603660NfF c603660NfF = this.LIZ;
        int iHashCode = (c603660NfF == null ? 0 : c603660NfF.hashCode()) * 31;
        C603660NfF c603660NfF2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c603660NfF2 == null ? 0 : c603660NfF2.hashCode())) * 31;
        C603660NfF c603660NfF3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c603660NfF3 == null ? 0 : c603660NfF3.hashCode())) * 31;
        C603660NfF c603660NfF4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c603660NfF4 == null ? 0 : c603660NfF4.hashCode())) * 31;
        C603660NfF c603660NfF5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c603660NfF5 == null ? 0 : c603660NfF5.hashCode())) * 31;
        C603660NfF c603660NfF6 = this.LJFF;
        return iHashCode5 + (c603660NfF6 != null ? c603660NfF6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabSettings(updateDataOpt=");
        sb.append(this.LIZ);
        sb.append(", perfSamplingRate=");
        sb.append(this.LIZIZ);
        sb.append(", naPrefetchSyncUpdate=");
        sb.append(this.LIZJ);
        sb.append(", annieXLayoutOpt=");
        sb.append(this.LIZLLL);
        sb.append(", annieXForce=");
        sb.append(this.LJ);
        sb.append(", disablePageViewEvent=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C603660NfF LIZ() {
        return this.LJ;
    }

    public final C603660NfF LIZIZ() {
        return this.LIZLLL;
    }

    public final C603660NfF LIZJ() {
        return this.LJFF;
    }

    public final C603660NfF LIZLLL() {
        return this.LIZJ;
    }

    public final C603660NfF LJ() {
        return this.LIZIZ;
    }

    public final C603660NfF LJFF() {
        return this.LIZ;
    }

    public C603630NfC() {
        this(null, null, null, null, null, null);
    }

    public C603630NfC(C603660NfF c603660NfF, C603660NfF c603660NfF2, C603660NfF c603660NfF3, C603660NfF c603660NfF4, C603660NfF c603660NfF5, C603660NfF c603660NfF6) {
        this.LIZ = c603660NfF;
        this.LIZIZ = c603660NfF2;
        this.LIZJ = c603660NfF3;
        this.LIZLLL = c603660NfF4;
        this.LJ = c603660NfF5;
        this.LJFF = c603660NfF6;
    }
}
