package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0svl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650020svl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_scroll")
    public final boolean LIZIZ;

    @SerializedName("enable_default_select")
    public final boolean LIZJ;

    @SerializedName("enable_change_tab")
    public final boolean LIZLLL;

    @SerializedName("enable_create_panel")
    public final boolean LJ;

    @SerializedName("preload_gift_extra")
    public final boolean LJFF;

    @SerializedName("preload_lynx_model")
    public final boolean LJI;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1650020svl) {
            return CheckNpe.checkEqual(((C1650020svl) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftPreloaderConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public final boolean LJII() {
        return this.LJI;
    }

    public C1650020svl() {
        this(false, false, false, false, false, false, false);
    }

    public C1650020svl(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
    }
}
