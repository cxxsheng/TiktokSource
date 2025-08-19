package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Atg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281370Atg {

    @SerializedName("insert_position")
    public final long LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C281370Atg) {
            return CheckNpe.checkEqual(((C281370Atg) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideEnterRestrictions:%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public C281370Atg() {
        this(2000L);
    }

    public C281370Atg(long j) {
        this.LIZ = j;
    }
}
