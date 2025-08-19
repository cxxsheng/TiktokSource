package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Oy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20301314Oy {

    @SerializedName("gift_image_webp")
    public final boolean LIZ;

    @SerializedName("prefetch_type")
    public final int LIZIZ;

    @SerializedName("bitmap_cache")
    public final boolean LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20301314Oy) {
            return CheckNpe.checkEqual(((C20301314Oy) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftWallPreRequestManager$Companion$GiftWallImageOpt:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C20301314Oy() {
        this(false, 0, false);
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.LIZIZ == 2) {
            return true;
        }
        return false;
    }

    public C20301314Oy(boolean z, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
    }
}
