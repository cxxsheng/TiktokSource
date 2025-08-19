package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0MEM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MEM {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_mob_card_pos_offset")
    public final boolean LIZIZ;

    @SerializedName("hide_recall_delay_millis")
    public final long LIZJ;

    @SerializedName("show_toast_count")
    public final int LIZLLL;

    @SerializedName("history_card_visible_percent")
    public final float LJ;

    @SerializedName("history_card_num")
    public final int LJFF;

    @SerializedName("playable_card_in_history_card")
    public final boolean LJI;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MEM) {
            return CheckNpe.checkEqual(((C0MEM) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2RefreshRecallConfig:%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C0MEM() {
        this(false, false, 60000L, 3, 0.3f, 6, false);
    }

    public final boolean LIZIZ() {
        if (this.LIZ) {
            return this.LIZIZ;
        }
        return false;
    }

    public final long LIZLLL() {
        if (this.LIZ) {
            return this.LIZJ;
        }
        return 0L;
    }

    public final int LJ() {
        if (this.LIZ) {
            return this.LJFF;
        }
        return 0;
    }

    public final float LJFF() {
        if (this.LIZ) {
            return this.LJ;
        }
        return 1.0f;
    }

    public final boolean LJI() {
        if (this.LIZ) {
            return this.LJI;
        }
        return false;
    }

    public final int LJII() {
        if (this.LIZ) {
            return this.LIZLLL;
        }
        return 0;
    }

    public C0MEM(boolean z, boolean z2, long j, int i, float f, int i2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = f;
        this.LJFF = i2;
        this.LJI = z3;
    }
}
