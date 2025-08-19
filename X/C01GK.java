package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01GK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GK {

    @SerializedName("disable_save_shoot_data")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GK) {
            return CheckNpe.checkEqual(((C01GK) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumWithCameraSettingsEntity:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C01GK() {
        this(0);
    }

    public C01GK(int i) {
        this.LIZ = i;
    }
}
