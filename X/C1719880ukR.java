package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ukR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719880ukR extends C2279151E2s {

    @SerializedName("plus_delay")
    public final long LJ;

    public final Object[] LJ() {
        return new Object[]{Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1719880ukR) {
            return CheckNpe.checkEqual(((C1719880ukR) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmoothDynamicDelayConfig:%s", LJ());
    }

    public final long LJFF() {
        return this.LJ;
    }

    public C1719880ukR() {
        this(60L);
    }

    public C1719880ukR(long j) {
        super(60L, 20L, 120L, false);
        this.LJ = j;
    }
}
