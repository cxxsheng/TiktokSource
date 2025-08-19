package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775800UOp {

    @SerializedName("buff")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775800UOp) {
            return CheckNpe.checkEqual(((C775800UOp) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CertWbFrameBuffConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C775800UOp() {
        this(10);
    }

    public C775800UOp(int i) {
        this.LIZ = i;
    }
}
