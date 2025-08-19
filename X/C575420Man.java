package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Man, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575420Man {

    @SerializedName("long-resize-width")
    public final int LIZ;

    @SerializedName("long-crop-height")
    public final int LIZIZ;

    @SerializedName("wide-resize-height")
    public final int LIZJ;

    @SerializedName("wide-crop-width")
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C575420Man) {
            return CheckNpe.checkEqual(((C575420Man) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMLongCoverSizeConfig:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C575420Man() {
        this(600, 1200, 300, 600);
    }

    public C575420Man(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
