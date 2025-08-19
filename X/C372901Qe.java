package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Qe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C372901Qe {

    @SerializedName("record_size")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C372901Qe) {
            return CheckNpe.checkEqual(((C372901Qe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeActionDataRecorderAB$ABModel:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C372901Qe() {
        this(90);
    }

    public C372901Qe(int i) {
        this.LIZ = i;
    }
}
