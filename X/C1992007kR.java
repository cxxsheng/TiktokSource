package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1992007kR {

    @SerializedName("max_loading_time")
    public final long LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1992007kR) {
            return CheckNpe.checkEqual(((C1992007kR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniappSchemaConfig:%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public C1992007kR() {
        this(0L);
    }

    public C1992007kR(long j) {
        this.LIZ = j;
    }
}
