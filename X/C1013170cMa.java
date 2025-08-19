package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013170cMa {

    @SerializedName("block_list_path")
    public final List<Object> LIZ;

    @SerializedName("report_params")
    public final List<C2080807yl> LIZIZ;

    @SerializedName("retry")
    public final C781060Udh LIZJ;

    @SerializedName("use_new_api")
    public final boolean LIZLLL;

    @SerializedName("use_old_api")
    public final boolean LJ;

    @SerializedName("version")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1013170cMa)) {
            return false;
        }
        C1013170cMa c1013170cMa = (C1013170cMa) obj;
        return Intrinsics.areEqual(this.LIZ, c1013170cMa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1013170cMa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1013170cMa.LIZJ) && this.LIZLLL == c1013170cMa.LIZLLL && this.LJ == c1013170cMa.LJ && Intrinsics.areEqual(this.LJFF, c1013170cMa.LJFF);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C2080807yl> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C781060Udh c781060Udh = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (c781060Udh == null ? 0 : c781060Udh.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackConfig(blockListPath=");
        sb.append(this.LIZ);
        sb.append(", reportParams=");
        sb.append(this.LIZIZ);
        sb.append(", retry=");
        sb.append(this.LIZJ);
        sb.append(", useNewApi=");
        sb.append(this.LIZLLL);
        sb.append(", useOldApi=");
        sb.append(this.LJ);
        sb.append(", version=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2080807yl> LIZ() {
        return this.LIZIZ;
    }

    public final C781060Udh LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public C1013170cMa() {
        this(null, null, null, false, true, null);
    }

    public C1013170cMa(List<? extends Object> list, List<C2080807yl> list2, C781060Udh c781060Udh, boolean z, boolean z2, String str) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = c781060Udh;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = str;
    }
}
