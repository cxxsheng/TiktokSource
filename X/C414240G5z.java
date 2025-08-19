package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0G5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414240G5z {

    @SerializedName("card_type")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C414240G5z) {
            return CheckNpe.checkEqual(((C414240G5z) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DynamicRawConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C414240G5z() {
        this(0);
    }

    public C414240G5z(int i) {
        this.LIZ = i;
    }
}
