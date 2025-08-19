package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ucy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715250ucy {

    @SerializedName("hint_bold")
    public final boolean LIZ;

    @SerializedName("push_text_changed")
    public final boolean LIZIZ;

    @SerializedName("other_msg_hint_and_push_text_change")
    public final boolean LIZJ;

    @SerializedName("tab_cell_red_hot_show")
    public final boolean LIZLLL;

    @SerializedName("has_read_show_when_hint_show")
    public final boolean LJ;

    @SerializedName("default_mark_read")
    public final boolean LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1715250ucy) {
            return CheckNpe.checkEqual(((C1715250ucy) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMLikeHintHighlightExpConf:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public C1715250ucy() {
        this(false, false, false, false, true, true);
    }

    public C1715250ucy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
