package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Z06, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z06 {

    @SerializedName("delete_card_enable")
    public final boolean LIZ;

    @SerializedName("chatbot_in_bottom_enable")
    public final boolean LIZIZ;

    @SerializedName("new_pop_tips_enable")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Z06) {
            return CheckNpe.checkEqual(((C0Z06) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchDeleteCardConfig:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C0Z06() {
        this(true, true, true);
    }

    public C0Z06(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
