package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1988107jo {

    @SerializedName("enable")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1988107jo) {
            return CheckNpe.checkEqual(((C1988107jo) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoryOptConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C1988107jo() {
        this(0);
    }

    public C1988107jo(int i) {
        this.LIZ = i;
    }
}
