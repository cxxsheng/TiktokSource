package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958700awj implements InterfaceC989540bkT {

    @SerializedName("duration")
    public long LIZ;

    @Override // X.InterfaceC989540bkT
    public final String LIZ() {
        return "before_request";
    }

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958700awj) {
            return CheckNpe.checkEqual(((C958700awj) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiamondPerfBeforeRequest:%s", LIZJ());
    }

    public C958700awj() {
        this(0L);
    }

    @Override // X.InterfaceC989540bkT
    public final void LIZIZ(long j) {
        this.LIZ = j;
    }

    public C958700awj(long j) {
        this.LIZ = j;
    }
}
