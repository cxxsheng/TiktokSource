package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b9B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966420b9B {

    @SerializedName("is_enable")
    public final boolean LIZ;

    @SerializedName("request_interval")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966420b9B) {
            return CheckNpe.checkEqual(((C966420b9B) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestIntervalConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C966420b9B() {
        this(false, 0);
    }

    public C966420b9B(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
