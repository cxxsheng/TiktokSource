package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20123013hh {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("show_resolution")
    public final boolean LIZIZ;

    @SerializedName("block_time")
    public final int LIZJ;

    @SerializedName("block_count")
    public final int LIZLLL;

    @SerializedName("record_day")
    public final int LJ;

    @SerializedName("skip_aweme_video_sync")
    public final boolean LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20123013hh) {
            return CheckNpe.checkEqual(((C20123013hh) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResolutionSelectConfig:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public C20123013hh() {
        this(false, true, 5000, 3, 14, true);
    }

    public C20123013hh(boolean z) {
        this(z, true, 5000, 3, 14, true);
    }

    public C20123013hh(boolean z, boolean z2) {
        this(z, z2, 5000, 3, 14, true);
    }

    public C20123013hh(boolean z, boolean z2, int i) {
        this(z, z2, i, 3, 14, true);
    }

    public C20123013hh(boolean z, boolean z2, int i, int i2) {
        this(z, z2, i, i2, 14, true);
    }

    public C20123013hh(boolean z, boolean z2, int i, int i2, int i3) {
        this(z, z2, i, i2, i3, true);
    }

    public C20123013hh(boolean z, boolean z2, int i, int i2, int i3, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = z3;
    }
}
