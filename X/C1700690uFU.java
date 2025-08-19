package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700690uFU {

    @SerializedName("enable_replace_opt_small_card_layout")
    public final int LIZ;

    @SerializedName("enable_replace_opt_large_card_layout")
    public final int LIZIZ;

    @SerializedName("enable_lighten_set_high_priority")
    public final int LIZJ;

    @SerializedName("max_normal_card_holder_size")
    public final int LIZLLL;

    @SerializedName("enable_preload_normal_card_holder_size")
    public final int LJ;

    @SerializedName("enable_opt_color_calculate")
    public final int LJFF;

    @SerializedName("enable_c2_feed_opt")
    public final int LJI;

    public final Object[] LJII() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1700690uFU) {
            return CheckNpe.checkEqual(((C1700690uFU) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLChannelPerfOpt1$Config:%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public C1700690uFU() {
        this(0, 0, 0, 0, 0, 0, 0);
    }

    public C1700690uFU(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }
}
