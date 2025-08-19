package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0DCE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DCE {
    public final String LIZ = "slide";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseAnchorV3Event:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DCE)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0DCE) obj).LIZ}, new Object[]{this.LIZ});
    }
}
