package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14P8, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14P8 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_switch")
    public final boolean LIZIZ;

    @SerializedName("min_video_duration")
    public final int LIZJ;

    @SerializedName("min_video_current_position")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14P8) {
            return CheckNpe.checkEqual(((C14P8) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SupportBgConnectionConfigBean:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C14P8() {
        this(false, false, 0, 0);
    }

    public C14P8(boolean z, boolean z2, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
