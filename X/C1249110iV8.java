package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0iV8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249110iV8 {

    @SerializedName("permission_do_not_use")
    public boolean LIZ;

    @SerializedName("timon_out_time")
    public long LIZIZ;

    @SerializedName("max_api_count")
    public long LIZJ;

    @SerializedName("permission_request")
    public C1249130iVA LIZLLL;

    @SerializedName("api_list")
    public List<C1249120iV9> LJ;

    @SerializedName("event_ids")
    public List<String> LJFF;

    @SerializedName("hit_rule")
    public String LJI;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final void LJ() {
        this.LIZ = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249110iV8) {
            return CheckNpe.checkEqual(((C1249110iV8) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReasonablePermissionManager$RegulatoryViolationInfoDetectionEntry:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final List<C1249120iV9> LIZ() {
        return this.LJ;
    }

    public final C1249130iVA LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C1249110iV8() {
        this(false, 0L, 0L, new C1249130iVA("", "", Long.MAX_VALUE, "", "", "", "", ""), new ArrayList(), new ArrayList(), "apply_permission_not_use_info");
    }

    public C1249110iV8(boolean z, long j, long j2, C1249130iVA c1249130iVA, List<C1249120iV9> list, List<String> list2, String str) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = c1249130iVA;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = str;
    }
}
