package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ukS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719890ukS extends C1E2I {

    @SerializedName("plus_delay")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1719890ukS) {
            return CheckNpe.checkEqual(((C1719890ukS) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmoothFixedDelayConfig:%s", LIZJ());
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C1719890ukS() {
        this(60L);
    }

    public C1719890ukS(long j) {
        super(60L, false);
        this.LIZJ = j;
    }
}
