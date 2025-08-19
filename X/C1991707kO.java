package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1991707kO {

    @SerializedName("interval_in_millis")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1991707kO) {
            return CheckNpe.checkEqual(((C1991707kO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnceActionsConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C1991707kO() {
        this(0);
    }

    public C1991707kO(int i) {
        this.LIZ = i;
    }
}
