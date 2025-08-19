package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04w5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1299804w5 {
    public final String LIZ = "设为封面";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverChangeBottomBarStates:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1299804w5)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1299804w5) obj).LIZ}, new Object[]{this.LIZ});
    }
}
