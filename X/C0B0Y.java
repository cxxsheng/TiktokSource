package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0B0Y, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0Y {

    @SerializedName("sample")
    public final int LIZ;

    @SerializedName("result")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0B0Y) {
            return CheckNpe.checkEqual(((C0B0Y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrafficProcessAction:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C0B0Y(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
