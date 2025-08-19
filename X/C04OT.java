package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04OT, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OT {

    @SerializedName("duration")
    public final int LIZ;

    @SerializedName("portrait_cast_screen_icon_style")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04OT) {
            return CheckNpe.checkEqual(((C04OT) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameCastScreenConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C04OT() {
        this(5, 0);
    }

    public C04OT(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
