package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2047307tM {

    @SerializedName("type")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2047307tM) {
            return CheckNpe.checkEqual(((C2047307tM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NLEAudioExtra:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2047307tM() {
        this(0);
    }

    public C2047307tM(int i) {
        this.LIZ = i;
    }
}
