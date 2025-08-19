package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Gk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428260Gk1 {

    @SerializedName("disable_album_ui_opt")
    public final int LIZ;

    @SerializedName("disable_photo_shoot_opt")
    public final int LIZIZ;

    @SerializedName("disable_landing_opt")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C428260Gk1) {
            return CheckNpe.checkEqual(((C428260Gk1) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CameraProcessOptConfig:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C428260Gk1() {
        this(0, 0, 0);
    }

    public C428260Gk1(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
