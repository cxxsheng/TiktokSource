package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0G8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414960G8t {

    @SerializedName("retry_times")
    public final int LIZ;

    @SerializedName("base_interval")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C414960G8t) {
            return CheckNpe.checkEqual(((C414960G8t) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RetryConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C414960G8t() {
        this(3, 5);
    }

    public C414960G8t(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
