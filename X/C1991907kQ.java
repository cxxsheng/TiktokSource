package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1991907kQ {

    @SerializedName("anim_perform_dur")
    public final long LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1991907kQ) {
            return CheckNpe.checkEqual(((C1991907kQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BorderAnimConfig:%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public C1991907kQ() {
        this(300L);
    }

    public C1991907kQ(long j) {
        this.LIZ = j;
    }
}
