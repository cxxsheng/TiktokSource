package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0A9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262320A9r {

    @SerializedName("gift_id")
    public final long LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C262320A9r) {
            return CheckNpe.checkEqual(((C262320A9r) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetGiftExtraDataMethod$Param:%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public C262320A9r() {
        this(0L);
    }

    public C262320A9r(long j) {
        this.LIZ = j;
    }
}
