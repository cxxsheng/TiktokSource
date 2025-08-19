package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.033d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8226033d {

    @SerializedName("default_dismiss_time")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8226033d) {
            return CheckNpe.checkEqual(((C8226033d) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageDissmissTime:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C8226033d() {
        this(1440);
    }

    public C8226033d(int i) {
        this.LIZ = i;
    }
}
