package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Mxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589570Mxc {

    @SerializedName("border_duration_before_product_detail")
    public final int LIZ;

    @SerializedName("border_duration_before_top")
    public final int LIZIZ;

    @SerializedName("only_border_duration")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C589570Mxc) {
            return CheckNpe.checkEqual(((C589570Mxc) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallCardAnimationDurationConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C589570Mxc() {
        this(300, 800, 3000);
    }

    public C589570Mxc(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
