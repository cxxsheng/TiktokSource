package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368390EPq {

    @SerializedName("conv_short_id")
    public long LIZ;

    @SerializedName("conv_type")
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C368390EPq) {
            return CheckNpe.checkEqual(((C368390EPq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIDoubleFetchReqBody:%s,%s", LIZ());
    }

    public C368390EPq(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
