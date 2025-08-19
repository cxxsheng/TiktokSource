package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0f1S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115390f1S {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("special_follow_text_plan")
    public final int LIZIZ;

    @SerializedName("avatar_entrance_enable")
    public final boolean LIZJ;

    @SerializedName("adapt_unread_enable")
    public final boolean LIZLLL;

    @SerializedName("feed_element_miss_count_to_not_show_24h")
    public final int LJ;

    @SerializedName("feed_element_continuous_miss_count")
    public final int LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1115390f1S) {
            return CheckNpe.checkEqual(((C1115390f1S) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SpecialFollowConfig:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public C1115390f1S() {
        this(false, 0, false, false, 3, 6);
    }

    public C1115390f1S(boolean z, int i, boolean z2, boolean z3, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = i2;
        this.LJFF = i3;
    }
}
