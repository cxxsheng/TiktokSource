package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0u29, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692420u29 {

    @SerializedName("auto_open_pay_page_delay_enabled")
    public final boolean LIZ;

    @SerializedName("auto_unlock_iaa_animation_pause_enabled")
    public final boolean LIZIZ;

    @SerializedName("auto_unlock_iaa_delay_enabled")
    public final boolean LIZJ;

    @SerializedName("auto_unlock_iaa_delay_time_ms")
    public final long LIZLLL;

    @SerializedName("set_current_item_opt")
    public final boolean LJ;

    @SerializedName("iaa_set_current_item_opt")
    public final boolean LJFF;

    @SerializedName("use_new_set_current_item_opt")
    public final boolean LJI;

    @SerializedName("local_record_async_opt")
    public final boolean LJII;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1692420u29) {
            return CheckNpe.checkEqual(((C1692420u29) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletInnerFpsOptStrategy:%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public final boolean LJII() {
        return this.LJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJI;
    }

    public C1692420u29() {
        this(false, false, false, 50L, false, false, false, false);
    }

    public C1692420u29(boolean z, boolean z2, boolean z3, long j, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = z7;
    }
}
