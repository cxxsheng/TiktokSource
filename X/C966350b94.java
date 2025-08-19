package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0b94, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966350b94 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_permission_check")
    public final boolean LIZIZ;

    @SerializedName("path_report_black_list")
    public final List<String> LIZJ;

    @SerializedName("host_report_black_list")
    public final List<String> LIZLLL;

    @SerializedName("path_complete_black_list")
    public final List<String> LJ;

    @SerializedName("host_complete_black_list")
    public final List<String> LJFF;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966350b94) {
            return CheckNpe.checkEqual(((C966350b94) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppModeConfig:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LJFF;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJFF() {
        return this.LJ;
    }

    public final List<String> LJI() {
        return this.LIZJ;
    }

    public C966350b94() {
        this(false, true, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C966350b94(boolean z, boolean z2, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = list4;
    }
}
