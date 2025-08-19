package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748730vUy {

    @SerializedName("long_press_entrance")
    public final boolean LIZ;

    @SerializedName("multi_select_entrance")
    public final boolean LIZIZ;

    @SerializedName("optimize_report_page")
    public final boolean LIZJ;

    @SerializedName("detail_page_entrance")
    public final boolean LIZLLL;

    @SerializedName("single_chat_enable")
    public final boolean LJ;

    @SerializedName("group_chat_enable")
    public final boolean LJFF;

    @SerializedName("thread_chat_enable")
    public final boolean LJI;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1748730vUy) {
            return CheckNpe.checkEqual(((C1748730vUy) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReportEntryConfig:%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public C1748730vUy() {
        this(false, false, false, false, false, false, true);
    }

    public C1748730vUy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
    }
}
