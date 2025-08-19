package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13SH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13SH {

    @SerializedName("sync_media_from")
    public final int LIZ;

    @SerializedName("sync_media_from_use_diff")
    public final boolean LIZIZ;

    @SerializedName("sync_media_include_all")
    public final boolean LIZJ;

    @SerializedName("sync_media_to_sm_type")
    public final int LIZLLL;

    @SerializedName("sync_media_to_sc_count")
    public final int LJ;

    @SerializedName("sync_media_to_sc_offset")
    public final int LJFF;

    @SerializedName("sync_media_to_sc_type")
    public final int LJI;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13SH) {
            return CheckNpe.checkEqual(((C13SH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SyncMediaConfig:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LIZJ;
    }

    public C13SH() {
        this(1, false, false, 1, -1, -2, 1);
    }

    public C13SH(int i, boolean z, boolean z2, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
    }
}
