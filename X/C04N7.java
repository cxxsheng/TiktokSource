package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04N7, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04N7 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("sei_msg_delay_hide_duration")
    public final int LIZIZ;

    @SerializedName("sei_msg_hide_times")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04N7) {
            return CheckNpe.checkEqual(((C04N7) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniGameSEIConfig:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C04N7() {
        this(true, 60, 10);
    }

    public C04N7(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
