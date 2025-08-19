package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C343701Ey {

    @SerializedName("enable_new_sdk")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C343701Ey) {
            return CheckNpe.checkEqual(((C343701Ey) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiEtSettings$SettingsEntity:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C343701Ey() {
        this(1);
    }

    public C343701Ey(int i) {
        this.LIZ = i;
    }
}
