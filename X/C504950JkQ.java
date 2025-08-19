package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0JkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504950JkQ {

    @SerializedName("status")
    public int LIZ;

    @SerializedName("version")
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C504950JkQ) {
            return CheckNpe.checkEqual(((C504950JkQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationProgress$SuppressionStatusConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C504950JkQ() {
        this(0, 0L);
    }

    public C504950JkQ(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
