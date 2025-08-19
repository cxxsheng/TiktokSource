package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Cr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247401Cr1 {

    @SerializedName("im_greet_card_insert_enable")
    public final boolean LIZ;

    @SerializedName("im_greet_card_insert_count_one_day")
    public final int LIZIZ;

    @SerializedName("im_greet_card_insert_count_one_day_in_recommend")
    public final int LIZJ;

    @SerializedName("im_greet_card_insert_count_one_day_in_familiar")
    public final int LIZLLL;

    @SerializedName("im_greet_card_insert_count_one_feed_in_recommend")
    public final int LJ;

    @SerializedName("im_greet_card_insert_count_one_feed_in_familiar")
    public final int LJFF;

    @SerializedName("im_greet_card_add_count")
    public final int LJI;

    @SerializedName("im_greet_card_add_count_in_recommend")
    public final int LJII;

    @SerializedName("im_greet_card_add_count_in_familiar")
    public final int LJIIIIZZ;

    @SerializedName("im_greet_familiar_insert_count_one_feed")
    public final int LJIIIZ;

    @SerializedName("im_greet_familiar_insert_count_one_day")
    public final int LJIIJ;

    @SerializedName("im_greet_card_strong_feedback_dismiss_day")
    public final int LJIIJJI;

    @SerializedName("im_greet_card_weak_feedback_skip_dismiss_day")
    public final int LJIIL;

    @SerializedName("im_greet_card_weak_feedback_later_dismiss_day")
    public final int LJIILIIL;

    @SerializedName("im_greet_card_candidate_count")
    public final int LJIILJJIL;

    @SerializedName("im_greet_double_0_5")
    public final double LJIILL;

    @SerializedName("im_greet_double_6_60")
    public final double LJIILLIIL;

    @SerializedName("im_greet_double_61")
    public final double LJIIZILJ;

    public final Object[] LJIIZILJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL), Double.valueOf(this.LJIILL), Double.valueOf(this.LJIILLIIL), Double.valueOf(this.LJIIZILJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2247401Cr1) {
            return CheckNpe.checkEqual(((C2247401Cr1) obj).LJIIZILJ(), LJIIZILJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIZILJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMGreetCardInsertExp$FriendProfileCardConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIZILJ());
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LJIILJJIL;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public final int LJIIIZ() {
        return this.LJIIJJI;
    }

    public final int LJIIJ() {
        return this.LJIILIIL;
    }

    public final int LJIIJJI() {
        return this.LJIIL;
    }

    public final double LJIIL() {
        return this.LJIILL;
    }

    public final double LJIILIIL() {
        return this.LJIIZILJ;
    }

    public final double LJIILJJIL() {
        return this.LJIILLIIL;
    }

    public final int LJIILL() {
        return this.LJIIIZ;
    }

    public final int LJIILLIIL() {
        return this.LJIIJ;
    }

    public final boolean LJIJ() {
        return this.LIZ;
    }

    public C2247401Cr1() {
        this(false, 0, 0, 0, 1, 1, 0, 0, 0, 3, 4, 10, 3, 3, 4, 0.5d, 1.0d, 1.0d);
    }

    public C2247401Cr1(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, double d, double d2, double d3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        this.LJIIIZ = i9;
        this.LJIIJ = i10;
        this.LJIIJJI = i11;
        this.LJIIL = i12;
        this.LJIILIIL = i13;
        this.LJIILJJIL = i14;
        this.LJIILL = d;
        this.LJIILLIIL = d2;
        this.LJIIZILJ = d3;
    }
}
